APS — Indicadores emergéticos na agricultura de grãos
Trabalho LPOO - UNIP

 ESTRUTURA DO PROJETO:
├── database/
│   └── dados_emergia.db   - Banco de dados SQLite com insumos e usuários.
├── lib/
│   ├── sqlite-jdbc-3.43.2.1.jar
│   ├── jfreechart-1.2.2.1.jar
│   ├── miglayout-3.7.4.jar
│   ├── jakarta.servlet-api-1.2.2.1.jar
│   └── slf4j-api-1.7.36.jar
├── src/
│   └── view/
│       └── screens/   - Todas as telas: Login, Cadastro, Cálculo, Relatório etc.
│   └── model/         - Classes de controle de banco e lógica.

COMO EXECUTAR O PROJETO:

1. Abra o projeto no IntelliJ IDEA (ou outra IDE compatível com Java)
2. Vá em: File > Project Structure > Libraries
3. Clique em + e selecione TODOS os arquivos dentro da pasta `lib/`
4. Rode o projeto pela classe `Main.java`

FUNCIONALIDADES:

- Cadastro e login de usuários
- Cálculo de emergia por insumo com gráfico por tipo (Renovável, Não-renovável, Econômico)
- Relatório com histórico das simulações realizadas
- Banco de dados embutido (SQLite)

OBSERVAÇÕES:

- Todos os dados estão prontos no banco (insumos com SEJ, tipo e unidade)
- O projeto não exige conexão com internet
- A exportação para PDF foi removida por simplificação (evita dependência externa `commons-logging`)
- Evite mudar o nome das pastas `database/` e `lib/` para não quebrar o caminho interno

Desenvolvido por:

Higor Cadamuro, Gustavo Alcântara, Yurie Gabryel, Ikenna Daniel e Vinicius Viscaino.
CC3P13 e CC3Q13 — UNIP Marquês, 1/2025.

