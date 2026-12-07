import java.util.ArrayList;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class GerenciadorDespesas {

    private ArrayList<Despesa> despesas;

    public GerenciadorDespesas() {
        despesas = new ArrayList<>();
    }

    public void cadastrarDespesa(Despesa despesa) {
        despesas.add(despesa);
    }

    public ArrayList<Despesa> listarDespesas() {
        return despesas;
    }

    public boolean editarDespesa(int id, String descricao, double valor, String categoria, String data) {

        for (Despesa despesa : despesas) {

            if (despesa.getId() == id) {

                despesa.setDescricao(descricao);
                despesa.setValor(valor);
                despesa.setCategoria(categoria);
                despesa.setData(data);

                return true;
            }
        }

        return false;
    }

    public boolean excluirDespesa(int id) {

        for (int i = 0; i < despesas.size(); i++) {

            if (despesas.get(i).getId() == id) {
                despesas.remove(i);
                return true;
            }
        }

        return false;
    }

    public double calcularTotal() {

        double total = 0;

        for (Despesa despesa : despesas) {
            total += despesa.getValor();
        }

        return total;
    }

    private final String arquivo = "despesas.csv";

    public void salvarDespesas() {

        try {
            FileWriter escritor = new FileWriter(arquivo);

            for (Despesa despesa : despesas) {

                escritor.write(
                        despesa.getId() + ";" +
                                despesa.getDescricao() + ";" +
                                despesa.getValor() + ";" +
                                despesa.getCategoria() + ";" +
                                despesa.getData() + "\n");
            }

            escritor.close();

        } catch (IOException e) {
            System.out.println("Erro ao salvar despesas: " + e.getMessage());
        }
    }

    public void carregarDespesas() {

        try {
            BufferedReader leitor = new BufferedReader(new FileReader(arquivo));

            String linha;

            while ((linha = leitor.readLine()) != null) {

                String[] dados = linha.split(";");

                int id = Integer.parseInt(dados[0]);
                String descricao = dados[1];
                double valor = Double.parseDouble(dados[2]);
                String categoria = dados[3];
                String data = dados[4];

                Despesa despesa = new Despesa(
                        id, descricao, valor, categoria, data);

                despesas.add(despesa);
            }

            leitor.close();

        } catch (IOException e) {
            System.out.println("Arquivo de despesas ainda não encontrado.");
        }
    }

    public int gerarProximoId() {

        int maiorId = 0;

        for (Despesa despesa : despesas) {

            if (despesa.getId() > maiorId) {
                maiorId = despesa.getId();
            }
        }

        return maiorId + 1;
    }

}