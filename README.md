# Controle de Despesas Pessoais

Aplicação desktop desenvolvida em Java para gerenciamento de despesas pessoais, permitindo cadastrar, visualizar, editar e excluir registros por meio de uma interface gráfica.

O projeto foi desenvolvido como atividade acadêmica, com o objetivo de praticar conceitos de Programação Orientada a Objetos, manipulação de arquivos e desenvolvimento de interfaces gráficas em Java.

## Funcionalidades

- **Cadastrar despesas:** registro de descrição, valor, categoria e data.
- **Listar despesas:** visualização dos registros em uma tabela.
- **Editar despesas:** atualização das informações de uma despesa cadastrada.
- **Excluir despesas:** remoção de registros com confirmação.
- **Calcular total:** atualização automática do valor total das despesas.
- **Salvar dados:** armazenamento das informações em arquivo CSV.
- **Carregar dados:** recuperação automática dos registros ao iniciar o programa.
- **Validação de campos:** verificação de informações obrigatórias e valores inválidos.

## Tecnologias utilizadas

- Java
- Java Swing (interface gráfica)
- Programação Orientada a Objetos (POO)
- ArrayList
- Manipulação de arquivos
- Persistência de dados em CSV

## Estrutura do projeto

```text
ControleDespesas/
│
├── src/
│   ├── Despesa.java
│   ├── GerenciadorDespesas.java
│   ├── Main.java
│   └── TelaPrincipal.java
│
├── bin/
│
├── despesas.csv
│
└── README.md
```

## Como executar

### Pré-requisitos

- Java JDK instalado.
- Visual Studio Code ou outra IDE com suporte a Java.

### Pelo terminal

Clone o repositório:

```bash
git clone URL_DO_REPOSITORIO
```

Entre na pasta do projeto:

```bash
cd ControleDespesas
```

Compile os arquivos:

```bash
javac -d bin src/Despesa.java src/GerenciadorDespesas.java src/TelaPrincipal.java src/Main.java
```

Execute a aplicação:

```bash
java -cp bin Main
```

## Persistência de dados

Os registros são armazenados localmente no arquivo `despesas.csv`.

Ao iniciar a aplicação, os dados são carregados automaticamente. Sempre que uma despesa é cadastrada, editada ou excluída, o
