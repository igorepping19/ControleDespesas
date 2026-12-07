import javax.swing.SwingUtilities;

public class Main {

    public static void main(String[] args) {

        GerenciadorDespesas gerenciador = new GerenciadorDespesas();

        gerenciador.carregarDespesas();

        SwingUtilities.invokeLater(() -> {

            TelaPrincipal tela = new TelaPrincipal(gerenciador);

            tela.setVisible(true);

        });
    }
}