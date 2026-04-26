# APS — Indicadores Emergéticos na Agricultura de Grãos

> Trabalho de LPOO · Ciência da Computação, 3º Semestre · UNIP Marquês · 1/2025

Aplicativo desktop desenvolvido em **Java 21 + Swing** para calcular e visualizar indicadores emergéticos aplicados à agricultura de grãos. O sistema permite selecionar insumos, inserir quantidades e acompanhar em tempo real a distribuição de emergia por tipo (Renovável, Não-renovável e Econômico) por meio de gráficos de barras.

---

## Funcionalidades

| Tela            | Descrição                                                                    |
|-----------------|------------------------------------------------------------------------------|
| **Início**      | Tela de boas-vindas com carrossel de citações sobre emergia                  |
| **Conceito**    | Explicação sobre o que é emergia e sua aplicação na agricultura              |
| **Metodologia** | Descrição da metodologia de cálculo utilizada                                |
| **Calcular**    | Seleção de insumo, entrada de quantidade e geração de gráfico em tempo real  |
| **Relatórios**  | Tabela e gráfico com o histórico completo da sessão                          |

- 15 insumos pré-carregados com valores SEJ reais (solar, diesel, soja, milho, trigo, água e outros)
- Acesso direto ao menu — sem login ou cadastro
- 100% offline, sem necessidade de internet

---

## Tecnologias

| Tecnologia  | Versão   | Uso                         |
|-------------|----------|-----------------------------|
| Java        | 21       | Linguagem principal         |
| Java Swing  | —        | Interface gráfica           |
| JFreeChart  | 1.2.2.1  | Gráficos de barras          |
| SQLite JDBC | 3.43.2.1 | Banco de dados embutido     |
| MigLayout   | 3.7.4    | Layout de componentes Swing |
| PDFBox      | 2.0.27   | Dependência transitiva      |

> Todas as bibliotecas já estão incluídas na pasta `lib/`. Nenhum download adicional é necessário.

---

## Instalação

### Requisitos

- Windows 10 / 11 (64-bit)
- `winget` — incluso no Windows 10 (1809+) e Windows 11
- ~500 MB de espaço livre (inclui o JDK)

### Setup automático (recomendado)

1. Clique com o botão direito em **`setup.bat`**
2. Selecione **"Executar como administrador"**
3. Aguarde — o script irá:
   - Verificar se o JDK 21 já está instalado
   - Instalar o **Microsoft OpenJDK 21** via `winget` (se necessário)
   - Compilar todo o projeto
   - Gerar o `run.bat`
4. Execute **`run.bat`** para iniciar o aplicativo

### Setup manual

**1. Instalar o JDK 21** (como administrador):
```
winget install --id Microsoft.OpenJDK.21 --accept-source-agreements --accept-package-agreements
```

**2. Compilar:**
```
dir /b /s src\*.java > _src.txt
javac --enable-preview --release 21 -encoding UTF-8 -cp "lib\*" -d out\classes @_src.txt
del _src.txt
xcopy /E /I /Y src\view\resources out\classes\view\resources
```

**3. Executar:**
```
java --enable-preview -cp "out\classes;lib\*" Main
```

---

## Executar pelo IntelliJ IDEA

O projeto já possui a configuração do IntelliJ (`.idea/` e `APS-Emergia.iml`) pronta para uso.

**Instalar o IntelliJ Community (gratuito):**
```
winget install --id JetBrains.IntelliJIDEA.Community --accept-source-agreements --accept-package-agreements
```

**Passos:**
1. Abra o IntelliJ → **Open** → selecione a pasta do projeto
2. Aguarde a indexação (o JDK 21 é detectado automaticamente)
3. Pressione **Shift + F10** ou clique no botão **Run** ▶

---

## Estrutura do Projeto

```
APS-Emergia-Java/
│
├── src/
│   ├── Main.java                        # Ponto de entrada
│   ├── model/
│   │   ├── CalculadoraEmergia.java      # Cálculo dos indicadores emergéticos
│   │   ├── ConectarBD.java              # Conexão com SQLite
│   │   ├── InicializadorBanco.java      # Criação das tabelas e dados iniciais
│   │   └── SessaoHistorico.java         # Histórico em memória da sessão atual
│   └── view/
│       ├── components/
│       │   ├── BackgroundPanel.java     # Painel com imagem de fundo
│       │   └── RoundedBorder.java       # Borda arredondada customizada
│       ├── resources/
│       │   └── imagens/                 # Assets de imagem (JPG / PNG)
│       └── screens/
│           ├── MainMenu.java            # Menu principal com navegação lateral
│           ├── TelaInicio.java          # Tela de boas-vindas
│           ├── TelaConceito.java        # Conceitos de emergia
│           ├── TelaMetodologia.java     # Metodologia de cálculo
│           ├── TelaCalculo.java         # Calculadora de emergia com gráfico
│           └── TelaRelatorio.java       # Relatório com histórico e gráfico
│
├── lib/                                 # Bibliotecas JAR (já incluídas)
├── out/                                 # Classes compiladas (gerado pelo setup.bat)
│
├── setup.bat                            # Instalação e compilação automática
├── run.bat                              # Execução do app (gerado pelo setup.bat)
└── README.md                            # Este arquivo
```

---

## Resolução de Problemas

| Problema | Solução |
|---|---|
| `winget` não reconhecido | Atualize o Windows ou instale o [App Installer](https://apps.microsoft.com/detail/9NBLGGH4NNS1) |
| `java` não encontrado após instalar | Feche o terminal e abra um novo; ou execute `setup.bat` novamente |
| Nada acontece ao clicar em uma aba | Execute `setup.bat` novamente para recompilar |
| Erro de compilação com `--enable-preview` | Confirme que o JDK é exatamente a versão 21 (`javac -version`) |
| `setup.bat` falha ao instalar o JDK | Execute o script como **administrador** (botão direito → Executar como administrador) |
| IntelliJ não reconhece o SDK | Vá em **File → Project Structure → SDK** e selecione o JDK 21 manualmente |

---

## Equipe

| Nome               |
|--------------------|
| Higor Cadamuro     |
| Gustavo Alcântara  |
| Yurie Gabryel      |
| Ikenna Daniel      |
| Vinicius Viscaino  |

**Turmas:** CC3P13 e CC3Q13 · UNIP Marquês · Janeiro de 2025
