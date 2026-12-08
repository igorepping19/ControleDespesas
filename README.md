# Controle de Despesas

Aplicação desktop desenvolvida em Java para gerenciamento de despesas pessoais, permitindo cadastrar, visualizar, editar, excluir, pesquisar e ordenar registros por meio de uma interface gráfica.

O projeto foi desenvolvido como atividade acadêmica da disciplina de Algoritmos e Programação, com o objetivo de aplicar conceitos de Programação Orientada a Objetos, algoritmos de pesquisa e ordenação e persistência de dados.

## Funcionalidades

- **Cadastrar despesas:** registro de descrição, valor, categoria e data.
- **Listar despesas:** visualização dos registros em uma tabela.
- **Editar despesas:** atualização das informações de uma despesa cadastrada.
- **Excluir despesas:** remoção de registros com confirmação.
- **Pesquisar despesas:** localização de registros por meio do ID, utilizando pesquisa linear.
- **Ordenar despesas:** organização dos registros pelo valor, do menor para o maior, utilizando o algoritmo Bubble Sort.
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
- Algoritmo Bubble Sort
- Pesquisa Linear

## Conceitos de Algoritmos aplicados

### 1. Pesquisa Linear

Utilizada para localizar uma despesa pelo seu ID.

O algoritmo percorre os elementos da lista até encontrar o registro desejado. Essa lógica está presente nas operações de edição e exclusão.

### 2. Ordenação Bubble Sort

Utilizada para organizar as despesas pelo valor, em ordem crescente.

O algoritmo compara elementos vizinhos da lista e troca suas posições quando necessário, repetindo o processo até que os valores estejam ordenados.

### 3. Programação Orientada a Objetos

O projeto utiliza classes e objetos para organizar as responsabilidades do sistema:

- **Despesa:** representa uma despesa e seus atributos.
- **GerenciadorDespesas:** responsável pelo gerenciamento, pesquisa, ordenação e persistência dos registros.
- **TelaPrincipal:** responsável pela interface gráfica e interação com o usuário.
- **Main:** responsável pela inicialização da aplicação.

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
javac -d bin src/*.java
```

Execute a aplicação:

```bash
java -cp bin Main
```

## Persistência de dados

Os registros são armazenados localmente no arquivo `despesas.csv`.

Ao iniciar a aplicação, os dados são carregados automaticamente. Sempre que uma despesa é cadastrada, editada ou excluída, o