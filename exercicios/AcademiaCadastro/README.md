# 🏋️ Cadastro de Alunos de Academia

Programa desenvolvido em Java com interface gráfica Swing, conforme a proposta do trabalho prático de LPII. O sistema permite preencher os dados de um aluno de academia, gravar no banco de dados SQL Server e mostrar os dados da tela em formato JSON.

## ✨ Funcionalidades

A aplicação atende aos itens solicitados no trabalho:

- **Cadastro de aluno:** tela com os campos Nome, Idade, Peso, Altura e Objetivo.
- **Incluir:** cria um objeto `Aluno` com os valores da tela e grava no banco de dados com `PreparedStatement`, sem consistência dos campos.
- **Limpar:** apaga o conteúdo de todos os campos da tela.
- **Apresenta Dados:** pega os dados da tela, monta o JSON manualmente (sem bibliotecas externas) e mostra em um `JOptionPane`.
- **Sair:** fecha a tela e encerra o programa.
- **Tratamento de erros:** uso básico de `try` e `catch`, com mensagem de sucesso ou erro em um `JOptionPane`.

## 🖥️ Interface

A tela possui:

- Campos **Nome**, **Idade**, **Peso**, **Altura** e **Objetivo**;
- Botões **Incluir**, **Limpar**, **Apresenta Dados** e **Sair**.

Exemplo do JSON mostrado no botão Apresenta Dados:

```json
{"nome":"Carlos","idade":25,"peso":80.5,"altura":1.78,"objetivo":"Hipertrofia"}
```

Os números usam ponto como separador decimal.

## 💻 Tecnologias e Conceitos Aplicados

- **Linguagem:** Java (JDK 8 ou superior)
- **Interface gráfica:** Swing (`JFrame`, `JTextField`, `JButton`, `JOptionPane`) com `GridBagLayout`
- **Banco de dados:** Microsoft SQL Server
- **Conexão:** JDBC com o driver `mssql-jdbc`
- **IDE:** NetBeans (projeto Java with Ant)
- **Conceitos explorados:**
  - Classe de modelo com atributos privados, `get` e `set`
  - Padrão DAO simples para separar o acesso ao banco
  - `PreparedStatement` para o `INSERT`
  - Conversão de `String` para `int` e `float`
  - Montagem manual de JSON com concatenação de `String`
  - Eventos de botão com `ActionListener`

## 🗄️ Banco de Dados

O script `criar_banco.sql` cria o banco `AcademiaDB` e a tabela `alunos`:

| Coluna   | Tipo         |
|----------|--------------|
| id       | INT IDENTITY |
| nome     | VARCHAR(100) |
| idade    | INT          |
| peso     | FLOAT        |
| altura   | FLOAT        |
| objetivo | VARCHAR(100) |

## 📁 Arquivos

```
AcademiaCadastro/
├── build.xml
├── manifest.mf
├── criar_banco.sql
├── nbproject/
│   ├── build-impl.xml
│   ├── project.properties
│   └── project.xml
├── lib/
│   └── LEIA-ME.txt
└── src/
    └── br/edu/ifsp/academia/
        ├── Conexao.java
        ├── Aluno.java
        ├── AlunoDAO.java
        └── TelaCadastro.java
```

- `Conexao.java`: retorna a conexão JDBC com o SQL Server (URL, usuário e senha ficam como constantes).
- `Aluno.java`: classe com os atributos nome, idade, peso, altura e objetivo.
- `AlunoDAO.java`: método `inserir`, que faz o `INSERT` no banco.
- `TelaCadastro.java`: tela com os campos e os quatro botões, além do método `main`.
- `criar_banco.sql`: script que cria o banco e a tabela.

## 🚀 Como Executar no NetBeans

1. Abra o NetBeans.
2. Selecione **File > Open Project**.
3. Escolha a pasta do projeto `AcademiaCadastro`.
4. Baixe o driver `mssql-jdbc` e coloque o `.jar` na pasta `lib` com o nome `mssql-jdbc.jar` (ou adicione em **Libraries > Add JAR/Folder**).
5. Execute o `criar_banco.sql` no SQL Server Management Studio.
6. Em `Conexao.java`, ajuste o usuário e a senha para os da sua instância do SQL Server.
7. Execute a classe principal `br.edu.ifsp.academia.TelaCadastro`.

## ⌨️ Como Executar pelo Terminal

Na pasta do projeto, compile os arquivos Java:

```bash
mkdir -p build/classes
javac -encoding UTF-8 -d build/classes src/br/edu/ifsp/academia/*.java
```

Execute o programa (no Windows, troque `:` por `;` no classpath):

```bash
java -cp "build/classes:lib/mssql-jdbc.jar" br.edu.ifsp.academia.TelaCadastro
```
