# ProjetoRestSD - Cliente REST GeoDB Cities

Cliente desktop Java (Swing) que consome a API REST GeoDB Cities via RapidAPI.

Apresentação Pitch: https://www.youtube.com/watch?v=bQDUdBFy2PA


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
- `docs/Entrega.tex` - documento exigido pela atividade, em LaTeX (versão compilável).
- `docs/Entrega.pdf` - PDF gerado a partir do documento em LaTeX.
- `docs/Entrega.md` - versão resumida em Markdown.
- `docs/Pitch.tex` - slides do pitch de 3 minutos, em LaTeX (Beamer).
- `docs/Pitch.pdf` - PDF gerado com os slides.
- `docs/Pitch-Falas.md` - roteiro com as falas e os tempos de cada integrante.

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
1. `File > Open Project` e selecione a pasta do projeto (`Trabalho_Rest`).
2. Confirme `config.properties` na raiz do projeto.
3. Clique em **Run Project** (F6). A classe principal é `br.projeto.restsd.ui.MainFrame`.

## Build/execução manual (JDK)
Na raiz do projeto (com `javac` e `jar` no `PATH`; caso contrário, use `%JAVA_HOME%\bin\javac` e `%JAVA_HOME%\bin\jar`):

```powershell
$env:JAVA_HOME="CAMINHO_ATE_JDK\.jdks\ms-21.0.7"
New-Item -ItemType Directory -Force build\classes,dist | Out-Null
$files = Get-ChildItem -Recurse src -Filter *.java | ForEach-Object FullName
javac --release 11 -d build\classes -encoding UTF-8 $files
jar --create --file dist\ProjetoRestSD.jar --manifest manifest.mf -C build\classes .
java -jar dist\ProjetoRestSD.jar
```

O `--release 11` mantém compatibilidade com o JDK 11 declarado em `nbproject/project.properties`.

## Teste operacional rápido
1. Abra a aplicação.
2. Em "Prefixo cidade", informe `San` e clique **Buscar Cidades (GET)**. Deve preencher a tabela.
3. Selecione uma cidade e clique **Detalhes Cidade (GET)**. Deve exibir detalhes.
4. Em "Prefixo país", informe `Bra` e clique **Buscar Países (GET)**. Deve preencher a tabela de países.
5. Em caso de erro 401/403, revise a chave RapidAPI; 429 indica limite do plano.

## Documento de entrega em LaTeX
O documento completo está em `docs/Entrega.tex` e o PDF correspondente já está em `docs/Entrega.pdf`. Para regerar o PDF:

```powershell
cd docs
pdflatex Entrega.tex
pdflatex Entrega.tex
```

(É necessário ter uma distribuição LaTeX, como TeX Live ou MiKTeX, com os pacotes padrão. Alternativamente, use `tectonic Entrega.tex`, que baixa as dependências automaticamente.)

Os slides do pitch estão em `docs/Pitch.tex` (PDF: `docs/Pitch.pdf`). Para regerar, use `pdflatex Pitch.tex` duas vezes ou `tectonic Pitch.tex`. O roteiro das falas está em `docs/Pitch-Falas.md`.

## Observações
- Não publique `config.properties` com chave real.
- O JAR gerado requer o `config.properties` na pasta de execução (ou `RAPIDAPI_KEY`).
