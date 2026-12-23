# Deploy na OCI

**Endereço:** https://gustavosa.dev/uninter/atvext2-inclusao-digital/

Até dezembro de 2026 a aplicação ficava no plano gratuito do Render, que hibernava o serviço e apagava o banco depois
de cerca de 30 dias. Agora ela roda numa VM da OCI, com banco persistente e sem hibernação.

## Caminho de uma requisição

Navegador → Load Balancer da OCI (TLS) → Caddy da `oci-lab-vm-1` → contêiner da aplicação → PostgreSQL

- A aplicação atende sob `/uninter/atvext2-inclusao-digital` (`CONTEXT_PATH`).
- O banco não publica porta; só a aplicação o alcança, e os dados ficam num volume do Docker.
- A VM tem 1 GB e é dividida com outro projeto, por isso os limites em `deploy/oci-lab-vm-1/compose.yaml`.

## Publicar uma versão

1. Mesclar em `main` e esperar o CI, que testa contra PostgreSQL real, constrói a imagem e a sobe com o banco.
2. Abrir uma sessão de Bastion para a VM.
3. `BASTION_SESSION=<ocid> sh/deploy-oci.sh`

O script leva para a VM a imagem que o CI construiu para aquele commit. O deploy é manual de propósito.

## Variáveis

| Variável | Origem |
|---|---|
| `DB_PASSWORD`, `ADMIN_PASSWORD` | geradas na VM no primeiro deploy, em `~/inclusao-digital/.env` |
| `IMAGE_TAG` | commit publicado, gravado pelo script |
| `ADMIN_USER` | opcional; o padrão é `facilitador` |

## Painel do facilitador

`/admin` exige login, porque mostra nome, telefone e respostas dos participantes. O perfil `prod` não sobe sem
`ADMIN_PASSWORD`. O fluxo da oficina continua aberto: o participante não tem senha.

## Dados de demonstração

`deploy/demo/criar.sql` põe 20 participantes **fictícios** no painel, marcados pelo telefone `(61) 90000-00xx`.
`deploy/demo/remover.sql` apaga só eles. Rodar com `psql` dentro do container `inclusao-digital-db`. Não são
resultados da atividade e não devem ser apresentados como tal.
