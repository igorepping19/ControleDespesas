import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import java.awt.*;

public class TelaPrincipal extends JFrame {

    private GerenciadorDespesas gerenciador;
    private JTable tabelaDespesas;
    private DefaultTableModel modeloTabela;
    private JLabel labelTotal;

    public TelaPrincipal(GerenciadorDespesas gerenciador) {

        this.gerenciador = gerenciador;

        setTitle("Controle de Despesas");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(new BorderLayout());

        // Cabeçalho
        JPanel painelCabecalho = new JPanel();

        painelCabecalho.setBackground(new Color(35, 45, 60));
        painelCabecalho.setPreferredSize(new Dimension(800, 80));

        JLabel titulo = new JLabel("CONTROLE DE DESPESAS");

        titulo.setForeground(Color.WHITE);
        titulo.setFont(new Font("Arial", Font.BOLD, 24));

        painelCabecalho.add(titulo);

        add(painelCabecalho, BorderLayout.NORTH);
        // Painel de ações
        JPanel painelAcoes = new JPanel();

        painelAcoes.setLayout(new FlowLayout(FlowLayout.CENTER, 20, 20));

        // Botões
        JButton botaoCadastrar = new JButton("Cadastrar despesa");
        JButton botaoEditar = new JButton("Editar despesa");
        JButton botaoExcluir = new JButton("Excluir despesa");

        // Adicionando os botões ao painel
        painelAcoes.add(botaoCadastrar);
        painelAcoes.add(botaoEditar);
        painelAcoes.add(botaoExcluir);

        labelTotal = new JLabel("Total de despesas: R$ 0,00");

        labelTotal.setFont(new Font("Arial", Font.BOLD, 16));

        painelAcoes.add(labelTotal);

        // Adicionando o painel à janela
        add(painelAcoes, BorderLayout.CENTER);

        // Tabela de despesas
        String[] colunas = {
                "ID",
                "Descrição",
                "Valor",
                "Categoria",
                "Data"
        };

        modeloTabela = new DefaultTableModel(colunas, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tabelaDespesas = new JTable(modeloTabela);

        JScrollPane painelTabela = new JScrollPane(tabelaDespesas);

        add(painelTabela, BorderLayout.SOUTH);

        atualizarTabela();

        botaoCadastrar.addActionListener(e -> abrirFormularioCadastro());
        botaoEditar.addActionListener(e -> editarDespesa());
        botaoExcluir.addActionListener(e -> excluirDespesa());
    }

    private void abrirFormularioCadastro() {

        JTextField campoDescricao = new JTextField();
        JTextField campoValor = new JTextField();
        JTextField campoData = new JTextField();

        String[] categorias = {
                "Alimentação",
                "Transporte",
                "Moradia",
                "Saúde",
                "Educação",
                "Lazer",
                "Outros"
        };

        JComboBox<String> campoCategoria = new JComboBox<>(categorias);

        JPanel painel = new JPanel(new GridLayout(0, 2, 5, 10));

        painel.add(new JLabel("Descrição:"));
        painel.add(campoDescricao);

        painel.add(new JLabel("Valor:"));
        painel.add(campoValor);

        painel.add(new JLabel("Categoria:"));
        painel.add(campoCategoria);

        painel.add(new JLabel("Data (DD/MM/AAAA):"));
        painel.add(campoData);

        int resultado = JOptionPane.showConfirmDialog(
                this,
                painel,
                "Cadastrar despesa",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE);

        if (resultado == JOptionPane.OK_OPTION) {

            try {

                String descricao = campoDescricao.getText();
                double valor = Double.parseDouble(
                        campoValor.getText().replace(",", "."));
                String categoria = (String) campoCategoria.getSelectedItem();
                String data = campoData.getText();

                if (descricao.isBlank() || data.isBlank() || valor <= 0) {
                    JOptionPane.showMessageDialog(this, "Preencha os campos corretamente.");
                    return;
                }

                int id = gerenciador.gerarProximoId();

                Despesa despesa = new Despesa(
                        id, descricao, valor, categoria, data);

                gerenciador.cadastrarDespesa(despesa);
                gerenciador.salvarDespesas();
                atualizarTabela();

                JOptionPane.showMessageDialog(
                        this,
                        "Despesa cadastrada com sucesso!");

            } catch (NumberFormatException e) {

                JOptionPane.showMessageDialog(
                        this,
                        "Informe um valor numérico válido.");
            }
        }
    }

    private void atualizarTabela() {

        modeloTabela.setRowCount(0);

        for (Despesa despesa : gerenciador.listarDespesas()) {

            modeloTabela.addRow(new Object[] {
                    despesa.getId(),
                    despesa.getDescricao(),
                    despesa.getValor(),
                    despesa.getCategoria(),
                    despesa.getData()
            });
        }
        atualizarTotal();
    }

    private void editarDespesa() {

        int linhaSelecionada = tabelaDespesas.getSelectedRow();

        if (linhaSelecionada == -1) {
            JOptionPane.showMessageDialog(
                    this,
                    "Selecione uma despesa para editar.");
            return;
        }

        int id = (int) modeloTabela.getValueAt(linhaSelecionada, 0);

        String descricao = (String) modeloTabela.getValueAt(linhaSelecionada, 1);
        double valor = (double) modeloTabela.getValueAt(linhaSelecionada, 2);
        String categoria = (String) modeloTabela.getValueAt(linhaSelecionada, 3);
        String data = (String) modeloTabela.getValueAt(linhaSelecionada, 4);

        JTextField campoDescricao = new JTextField(descricao);
        JTextField campoValor = new JTextField(String.valueOf(valor));
        JTextField campoData = new JTextField(data);

        String[] categorias = {
                "Alimentação", "Transporte", "Moradia",
                "Saúde", "Educação", "Lazer", "Outros"
        };

        JComboBox<String> campoCategoria = new JComboBox<>(categorias);
        campoCategoria.setSelectedItem(categoria);

        JPanel painel = new JPanel(new GridLayout(0, 2, 5, 10));

        painel.add(new JLabel("Descrição:"));
        painel.add(campoDescricao);

        painel.add(new JLabel("Valor:"));
        painel.add(campoValor);

        painel.add(new JLabel("Categoria:"));
        painel.add(campoCategoria);

        painel.add(new JLabel("Data (DD/MM/AAAA):"));
        painel.add(campoData);

        int resultado = JOptionPane.showConfirmDialog(
                this,
                painel,
                "Editar despesa",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE);

        if (resultado == JOptionPane.OK_OPTION) {

            try {

                String novaDescricao = campoDescricao.getText();

                double novoValor = Double.parseDouble(
                        campoValor.getText().replace(",", "."));

                String novaCategoria = (String) campoCategoria.getSelectedItem();
                String novaData = campoData.getText();

                if (novaDescricao.isBlank() || novaData.isBlank() || novoValor <= 0) {

                    JOptionPane.showMessageDialog(
                            this,
                            "Preencha os campos corretamente.");

                    return;
                }

                gerenciador.editarDespesa(
                        id,
                        novaDescricao,
                        novoValor,
                        novaCategoria,
                        novaData);

                gerenciador.salvarDespesas();

                atualizarTabela();

                JOptionPane.showMessageDialog(
                        this,
                        "Despesa atualizada com sucesso!");

            } catch (NumberFormatException e) {

                JOptionPane.showMessageDialog(
                        this,
                        "Informe um valor numérico válido.");
            }
        }
    }

    private void excluirDespesa() {

        int linhaSelecionada = tabelaDespesas.getSelectedRow();

        if (linhaSelecionada == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Selecione uma despesa para excluir.");

            return;
        }

        int id = (int) modeloTabela.getValueAt(linhaSelecionada, 0);

        int confirmacao = JOptionPane.showConfirmDialog(
                this,
                "Deseja realmente excluir esta despesa?",
                "Confirmar exclusão",
                JOptionPane.YES_NO_OPTION);

        if (confirmacao == JOptionPane.YES_OPTION) {

            gerenciador.excluirDespesa(id);

            gerenciador.salvarDespesas();

            atualizarTabela();

            JOptionPane.showMessageDialog(
                    this,
                    "Despesa excluída com sucesso!");
        }
    }

    private void atualizarTotal() {

        double total = gerenciador.calcularTotal();

        labelTotal.setText(
                String.format("Total de despesas: R$ %.2f", total));
    }
}