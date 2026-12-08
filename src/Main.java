
// Importa a classe SwingUtilities, utilizada para controlar
// a execução de tarefas relacionadas à interface gráfica Swing.
import javax.swing.SwingUtilities;

// Declara a classe principal do programa.
public class Main {

    // Método principal do Java.
    // É o primeiro método executado quando iniciamos o programa.
    public static void main(String[] args) {

        // Cria um objeto da classe GerenciadorDespesas.
        // Esse objeto será responsável por gerenciar as despesas.
        GerenciadorDespesas gerenciador = new GerenciadorDespesas();

        // Carrega as despesas salvas no arquivo despesas.csv.
        // Assim, os dados cadastrados anteriormente são recuperados
        // quando o programa é iniciado.
        gerenciador.carregarDespesas();

        // Agenda a criação da interface gráfica para ser executada
        // na Event Dispatch Thread (EDT), responsável pelos eventos
        // e atualizações da interface Swing.
        SwingUtilities.invokeLater(() -> {

            // Cria a janela principal do sistema.
            // O gerenciador é passado como parâmetro para que a tela
            // possa acessar e manipular as despesas.
            TelaPrincipal tela = new TelaPrincipal(gerenciador);

            // Torna a janela visível para o usuário.
            tela.setVisible(true);

        });
    }
}