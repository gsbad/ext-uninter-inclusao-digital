# Prompts das imagens e do vídeo

Personagem: **Seu Benê**, 72 anos. Imagens no ChatGPT, vídeo no Google Flow.

Ordem:

1. Gerar o personagem (prompt 1) e repetir até gostar. Salvar como `bene-referencia.png`.
2. Gerar a folha de poses (prompt 2), anexando a referência. Salvar como `bene-poses.png`.
3. Gerar cada tela na mesma conversa, **sempre anexando as duas imagens**.
4. Gerar o vídeo no Flow a partir da imagem da tela 3.

As imagens saem sem texto, porque o texto fica no app: assim ele pode ser lido por leitor de tela e corrigido.

## 1. Personagem

```
Crie um personagem para um aplicativo que ensina segurança digital a pessoas idosas no Brasil.

Seu Benê, 72 anos, brasileiro, pele morena, cabelo branco curto e ondulado, bigode branco bem aparado, sobrancelhas grossas e brancas, rugas suaves de quem sorri muito. Óculos de aro redondo azul-escuro. Camisa polo azul (#2D6A99), calça bege, sapato marrom confortável, relógio simples no pulso esquerdo.

Personalidade: curioso, esperto, bem-humorado e tranquilo. Ele aprende e ensina, com dignidade. Não é frágil, confuso nem caricato.

Estilo: ilustração 3D de animação, acabamento macio, luz quente e suave, formas arredondadas, proporções próximas das reais com a cabeça um pouco maior.

Corpo inteiro, de frente, sorrindo, com um celular na mão direita. Fundo liso azul muito claro (#F8FAFC). Sem texto, sem letras, sem logotipos. Formato quadrado.
```

## 2. Folha de poses

```
Use a imagem anexada como referência exata do personagem. Mantenha o mesmo rosto, bigode, óculos, cabelo, roupa e estilo.

Crie uma folha com 6 poses do Seu Benê, em grade de 3 por 2, fundo liso #F8FAFC:
1. acenando e sorrindo
2. olhando o celular com desconfiança
3. mão aberta para a frente, dizendo "pare"
4. pensando, com a mão no queixo
5. fazendo sinal de positivo
6. comemorando com os braços para cima

Sem texto, sem números, sem logotipos.
```

## 3 a 13. Telas

Anexe as duas imagens e cole este bloco, trocando só a CENA:

```
Use as imagens anexadas como referência exata do Seu Benê. Mantenha o mesmo rosto, bigode, óculos, cabelo, roupa e estilo 3D.

CENA: [cole aqui a cena]

Composição simples, um único assunto, fácil de entender em um segundo. Paleta: azul #2D6A99, azul-claro, bege e um toque de amarelo. Fundo claro #F8FAFC, com poucos elementos. Luz quente. Formato horizontal 3:2. Sem texto, sem letras, sem números legíveis, sem logotipos ou marcas reais. As telas de celular mostram apenas formas e ícones genéricos.
```

| # | Tela do app | CENA | Arquivo |
|---|---|---|---|
| 3 | Boas-vindas | Seu Benê em pé numa sala aconchegante, acenando para quem vê, com o celular na outra mão. Ao fundo, poltrona, planta e janela com luz da manhã. | `boas-vindas.png` |
| 4 | Cadastro | Seu Benê sentado à mesa, com uma prancheta e uma caneta, olhando para quem vê com expressão acolhedora, como quem pergunta o nome. | `cadastro.png` |
| 5 | Questionário | Seu Benê pensando, com a mão no queixo. Em volta dele flutuam três ícones grandes e simples: um celular, um balão de conversa e um globo. | `questionario.png` |
| 6 | O que são golpes? | Seu Benê segura um telefone tocando e olha para ele com desconfiança. Do aparelho sai a sombra de uma figura de chapéu, sem rosto, mais cômica que assustadora. | `golpes.png` |
| 7 | Links falsos | Seu Benê examina com uma lupa um anzol que sai da tela de um celular grande. Na ponta do anzol há um símbolo de corrente e uma caixa de presente chamativa. | `links-falsos.png` |
| 8 | PIX seguro | Seu Benê, antes de tocar no celular, confere com atenção a foto de uma pessoa que aparece na tela. Ao lado, moedas dentro de um cofrinho protegido por um escudo azul. | `pix.png` |
| 9 | WhatsApp | O celular do Seu Benê mostra um balão de conversa genérico com um sinal de alerta amarelo. Em vez de responder, ele faz uma ligação em um telefone fixo, sorrindo ao reconhecer a voz da neta, que aparece ao fundo atendendo. | `whatsapp.png` |
| 10 | Senhas seguras | Seu Benê, orgulhoso, ao lado de um cadeado azul quase do tamanho dele, segurando um molho com várias chaves, todas diferentes entre si. | `senhas.png` |
| 11 | Privacidade | Seu Benê fecha uma cortina azul na frente de um painel com fotos de família, piscando para quem vê. | `privacidade.png` |
| 12 | Quiz | Seu Benê, animado, aponta para três cartões grandes em branco, lado a lado, como num programa de perguntas. | `quiz.png` |
| 13 | Resultado | Seu Benê comemora com os braços para cima, com confete em azul e amarelo e um troféu simples ao lado. A expressão é de orgulho por quem participou. | `resultado.png` |

## 14. Vídeo de abertura (Google Flow)

> Descartado em 2026-12-23: a abertura fica só com a imagem. O prompt permanece como registro.

Três trechos de cerca de 8 segundos. No trecho 1, use `boas-vindas.png` como primeiro quadro. Nos trechos 2 e 3, use o
último quadro do trecho anterior como primeiro quadro.

Trecho 1:

```
O personagem da imagem, Seu Benê, um senhor brasileiro de 72 anos em animação 3D, acena, abaixa a mão e fala olhando para a câmera, com calma e simpatia. Sala aconchegante, luz da manhã. Câmera parada, em plano médio, com aproximação muito lenta.
Ele diz, em português do Brasil, com voz masculina idosa, calorosa e pausada: "Olá! Eu sou o Seu Benê. Eu também já recebi mensagem estranha no celular."
Som ambiente baixo, sem música. Sem legendas e sem texto na tela.
```

Trecho 2:

```
Continuação da mesma cena, mesmo personagem, mesma voz e mesma sala. Seu Benê levanta o celular, olha para ele com desconfiança e volta a olhar para a câmera, tranquilo. Câmera parada, plano médio.
Ele diz, em português do Brasil, com a mesma voz calorosa e pausada: "Hoje a gente vai aprender, sem pressa, a reconhecer golpes e a proteger o nosso dinheiro."
Som ambiente baixo, sem música. Sem legendas e sem texto na tela.
```

Trecho 3:

```
Continuação da mesma cena, mesmo personagem, mesma voz e mesma sala. Seu Benê guarda o celular no bolso, abre um sorriso e estende a mão para a câmera, convidando. No fim, fica parado sorrindo por um segundo.
Ele diz, em português do Brasil, com a mesma voz calorosa e pausada: "Pode errar à vontade: aqui é lugar de aprender. Vamos começar?"
Som ambiente baixo, sem música. Sem legendas e sem texto na tela.
```

## Conferir antes de aceitar

- Mesmo rosto, bigode, óculos e camisa em todas as imagens.
- Mãos com cinco dedos; nenhuma letra ou marca escondida.
- No vídeo, voz igual nos três trechos e fala sem palavra trocada.
