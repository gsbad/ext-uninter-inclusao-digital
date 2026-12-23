#!/usr/bin/env bash
# Publica na oci-lab-vm-1 a imagem que o CI construiu para o commit atual.
# Pré-requisitos: commit em main com CI verde, gh autenticado e uma sessão de
# Bastion ativa (README do _platform/labs/oci-devops-lab da fábrica).
# Uso: BASTION_SESSION=ocid1.bastionsession... sh/deploy-oci.sh
set -euo pipefail
cd "$(dirname "$0")/.."
: "${BASTION_SESSION:?defina BASTION_SESSION (ocid da sessão do Bastion)}"
KEY="${VM1_KEY:-$HOME/.ssh/dungeonquest_vm}"
VM="ubuntu@${VM1_IP:-10.0.0.28}"
BASTION_HOST="${BASTION_HOST:-host.bastion.us-ashburn-1.oci.oraclecloud.com}"
SHA="$(git rev-parse HEAD)"

run="$(gh run list --workflow CI --branch main --commit "$SHA" --status success --limit 1 --json databaseId -q '.[0].databaseId')"
[[ -n "$run" ]] || { echo "sem CI verde em main para $SHA"; exit 1; }
tmp="$(mktemp -d)"; trap 'rm -rf "$tmp"' EXIT
gh run download "$run" --name image --dir "$tmp"

opts=(-i "$KEY" -o StrictHostKeyChecking=accept-new -o ServerAliveInterval=15
      -o "ProxyCommand=ssh -i $KEY -o StrictHostKeyChecking=accept-new -W %h:%p -p 22 $BASTION_SESSION@$BASTION_HOST")
ssh "${opts[@]}" "$VM" "mkdir -p ~/inclusao-digital"
scp "${opts[@]}" "$tmp/image.tar.gz" deploy/oci-lab-vm-1/compose.yaml "$VM:inclusao-digital/"
# As senhas nascem na VM, na primeira vez, e nunca passam pelo repositório.
ssh "${opts[@]}" "$VM" "set -e; umask 077; cd ~/inclusao-digital
  [ -f .env ] || printf 'DB_PASSWORD=%s\nADMIN_PASSWORD=%s\n' \$(openssl rand -hex 24) \$(openssl rand -hex 8) > .env
  sed -i '/^IMAGE_TAG=/d' .env; echo IMAGE_TAG=$SHA >> .env
  gunzip -c image.tar.gz | sudo docker load; rm image.tar.gz
  sudo docker compose up -d
  for i in \$(seq 60); do curl -fs -o /dev/null http://127.0.0.1:8091/uninter/atvext2-inclusao-digital/ && break; sleep 3; done
  curl -s -o /dev/null -w 'VM: %{http_code}\n' http://127.0.0.1:8091/uninter/atvext2-inclusao-digital/
  sudo docker images inclusao-digital --format '{{.Tag}}' | grep -v $SHA | xargs -r -I{} sudo docker rmi inclusao-digital:{}"
