# Documento de Entrega - ProjetoRestSD

> **Versão oficial em LaTeX:** `docs/Entrega.tex` (PDF gerado: `docs/Entrega.pdf`). Esta versão em Markdown é um resumo e mantém os mesmos dados de exemplo.

## 1. Descrição geral da API REST utilizada

**Serviço:** GeoDB Cities API (Wirefreethought), disponibilizada via RapidAPI.  
**Base URL (RapidAPI):** `https://wft-geo-db.p.rapidapi.com/v1`  
**Estilo arquitetural:** REST. Os recursos são identificados por URIs (ex.: `/geo/cities`, `/geo/countries`) e manipulados por métodos HTTP padrão; neste cliente foram utilizadas operações **GET** para consulta.  
**Formato de representação:** JSON (`application/json`).  
**Paginação:** endpoints de listagem aceitam `offset` e `limit`; respostas incluem `metadata` (ex.: `currentOffset`, `totalCount`) e podem incluir `links` HATEOAS.  
**Autenticação:** via RapidAPI, por headers HTTP em cada requisição:
- `X-RapidAPI-Key: <SUA_CHAVE_RAPIDAPI>`
- `X-RapidAPI-Host: wft-geo-db.p.rapidapi.com`

**Limites:** dependem do plano RapidAPI. No plano gratuito/básico há limite de requisições e tamanho de página; excesso pode retornar HTTP 429.

## 2. Descrição das chamadas do cliente à API

O cliente desktop Java Swing (`br.projeto.restsd.ui.MainFrame`) usa `GeoDbClient` com `java.net.http.HttpClient`. Todas as chamadas são GET e enviam os headers de autenticação RapidAPI.

### 2.1 GET - Buscar cidades por prefixo

- **URL do recurso:** `https://wft-geo-db.p.rapidapi.com/v1/geo/cities?namePrefix={prefix}&limit=10&offset=0&sort=-population`
- **Método:** `GET`
- **Autenticação:** headers `X-RapidAPI-Key` e `X-RapidAPI-Host`.
- **Parâmetros usados:**
  - `namePrefix`: prefixo do nome da cidade informado pelo usuário (ex.: `San`).
  - `limit`: 10.
  - `offset`: 0.
  - `sort`: `-population` (ordena por população decrescente).

**Exemplo de requisição (cURL):**
```bash
curl --get --include "https://wft-geo-db.p.rapidapi.com/v1/geo/cities?namePrefix=San&limit=2&offset=0&sort=-population" \
  -H "X-RapidAPI-Key: SUA_CHAVE_RAPIDAPI" \
  -H "X-RapidAPI-Host: wft-geo-db.p.rapidapi.com"
```

**Exemplo de representação do recurso (resposta JSON, trecho):**
```json
{
  "data": [
    {
      "id": 12508,
      "wikiDataId": "Q2887",
      "type": "CITY",
      "name": "Santiago",
      "country": "Chile",
      "countryCode": "CL",
      "region": "Santiago Metropolitan Region",
      "regionCode": "RM",
      "latitude": -33.4375,
      "longitude": -70.65,
      "population": 6257516
    }
  ],
  "metadata": { "currentOffset": 0, "totalCount": 16710 }
}
```

**Uso no cliente:** o botão "Buscar Cidades (GET)" preenche a tabela com ID, cidade, região, país, população, latitude e longitude.

### 2.2 GET - Detalhes de uma cidade

- **URL do recurso:** `https://wft-geo-db.p.rapidapi.com/v1/geo/cities/{cityId}`
- **Método:** `GET`
- **Autenticação:** headers `X-RapidAPI-Key` e `X-RapidAPI-Host`.
- **Parâmetro de caminho:** `cityId` - ID da cidade selecionada na tabela (ex.: `12508`).

**Exemplo de requisição (cURL):**
```bash
curl --get --include "https://wft-geo-db.p.rapidapi.com/v1/geo/cities/12508" \
  -H "X-RapidAPI-Key: SUA_CHAVE_RAPIDAPI" \
  -H "X-RapidAPI-Host: wft-geo-db.p.rapidapi.com"
```

**Exemplo de representação do recurso (resposta JSON):**
```json
{
  "data": {
    "id": 12508,
    "wikiDataId": "Q2887",
    "type": "CITY",
    "city": "Santiago",
    "name": "Santiago",
    "country": "Chile",
    "countryCode": "CL",
    "region": "Santiago Metropolitan Region",
    "regionCode": "RM",
    "elevationMeters": 575,
    "latitude": -33.4375,
    "longitude": -70.65,
    "population": 6257516,
    "timezone": "America__Santiago",
    "distance": null,
    "deleted": false,
    "placeType": "CITY"
  }
}
```

**Uso no cliente:** o botão "Detalhes Cidade (GET)" busca o recurso pelo ID selecionado e exibe nome, país, região, coordenadas, população, elevação e timezone na área de detalhes.

### 2.3 GET - Buscar países por prefixo

- **URL do recurso:** `https://wft-geo-db.p.rapidapi.com/v1/geo/countries?namePrefix={prefix}&limit=10&offset=0`
- **Método:** `GET`
- **Autenticação:** headers `X-RapidAPI-Key` e `X-RapidAPI-Host`.
- **Parâmetros usados:**
  - `namePrefix`: prefixo do nome do país (ex.: `Bra`).
  - `limit`: 10.
  - `offset`: 0.

**Exemplo de requisição (cURL):**
```bash
curl --get --include "https://wft-geo-db.p.rapidapi.com/v1/geo/countries?namePrefix=Bra&limit=2&offset=0" \
  -H "X-RapidAPI-Key: SUA_CHAVE_RAPIDAPI" \
  -H "X-RapidAPI-Host: wft-geo-db.p.rapidapi.com"
```

**Exemplo de representação do recurso (resposta JSON, trecho):**
```json
{
  "data": [
    {
      "code": "BR",
      "currencyCodes": ["BRL"],
      "name": "Brazil",
      "wikiDataId": "Q155"
    }
  ],
  "metadata": { "currentOffset": 0, "totalCount": 1 }
}
```

**Uso no cliente:** o botão "Buscar Países (GET)" preenche a tabela de países com código, nome, WikiDataId e moedas.

## 3. Instruções para execução e teste operacional

### Pré-requisitos
- JDK 11 ou superior.
- NetBeans (para abrir projeto clássico Ant) ou JDK com `javac`/`jar`.
- Conta RapidAPI com assinatura da API GeoDB Cities e chave `X-RapidAPI-Key`.

### Configuração
1. Obtenha o projeto (zip ou repositório).
2. Na raiz, copie `config.example.properties` para `config.properties`.
3. Preencha `rapidapi.key` com sua chave RapidAPI. Alternativamente, defina a variável de ambiente `RAPIDAPI_KEY`.

### Execução pelo NetBeans
1. Abra o NetBeans.
2. `File > Open Project...` e selecione a pasta do projeto.
3. Execute com `Run > Run Project` (F6). Classe principal: `br.projeto.restsd.ui.MainFrame`.

### Execução pelo JAR
Com o `config.properties` na mesma pasta onde o comando for executado:
```powershell
java -jar dist/ProjetoRestSD.jar
```

### Roteiro de teste operacional
1. **Inicialização:** abrir app; status deve indicar cliente configurado.
2. **GET /geo/cities:** digitar `San` no prefixo de cidade e clicar "Buscar Cidades (GET)". Esperado: tabela preenchida com cidades e status com quantidade retornada.
3. **GET /geo/cities/{id}:** selecionar uma cidade na tabela e clicar "Detalhes Cidade (GET)". Esperado: área de detalhes com população, coordenadas, elevação e timezone.
4. **GET /geo/countries:** digitar `Bra` no prefixo de país e clicar "Buscar Países (GET)". Esperado: tabela de países com Brasil/BR.
5. **Erro de autenticação:** remover chave inválida; esperado: mensagem 401/403 orientando verificar chave.
6. **Limite de plano:** muitas requisições podem gerar 429; aguardar conforme plano.

## 4. Entrega
- Projeto NetBeans clássico com código-fonte e `dist/ProjetoRestSD.jar`.
- Documento oficial em LaTeX: `docs/Entrega.tex` (PDF: `docs/Entrega.pdf`); resumo em `docs/Entrega.md`.
- Pitch: slides em `docs/Pitch.pdf` (fonte em `docs/Pitch.tex`) e roteiro com as falas em `docs/Pitch-Falas.md`. Gravar vídeo de até 3 minutos demonstrando as chamadas GET e informar o link na entrega do Canvas. Apenas um membro envia, listando a equipe.
