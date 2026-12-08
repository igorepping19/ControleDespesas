// Declara a classe Despesa.
// Essa classe representa uma despesa cadastrada no sistema.
public class Despesa {

    // Atributos privados da classe.
    // Cada atributo armazena uma informação sobre a despesa.

    private int id; // Identificador único da despesa.
    private String descricao; // Descrição da despesa.
    private double valor; // Valor financeiro da despesa.
    private String categoria; // Categoria da despesa.
    private String data; // Data em que a despesa foi realizada.

    // Construtor da classe.
    // É executado quando criamos um novo objeto Despesa.
    // Recebe os dados necessários para inicializar o objeto.
    public Despesa(int id, String descricao, double valor, String categoria, String data) {

        // A palavra "this" representa o objeto atual.
        // Ela diferencia o atributo da classe do parâmetro recebido.

        this.id = id;
        this.descricao = descricao;
        this.valor = valor;
        this.categoria = categoria;
        this.data = data;
    }

    // Métodos getters.
    // São utilizados para consultar e retornar os valores dos atributos.

    // Retorna o identificador da despesa.
    public int getId() {
        return id;
    }

    // Retorna a descrição da despesa.
    public String getDescricao() {
        return descricao;
    }

    // Retorna o valor da despesa.
    public double getValor() {
        return valor;
    }

    // Retorna a categoria da despesa.
    public String getCategoria() {
        return categoria;
    }

    // Retorna a data da despesa.
    public String getData() {
        return data;
    }

    // Métodos setters.
    // São utilizados para modificar os valores dos atributos.

    // Altera a descrição da despesa.
    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    // Altera o valor da despesa.
    public void setValor(double valor) {
        this.valor = valor;
    }

    // Altera a categoria da despesa.
    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    // Altera a data da despesa.
    public void setData(String data) {
        this.data = data;
    }
}