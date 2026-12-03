# ProjetoRestSD - Cliente REST GeoDB Cities

Cliente desktop Java (Swing) que consome a API REST GeoDB Cities via RapidAPI.

## Requisitos atendidos
- Módulo cliente desktop (Java Swing).
- Acesso à API REST com chamadas GET (mínimo exigido): busca de cidades, detalhes de cidade e busca de países.
- Projeto NetBeans clássico (Ant), com JAR executável em `dist/ProjetoRestSD.jar`.

## Estrutura
- `src/br/projeto/restsd/ui/MainFrame.java` - interface Swing e ações do usuário.
- `src/br/projeto/restsd/client/GeoDbClient.java` - cliente HTTP/REST (GET).
- `src/br/projeto/restsd/client/GeoDbConfig.java` - configuração/chave RapidAPI.
- `src/br/projeto/restsd/client/SimpleJson.java` - parser JSON leve (sem dependências externas).
- `src/br/projeto/restsd/model/` - modelos `CitySummary`, `CityDetails`, `Country`.
- `config.example.properties` - modelo de configuração.
- `docs/Entrega.md` - documento exigido pela atividade.

## Pré-requisitos
- JDK 11+ (projeto testado com JDK 21).
- NetBeans (recomendado) ou Ant/JDK para build manual.
- Chave RapidAPI para a API GeoDB Cities.

## Configuração da chave
1. Copie `config.example.properties` para `config.properties`.
2. Edite `config.properties`:

```properties
rapidapi.key=SUA_CHAVE_RAPIDAPI
rapidapi.host=wft-geo-db.p.rapidapi.com
rapidapi.baseUrl=https://wft-geo-db.p.rapidapi.com/v1
```

Alternativa: definir variável de ambiente `RAPIDAPI_KEY`.

## Execução no NetBeans
1. `File > Open Project` e selecione a pasta `ProjetoRestSD`.
2. Confirme `config.properties` na raiz do projeto.
3. Clique em **Run Project** (F6). A classe principal é `br.projeto.restsd.ui.MainFrame`.

## Build/execução manual (JDK)
Na raiz do projeto:

```powershell
$env:JAVA_HOME="CAMINHO_ATE_JDK\.jdks\ms-21.0.7"
New-Item -ItemType Directory -Force build\classes,dist | Out-Null
$files = Get-ChildItem -Recurse src -Filter *.java | % FullName
& "$env:JAVA_HOME\bin\javac.exe" -d build\classes -encoding UTF-8 $files
& "$env:JAVA_HOME\bin\jar.exe" --create --file dist\ProjetoRestSD.jar --manifest manifest.mf -C build\classes .
& "$env:JAVA_HOME\bin\java.exe" -jar dist\ProjetoRestSD.jar
```

## Teste operacional rápido
1. Abra a aplicação.
2. Em "Prefixo cidade", informe `San` e clique **Buscar Cidades (GET)**. Deve preencher a tabela.
3. Selecione uma cidade e clique **Detalhes Cidade (GET)**. Deve exibir detalhes.
4. Em "Prefixo país", informe `Bra` e clique **Buscar Países (GET)**. Deve preencher a tabela de países.
5. Em caso de erro 401/403, revise a chave RapidAPI; 429 indica limite do plano.

## Observações
- Não publique `config.properties` com chave real.
- O JAR gerado requer o `config.properties` na pasta de execução (ou `RAPIDAPI_KEY`).
