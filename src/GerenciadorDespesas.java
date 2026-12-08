
// Importa ArrayList, utilizado para armazenar as despesas em uma lista dinâmica.
import java.util.ArrayList;

// Imports utilizados na leitura e gravação de arquivos.
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

// Classe responsável por gerenciar as despesas do sistema.
public class GerenciadorDespesas {

    // Lista que armazena os objetos da classe Despesa em memória.
    private ArrayList<Despesa> despesas;

    // Construtor da classe.
    // É executado quando criamos um objeto GerenciadorDespesas.
    public GerenciadorDespesas() {

        // Inicializa a lista de despesas vazia.
        despesas = new ArrayList<>();
    }

    // Método responsável por cadastrar uma nova despesa.
    // Recebe um objeto Despesa como parâmetro.
    public void cadastrarDespesa(Despesa despesa) {

        // Adiciona o objeto recebido à lista.
        despesas.add(despesa);
    }

    // Método que retorna a lista de despesas cadastradas.
    public ArrayList<Despesa> listarDespesas() {

        return despesas;
    }

    // Método responsável por editar uma despesa pelo seu ID.
    // Retorna true se encontrar e editar a despesa.
    // Retorna false se não encontrar.
    public boolean editarDespesa(int id, String descricao, double valor, String categoria, String data) {

        // Percorre todas as despesas da lista.
        // Pesquisa linear: verifica os elementos um por um.
        for (Despesa despesa : despesas) {

            // Verifica se o ID da despesa atual é igual ao ID procurado.
            if (despesa.getId() == id) {

                // Atualiza os dados da despesa encontrada.
                despesa.setDescricao(descricao);
                despesa.setValor(valor);
                despesa.setCategoria(categoria);
                despesa.setData(data);

                // Informa que a edição foi realizada.
                return true;
            }
        }

        // Se terminar o laço sem encontrar o ID, retorna false.
        return false;
    }

    // Método responsável por excluir uma despesa pelo ID.
    public boolean excluirDespesa(int id) {

        // Percorre a lista utilizando um índice.
        for (int i = 0; i < despesas.size(); i++) {

            // Compara o ID da despesa atual com o ID procurado.
            if (despesas.get(i).getId() == id) {

                // Remove a despesa da lista.
                despesas.remove(i);

                // Informa que a exclusão foi realizada.
                return true;
            }
        }

        // Retorna false caso nenhuma despesa seja encontrada.
        return false;
    }

    // Método responsável por calcular a soma dos valores das despesas.
    public double calcularTotal() {

        // Inicializa a variável total com zero.
        double total = 0;

        // Percorre todas as despesas utilizando um for.
        for (Despesa despesa : despesas) {

            // Adiciona o valor da despesa atual ao total.
            total += despesa.getValor();
        }

        // Retorna o valor total calculado.
        return total;
    }

    // Define o nome do arquivo utilizado para armazenar os dados.
    // final indica que essa referência não será reatribuída.
    private final String arquivo = "despesas.csv";

    // Método responsável por salvar as despesas no arquivo CSV.
    public void salvarDespesas() {

        // try permite executar operações que podem gerar erros.
        try {

            // Abre o arquivo para escrita.
            FileWriter escritor = new FileWriter(arquivo);

            // Percorre todas as despesas cadastradas.
            for (Despesa despesa : despesas) {

                // Escreve os dados da despesa no arquivo.
                // O ponto e vírgula separa os campos.
                // O \n indica a quebra de linha.
                escritor.write(
                        despesa.getId() + ";" +
                                despesa.getDescricao() + ";" +
                                despesa.getValor() + ";" +
                                despesa.getCategoria() + ";" +
                                despesa.getData() + "\n");
            }

            // Fecha o arquivo após terminar a gravação.
            escritor.close();

            // Captura possíveis erros durante a gravação.
        } catch (IOException e) {

            // Exibe uma mensagem com a descrição do erro.
            System.out.println("Erro ao salvar despesas: " + e.getMessage());
        }
    }

    // Método responsável por carregar as despesas salvas no CSV.
    public void carregarDespesas() {

        // try permite tratar possíveis erros na leitura do arquivo.
        try {

            // Abre o arquivo para leitura.
            // FileReader abre o arquivo e BufferedReader facilita a leitura.
            BufferedReader leitor = new BufferedReader(new FileReader(arquivo));

            // Variável que receberá cada linha do arquivo.
            String linha;

            // Lê uma linha por vez enquanto houver conteúdo.
            // Quando readLine() retorna null, a leitura termina.
            while ((linha = leitor.readLine()) != null) {

                // Divide a linha em partes utilizando o ponto e vírgula.
                String[] dados = linha.split(";");

                // Converte os dados de texto para seus respectivos tipos.
                int id = Integer.parseInt(dados[0]);
                String descricao = dados[1];
                double valor = Double.parseDouble(dados[2]);
                String categoria = dados[3];
                String data = dados[4];

                // Cria novamente o objeto Despesa com os dados recuperados.
                Despesa despesa = new Despesa(
                        id, descricao, valor, categoria, data);

                // Adiciona a despesa recuperada à lista em memória.
                despesas.add(despesa);
            }

            // Fecha o arquivo após terminar a leitura.
            leitor.close();

            // Trata o erro caso o arquivo não exista ou não possa ser lido.
        } catch (IOException e) {

            // Exibe uma mensagem informando que o arquivo não foi encontrado.
            System.out.println("Arquivo de despesas ainda não encontrado.");
        }
    }

    // Método responsável por gerar automaticamente o próximo ID.
    public int gerarProximoId() {

        // Inicializa a variável com zero.
        int maiorId = 0;

        // Percorre todas as despesas cadastradas.
        for (Despesa despesa : despesas) {

            // Verifica se o ID atual é maior que o maior ID encontrado.
            if (despesa.getId() > maiorId) {

                // Atualiza o maior ID.
                maiorId = despesa.getId();
            }
        }

        // Retorna o maior ID encontrado acrescido de um.
        return maiorId + 1;
    }

    // Método responsável por ordenar as despesas pelo valor.
    // Utiliza o algoritmo Bubble Sort em ordem crescente.
    public void ordenarPorValor() {

        // Primeiro laço: controla as passagens pela lista.
        for (int i = 0; i < despesas.size() - 1; i++) {

            // Segundo laço: percorre e compara os elementos vizinhos.
            for (int j = 0; j < despesas.size() - 1 - i; j++) {

                // Verifica se o valor atual é maior que o próximo.
                if (despesas.get(j).getValor() > despesas.get(j + 1).getValor()) {

                    // Guarda temporariamente a despesa atual.
                    Despesa temporaria = despesas.get(j);

                    // Coloca a próxima despesa na posição atual.
                    despesas.set(j, despesas.get(j + 1));

                    // Coloca a despesa guardada na posição seguinte.
                    despesas.set(j + 1, temporaria);
                }
            }
        }
    }

}
