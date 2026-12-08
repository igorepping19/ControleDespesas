
import javax.swing.*; // Importa os componentes gráficos do Swing, como JFrame, JButton, JLabel, JTable e JOptionPane.
import javax.swing.table.DefaultTableModel; // Permite criar e manipular o modelo de dados da tabela.

import java.awt.*; // Importa recursos de layout, cores, fontes e dimensões.


// A classe TelaPrincipal herda de JFrame.
// Isso significa que ela utiliza as funcionalidades de uma janela do Java Swing.
public class TelaPrincipal extends JFrame {

    // Atributos da classe.
    // Armazenam os componentes e objetos utilizados pela interface.

    private GerenciadorDespesas gerenciador; // Objeto responsável por gerenciar as despesas.
    private JTable tabelaDespesas; // Tabela que apresenta as despesas cadastradas.
    private DefaultTableModel modeloTabela; // Modelo que controla os dados exibidos na tabela.
    private JLabel labelTotal; // Texto que apresenta o total das despesas.


    // Construtor da classe.
    // Recebe o gerenciador de despesas criado na classe Main.
    public TelaPrincipal(GerenciadorDespesas gerenciador) {

        // Armazena o objeto recebido no atributo da classe.
        this.gerenciador = gerenciador;


        // Configurações principais da janela.
        setTitle("Controle de Despesas"); // Define o título da janela.
        setSize(800, 600); // Define largura e altura da janela.
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Encerra o programa ao fechar a janela.
        setLocationRelativeTo(null); // Centraliza a janela na tela.


        // Define o layout principal da janela.
        // BorderLayout divide a janela em regiões.
        setLayout(new BorderLayout());

        // Cria um painel para organizar o cabeçalho.
        JPanel painelCabecalho = new JPanel();

        painelCabecalho.setBackground(new Color(35, 45, 60)); // Define a cor de fundo do cabeçalho.
        painelCabecalho.setPreferredSize(new Dimension(800, 80)); // Define o tamanho preferencial do painel.

        // Cria o título que aparece no cabeçalho.
        JLabel titulo = new JLabel("CONTROLE DE DESPESAS");

        titulo.setForeground(Color.WHITE); // Define a cor do texto.
        titulo.setFont(new Font("Arial", Font.BOLD, 24)); // Define fonte, estilo negrito e tamanho.

        painelCabecalho.add(titulo); // Adiciona o título ao painel.

        // Adiciona o cabeçalho na parte superior da janela.
        add(painelCabecalho, BorderLayout.NORTH);

        // Cria um painel para organizar os botões e o total.
        JPanel painelAcoes = new JPanel();

        // Define o layout FlowLayout.
        // Os componentes ficam organizados em sequência.
        // CENTER centraliza os componentes.
        // 20 e 20 representam os espaçamentos horizontal e vertical.
        painelAcoes.setLayout(new FlowLayout(FlowLayout.CENTER, 20, 20));

        // Cria os quatro botões da interface.
        JButton botaoCadastrar = new JButton("Cadastrar despesa");
        JButton botaoEditar = new JButton("Editar despesa");
        JButton botaoExcluir = new JButton("Excluir despesa");
        JButton botaoOrdenar = new JButton("Ordenar por valor");

        // Adiciona os botões ao painel de ações.
        painelAcoes.add(botaoCadastrar);
        painelAcoes.add(botaoEditar);
        painelAcoes.add(botaoExcluir);
        painelAcoes.add(botaoOrdenar);


        // Cria o texto que apresenta o total das despesas.
        labelTotal = new JLabel("Total de despesas: R$ 0,00");

        labelTotal.setFont(new Font("Arial", Font.BOLD, 16)); // Define a fonte do total.

        // Adiciona o total ao painel de ações.
        painelAcoes.add(labelTotal);


        // Adiciona o painel de ações ao centro da janela.
        add(painelAcoes, BorderLayout.CENTER);

        // Define os nomes das colunas da tabela.
        String[] colunas = {
                "ID",
                "Descrição",
                "Valor",
                "Categoria",
                "Data"
        };

        // Cria o modelo da tabela.
        // O segundo parâmetro, 0, indica que ela começa sem nenhuma linha.
        modeloTabela = new DefaultTableModel(colunas, 0) {

            // Sobrescreve o método isCellEditable da classe DefaultTableModel.
            // Isso é um exemplo de polimorfismo por sobrescrita.
            @Override
            public boolean isCellEditable(int row, int column) {

                // Retorna false para impedir que o usuário edite diretamente
                // as células da tabela.
                return false;
            }
        };

        // Cria a tabela utilizando o modelo definido anteriormente.
        tabelaDespesas = new JTable(modeloTabela);

        // Cria uma barra de rolagem para a tabela.
        JScrollPane painelTabela = new JScrollPane(tabelaDespesas);

        // Adiciona a tabela na parte inferior da janela.
        add(painelTabela, BorderLayout.SOUTH);


        // Atualiza a tabela para exibir as despesas já carregadas.
        atualizarTabela();

        // Quando o botão cadastrar for clicado,
        // executa o método abrirFormularioCadastro().
        botaoCadastrar.addActionListener(e -> abrirFormularioCadastro());

        // Quando o botão editar for clicado,
        // executa o método editarDespesa().
        botaoEditar.addActionListener(e -> editarDespesa());

        // Quando o botão excluir for clicado,
        // executa o método excluirDespesa().
        botaoExcluir.addActionListener(e -> excluirDespesa());

        // Quando o botão ordenar for clicado, executa este bloco de código.
        botaoOrdenar.addActionListener(e -> {

            gerenciador.ordenarPorValor(); // Ordena as despesas pelo valor.

            gerenciador.salvarDespesas(); // Salva a nova ordem no arquivo CSV.

            atualizarTabela(); // Atualiza a tabela para mostrar a ordem nova.
        });
    }

    // Método responsável por abrir o formulário de cadastro.
    private void abrirFormularioCadastro() {

        // Cria os campos de texto que receberão os dados do usuário.
        JTextField campoDescricao = new JTextField();
        JTextField campoValor = new JTextField();
        JTextField campoData = new JTextField();


        // Cria um vetor com as categorias disponíveis.
        String[] categorias = {
                "Alimentação",
                "Transporte",
                "Moradia",
                "Saúde",
                "Educação",
                "Lazer",
                "Outros"
        };

        // Cria uma caixa de seleção com as categorias.
        JComboBox<String> campoCategoria = new JComboBox<>(categorias);


        // Cria um painel com GridLayout.
        // 0 indica quantidade de linhas automática.
        // 2 indica duas colunas.
        // 5 e 10 definem os espaçamentos.
        JPanel painel = new JPanel(new GridLayout(0, 2, 5, 10));


        // Adiciona os rótulos e campos ao formulário.
        painel.add(new JLabel("Descrição:"));
        painel.add(campoDescricao);

        painel.add(new JLabel("Valor:"));
        painel.add(campoValor);

        painel.add(new JLabel("Categoria:"));
        painel.add(campoCategoria);

        painel.add(new JLabel("Data (DD/MM/AAAA):"));
        painel.add(campoData);


        // Exibe uma janela de confirmação com o formulário.
        // O resultado indica se o usuário confirmou ou cancelou.
        int resultado = JOptionPane.showConfirmDialog(
                this,
                painel,
                "Cadastrar despesa",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE);


        // Verifica se o usuário clicou em OK.
        if (resultado == JOptionPane.OK_OPTION) {

            try {

                // Obtém o texto digitado no campo de descrição.
                String descricao = campoDescricao.getText();

                // Obtém o valor digitado.
                // replace(",", ".") permite que o usuário utilize vírgula
                // ou ponto como separador decimal.
                // Double.parseDouble converte o texto em número decimal.
                double valor = Double.parseDouble(
                        campoValor.getText().replace(",", "."));

                // Obtém a categoria selecionada.
                String categoria = (String) campoCategoria.getSelectedItem();

                // Obtém a data digitada.
                String data = campoData.getText();


                // Verifica se a descrição ou a data estão vazias
                // ou se o valor é menor ou igual a zero.
                if (descricao.isBlank() || data.isBlank() || valor <= 0) {

                    // Exibe uma mensagem de erro.
                    JOptionPane.showMessageDialog(this, "Preencha os campos corretamente.");

                    // Interrompe a execução do método.
                    return;
                }


                // Solicita ao gerenciador o próximo ID disponível.
                int id = gerenciador.gerarProximoId();


                // Cria um novo objeto da classe Despesa
                // utilizando os dados informados pelo usuário.
                Despesa despesa = new Despesa(
                        id, descricao, valor, categoria, data);


                // Adiciona a nova despesa à lista do gerenciador.
                gerenciador.cadastrarDespesa(despesa);

                // Salva as despesas no arquivo CSV.
                gerenciador.salvarDespesas();

                // Atualiza a tabela para mostrar a nova despesa.
                atualizarTabela();


                // Exibe uma mensagem de sucesso.
                JOptionPane.showMessageDialog(
                        this,
                        "Despesa cadastrada com sucesso!");

            // Captura erros que acontecem quando o valor informado
            // não pode ser convertido para double.
            } catch (NumberFormatException e) {

                JOptionPane.showMessageDialog(
                        this,
                        "Informe um valor numérico válido.");
            }
        }
    }

    // Método responsável por atualizar os dados exibidos na tabela.
    private void atualizarTabela() {

        // Remove todas as linhas atuais da tabela.
        modeloTabela.setRowCount(0);


        // Percorre todas as despesas existentes no gerenciador.
        // Para cada despesa, executa o bloco de código.
        for (Despesa despesa : gerenciador.listarDespesas()) {

            // Adiciona uma nova linha à tabela.
            // Cada coluna recebe uma informação do objeto Despesa.
            modeloTabela.addRow(new Object[] {
                    despesa.getId(),
                    despesa.getDescricao(),
                    despesa.getValor(),
                    despesa.getCategoria(),
                    despesa.getData()
            });
        }

        // Atualiza também o valor total apresentado na interface.
        atualizarTotal();
    }

    // Método responsável por editar uma despesa selecionada na tabela.
    private void editarDespesa() {

        // Obtém o número da linha selecionada pelo usuário.
        int linhaSelecionada = tabelaDespesas.getSelectedRow();


        // Verifica se nenhuma linha foi selecionada.
        if (linhaSelecionada == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Selecione uma despesa para editar.");

            // Interrompe o método caso não exista seleção.
            return;
        }


        // Obtém o ID da despesa selecionada.
        // A coluna 0 corresponde ao ID.
        int id = (int) modeloTabela.getValueAt(linhaSelecionada, 0);


        // Recupera os dados atuais da despesa na tabela.
        String descricao = (String) modeloTabela.getValueAt(linhaSelecionada, 1);
        double valor = (double) modeloTabela.getValueAt(linhaSelecionada, 2);
        String categoria = (String) modeloTabela.getValueAt(linhaSelecionada, 3);
        String data = (String) modeloTabela.getValueAt(linhaSelecionada, 4);


        // Cria os campos de edição já preenchidos com os dados atuais.
        JTextField campoDescricao = new JTextField(descricao);
        JTextField campoValor = new JTextField(String.valueOf(valor));
        JTextField campoData = new JTextField(data);


        // Cria o vetor de categorias disponíveis.
        String[] categorias = {
                "Alimentação", "Transporte", "Moradia",
                "Saúde", "Educação", "Lazer", "Outros"
        };


        // Cria a caixa de seleção de categorias.
        JComboBox<String> campoCategoria = new JComboBox<>(categorias);

        // Seleciona inicialmente a categoria que a despesa já possui.
        campoCategoria.setSelectedItem(categoria);


        // Cria o painel do formulário de edição.
        JPanel painel = new JPanel(new GridLayout(0, 2, 5, 10));


        // Adiciona os rótulos e campos ao painel.
        painel.add(new JLabel("Descrição:"));
        painel.add(campoDescricao);

        painel.add(new JLabel("Valor:"));
        painel.add(campoValor);

        painel.add(new JLabel("Categoria:"));
        painel.add(campoCategoria);

        painel.add(new JLabel("Data (DD/MM/AAAA):"));
        painel.add(campoData);


        // Exibe o formulário de edição.
        int resultado = JOptionPane.showConfirmDialog(
                this,
                painel,
                "Editar despesa",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE);


        // Verifica se o usuário confirmou a edição.
        if (resultado == JOptionPane.OK_OPTION) {

            try {

                // Obtém a nova descrição.
                String novaDescricao = campoDescricao.getText();


                // Converte o novo valor de texto para double.
                double novoValor = Double.parseDouble(
                        campoValor.getText().replace(",", "."));


                // Obtém a nova categoria e a nova data.
                String novaCategoria = (String) campoCategoria.getSelectedItem();
                String novaData = campoData.getText();


                // Verifica se os dados obrigatórios estão preenchidos
                // e se o valor é maior que zero.
                if (novaDescricao.isBlank() || novaData.isBlank() || novoValor <= 0) {

                    JOptionPane.showMessageDialog(
                            this,
                            "Preencha os campos corretamente.");

                    return;
                }


                // Solicita ao gerenciador a alteração da despesa
                // que possui o ID selecionado.
                gerenciador.editarDespesa(
                        id,
                        novaDescricao,
                        novoValor,
                        novaCategoria,
                        novaData);


                // Salva as alterações no arquivo CSV.
                gerenciador.salvarDespesas();

                // Atualiza a tabela e o total.
                atualizarTabela();


                // Exibe uma mensagem de sucesso.
                JOptionPane.showMessageDialog(
                        this,
                        "Despesa atualizada com sucesso!");


            // Captura erros de conversão do valor informado.
            } catch (NumberFormatException e) {

                JOptionPane.showMessageDialog(
                        this,
                        "Informe um valor numérico válido.");
            }
        }
    }


    // Método responsável por excluir uma despesa selecionada.
    private void excluirDespesa() {

        // Obtém a linha selecionada na tabela.
        int linhaSelecionada = tabelaDespesas.getSelectedRow();


        // Verifica se nenhuma linha foi selecionada.
        if (linhaSelecionada == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Selecione uma despesa para excluir.");

            return;
        }


        // Obtém o ID da despesa selecionada.
        int id = (int) modeloTabela.getValueAt(linhaSelecionada, 0);


        // Solicita confirmação antes de excluir a despesa.
        int confirmacao = JOptionPane.showConfirmDialog(
                this,
                "Deseja realmente excluir esta despesa?",
                "Confirmar exclusão",
                JOptionPane.YES_NO_OPTION);


        // Verifica se o usuário confirmou a exclusão.
        if (confirmacao == JOptionPane.YES_OPTION) {

            // Solicita ao gerenciador a exclusão da despesa pelo ID.
            gerenciador.excluirDespesa(id);

            // Salva a lista atualizada no arquivo CSV.
            gerenciador.salvarDespesas();

            // Atualiza a tabela e o total.
            atualizarTabela();


            // Exibe uma mensagem de sucesso.
            JOptionPane.showMessageDialog(
                    this,
                    "Despesa excluída com sucesso!");
        }
    }

    // Método responsável por atualizar o total exibido na interface.
    private void atualizarTotal() {

        // Solicita ao gerenciador o cálculo da soma de todas as despesas.
        double total = gerenciador.calcularTotal();


        // Atualiza o texto do JLabel com o total calculado.
        // String.format formata o número com duas casas decimais.
        labelTotal.setText(
                String.format("Total de despesas: R$ %.2f", total));
    }
}
