# Pitch de 3 minutos — Roteiro de falas

**Slides:** `docs/Pitch.tex` (PDF gerado: `docs/Pitch.pdf`)  
**Duração-alvo:** 3:00 (limite máximo)  
**Formato:** 3 integrantes, aproximadamente 1 minuto cada.

> **Como usar:** as falas abaixo estão prontas para leitura. O que estiver entre colchetes são marcações de ação e **não devem ser faladas**. Os tempos são cumulativos, contados do início do vídeo.

---

## 1. Divisão geral

| Tempo | Pessoa | Slides | Conteúdo |
|---|---|---|---|
| 0:00–1:00 | **Pessoa 1** | 1–4 | Abertura, objetivo, API e arquitetura |
| 1:00–2:00 | **Pessoa 2** | 5–7 | Demonstração das três chamadas GET |
| 2:00–3:00 | **Pessoa 3** | 8–9 | Erros, segurança e conclusão |

**Antes de gravar, substituir no `Pitch.tex`:**

- `[Nome 1]`, `[Nome 2]`, `[Nome 3]`
- `[Serviços Web]` e `[Instituição]`
- `[data da gravação]`

Depois, recompilar:

```powershell
cd docs
pdflatex Pitch.tex
pdflatex Pitch.tex
```

ou `tectonic Pitch.tex`.

---

## 2. Falas — Pessoa 1 (0:00–1:00)

### Slide 1 — Abertura (0:00–0:08)

**[Slide 1 no ar. Olhar para a câmera.]**

> Olá! Somos [Nome 1], [Nome 2] e [Nome 3]. Este é o nosso cliente desktop REST para a GeoDB Cities API, via RapidAPI.

### Slide 2 — O que será apresentado (0:08–0:20)

**[Trocar para o slide 2.]**

> O desafio era consumir uma API REST real. Desenvolvemos três consultas GET em Java Swing, com autenticação por chave e tratamento de erros.

### Slide 3 — A API (0:20–0:40)

**[Trocar para o slide 3. Apontar para a URL base e para os três recursos.]**

> A GeoDB Cities é uma API pública de dados geográficos. A URL base termina em `/v1` e as respostas são JSON. Usamos três recursos: lista de cidades, detalhes de uma cidade e lista de países.

### Slide 4 — Autenticação e arquitetura (0:40–1:00)

**[Trocar para o slide 4. Apontar para os cabeçalhos e para o fluxo.]**

> A chave vai nos cabeçalhos `X-RapidAPI-Key` e `X-RapidAPI-Host`. Ela fica em `config.properties` ou na variável `RAPIDAPI_KEY`, nunca no código. A interface Swing chama o `GeoDbClient`, que faz o GET com `HttpClient` e converte o JSON nos modelos.

**[Passar a palavra para a Pessoa 2.]**

---

## 3. Falas — Pessoa 2 (1:00–2:00)

> **Preparação:** a aplicação já deve estar aberta, com `config.properties` configurado e os campos `San` e `Bra` preenchidos. Não abrir o arquivo `config.properties` durante a gravação.

> **Nota de edição:** os slides 6 e 7 podem entrar como cartões de 2 segundos antes de cada demonstração. Se preferir uma tomada contínua, permaneça na tela da aplicação e use os slides apenas como apoio na edição.

### Slide 5 — Buscar cidades (1:00–1:25)

**[Slide 5 por cerca de 3 segundos; em seguida, cortar para a tela da aplicação.]**

> Agora a demonstração. A aplicação já está aberta. No campo **Prefixo cidade**, `San` já está preenchido.

**[Clicar em “Buscar Cidades (GET)”. Aguardar a tabela carregar.]**

> Ao clicar em **Buscar Cidades (GET)**, o cliente chama `/geo/cities` com `namePrefix=San`, limite de 25 e ordenação por população. A tabela mostra ID, cidade, país, região e população.

**[Apontar para a primeira linha.]**

> A resposta real traz Santiago, no Chile, com 6,2 milhões de habitantes.

### Slide 6 — Detalhes da cidade (1:25–1:45)

**[Selecionar a linha de Santiago e clicar em “Detalhes Cidade (GET)”.]**

> Vou selecionar Santiago e clicar em **Detalhes Cidade (GET)**. É uma nova chamada: `/geo/cities/12508`.

**[Apontar para o painel de detalhes.]**

> Além dos dados da lista, aparecem a elevação, 575 metros, e o fuso horário da cidade.

> **Nota:** na resposta JSON o fuso pode aparecer como `America__Santiago`; na fala, “America/Santiago” soa mais natural.

### Slide 7 — Buscar países (1:45–2:00)

**[Apagar o campo “Prefixo país”, digitar `Bra` e clicar em “Buscar Países (GET)”.]**

> Por fim, no campo **Prefixo país**, digito `Bra` e clico em **Buscar Países (GET)**. O endpoint `/geo/countries?namePrefix=Bra` retorna o Brasil, código `BR` e moeda `BRL`.

**[Passar a palavra para a Pessoa 3.]**

---

## 4. Falas — Pessoa 3 (2:00–3:00)

### Slide 8 — Erros e segurança (2:00–2:25)

**[Voltar para os slides. Slide 8 no ar.]**

> O cliente também trata falhas: 401 ou 403 indicam chave inválida; 404, cidade inexistente; 429, limite do plano; e erros de rede geram um aviso amigável. A chave nunca aparece na URL, na tela ou nos logs. E o arquivo `config.properties` está no `.gitignore`.

### Slide 9 — Conclusão (2:25–2:50)

**[Trocar para o slide 9.]**

> Com isso, atendemos aos requisitos: cliente desktop, três chamadas GET, autenticação, documentação com respostas reais, instruções de teste e JAR executável em Java 11. O código é organizado em interface, cliente REST, configuração e modelos, sem dependências externas. O documento completo está em `docs/Entrega.pdf` e o repositório está na entrega.

### Encerramento (2:50–3:00)

**[Olhar para a câmera.]**

> Obrigado! Ficamos à disposição.

**[Fim da gravação. Não cortar o vídeo antes de 3:00 se ainda houver fala; se estiver em 2:55, pode encerrar.]**

---

## 5. Cola rápida (para imprimir ou deixar ao lado da câmera)

| Tempo | Pessoa | Slide | Primeiras palavras |
|---|---|---|---|
| 0:00 | 1 | 1 | “Olá! Somos...” |
| 0:08 | 1 | 2 | “O desafio era consumir...” |
| 0:20 | 1 | 3 | “A GeoDB Cities é uma API pública...” |
| 0:40 | 1 | 4 | “A chave vai nos cabeçalhos...” |
| 1:00 | 2 | 5 | “Agora a demonstração...” |
| 1:25 | 2 | 6 | “Vou selecionar Santiago...” |
| 1:45 | 2 | 7 | “Por fim, no campo Prefixo país...” |
| 2:00 | 3 | 8 | “O cliente também trata falhas...” |
| 2:25 | 3 | 9 | “Com isso, atendemos aos requisitos...” |
| 2:50 | 3 | 9 | “Obrigado! Ficamos à disposição.” |

---

## 6. Plano B para a demonstração

- **API não respondeu ou estourou o limite:** diga “A API não respondeu agora; a resposta real usada no documento está em `docs/sample-cities.json`” e mostre o JSON ou o slide 5. Não tente várias vezes durante a gravação.
- **Tabela vazia:** confirme o prefixo `San` e clique novamente. Se continuar vazio, use o slide 5 como apoio e siga para os detalhes de uma cidade já carregada.
- **Aplicação não abriu:** confirme o JDK 11+ e execute `java -jar dist/ProjetoRestSD.jar` na raiz do projeto, onde está o `config.properties`.
- **Tempo apertado:** reduza o slide 8 para “401/403 e 429” e diminua a pausa entre as chamadas. O corte de edição deve manter o total em até 3:00.
- **Tempo sobrando:** acrescente uma frase no slide 9: “O código está organizado em interface, cliente REST, configuração e modelos, sem dependências externas.”

---

## 7. Checklist técnico antes de gravar

- [ ] Substituir os nomes e dados institucionais no `Pitch.tex` e gerar o `Pitch.pdf`.
- [ ] Testar as três chamadas GET pelo menos 10 minutos antes da gravação.
- [ ] Abrir a aplicação, confirmar a mensagem “Cliente configurado” e deixar `San` e `Bra` preenchidos.
- [ ] Aumentar a fonte ou o zoom da interface para 125–150% para o texto ficar legível no vídeo.
- [ ] Fechar abas, notificações e qualquer janela que mostre a chave RapidAPI.
- [ ] Não abrir `config.properties` durante a gravação; se precisar mostrar a configuração, use `config.example.properties`.
- [ ] Gravar em 1080p, na horizontal (16:9), com o cursor visível.
- [ ] Testar o microfone e gravar 10 segundos de teste antes da tomada final.
- [ ] Fazer tomadas separadas por pessoa e unir com corte seco; isso reduz erros e facilita o controle do tempo.
- [ ] Conferir a duração final: **no máximo 3:00**.

---

## 8. Dicas de gravação

1. Fale cerca de 10% mais devagar do que numa conversa normal; o roteiro já está dimensionado para 3 minutos.
2. Deixe meio segundo de silêncio no início e no fim de cada bloco para facilitar a edição.
3. Se errar uma frase, repita o bloco inteiro; não tente corrigir no meio.
4. Aponte com o cursor para o dado que está sendo falado (primeira linha da tabela, painel de detalhes, botão etc.).
5. Nos slides 5–7, use o slide como cartão de entrada e corte para a aplicação; isso mantém o vídeo dinâmico sem esconder a interface real.
6. Se gravar cada pessoa separadamente, use o mesmo enquadramento e a mesma iluminação; uma palma no início de cada tomada ajuda a sincronizar o áudio.
7. Não use música de fundo durante as falas: o áudio da voz deve ficar limpo.
