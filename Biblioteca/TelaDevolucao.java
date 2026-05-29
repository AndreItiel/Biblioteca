import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class TelaDevolucao extends JFrame {

    private JComboBox<String> listaDeLivros;
    private JTextField nomeDevedor;
    private JTextField codLivro;
    private JTextField dias;
    private JButton botaoDevolver;
    private JButton botaoVoltar;
    private JLabel messageLabel;
    private List<Livro> livros;

    // ALTERAÇÃO: Construtor sem parâmetros (Pós-Singleton)
    public TelaDevolucao() {
        // Configurando o frame
        setTitle("Devolução");
        setSize(400, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);

        // ALTERAÇÃO: Obtendo dados de forma encapsulada do Singleton
        this.livros = BancoDados.getInstancia().getLivros();

        // Inicializando e posicionando os componentes de forma absoluta
        JLabel lblSelecionar = new JLabel("Selecionar Livro:");
        lblSelecionar.setBounds(20, 20, 120, 25);
        add(lblSelecionar);

        listaDeLivros = new JComboBox<>();
        listaDeLivros.setBounds(150, 20, 200, 25);
        // Popula o dropdown apenas com os livros que estão de fato emprestados
        for (Livro livro : livros) {
            if ("Emprestado".equals(livro.getStatus())) {
                listaDeLivros.addItem(livro.getTitulo());
            }
        }
        add(listaDeLivros);

        JLabel lblDevedor = new JLabel("Nome do Devedor:");
        lblDevedor.setBounds(20, 60, 120, 25);
        add(lblDevedor);

        nomeDevedor = new JTextField();
        nomeDevedor.setBounds(150, 60, 200, 25);
        nomeDevedor.setEditable(false);
        add(nomeDevedor);

        JLabel lblCod = new JLabel("Código do Livro:");
        lblCod.setBounds(20, 100, 120, 25);
        add(lblCod);

        codLivro = new JTextField();
        codLivro.setBounds(150, 100, 200, 25);
        codLivro.setEditable(false);
        add(codLivro);

        JLabel lblDias = new JLabel("Dias Emprestados:");
        lblDias.setBounds(20, 140, 120, 25);
        add(lblDias);

        dias = new JTextField();
        dias.setBounds(150, 140, 200, 25);
        add(dias);

        botaoDevolver = new JButton("Registrar Devolução");
        botaoDevolver.setBounds(150, 190, 160, 30);
        add(botaoDevolver);

        botaoVoltar = new JButton("Voltar");
        botaoVoltar.setBounds(20, 190, 100, 30);
        add(botaoVoltar);

        messageLabel = new JLabel("");
        messageLabel.setBounds(20, 240, 350, 25);
        add(messageLabel);

        // Listener para atualizar os campos ao selecionar um livro no dropdown
        listaDeLivros.addActionListener(e -> {
            String tituloSelecionado = (String) listaDeLivros.getSelectedItem();
            if (tituloSelecionado != null) {
                Livro livro = livros.stream()
                        .filter(l -> l.getTitulo().equals(tituloSelecionado))
                        .findFirst()
                        .orElse(null);
                if (livro != null) {
                    nomeDevedor.setText(livro.getEmprestador());
                    codLivro.setText(livro.getCodigo());
                }
            }
        });

        // Dispara o listener uma vez para preencher os campos se houver livros na lista
        if (listaDeLivros.getItemCount() > 0) {
            listaDeLivros.setSelectedIndex(0);
        }

        // Ação para o botão Devolver
        botaoDevolver.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String codigo = codLivro.getText();
                String diasTexto = dias.getText();

                if (codigo.isEmpty() || diasTexto.isEmpty()) {
                    messageLabel.setText("Por favor, preencha todos os campos.");
                    return;
                }

                try {
                    int diasEmprestados = Integer.parseInt(diasTexto);
                    Livro livro = buscarLivroPorCodigo(codigo);

                    if (livro != null) {
                        livro.setStatus("Disponível");
                        livro.setEmprestador(null);

                        // ALTERAÇÃO: Aplicação do Padrão STRATEGY para o cálculo de multas
                        CalculoMultaStrategy calculadora = new MultaPadraoStrategy();
                        double valorDevido = calculadora.calcular(diasEmprestados);

                        if (valorDevido > 0) {
                            messageLabel.setText("Livro devolvido! Valor da multa devido: R$ " + String.format("%.2f", valorDevido));
                        } else {
                            messageLabel.setText("Livro devolvido com sucesso sem multas!");
                        }

                        listaDeLivros.removeItem(livro.getTitulo());
                        nomeDevedor.setText("");
                        codLivro.setText("");
                        dias.setText("");
                    } else {
                        messageLabel.setText("Erro: Livro não encontrado.");
                    }
                } catch (NumberFormatException ex) {
                    messageLabel.setText("Digite um número válido para os dias.");
                }
            }
        });

        // ALTERAÇÃO: Ação do botão Voltar usando a Fachada centralizada
        botaoVoltar.addActionListener(e -> {
            SistemaFachada.getInstancia().alternarTela(this, "MENU");
        });

        setVisible(true);
    }

    private Livro buscarLivroPorCodigo(String codigo) {
        for (Livro livro : livros) {
            if (livro.getCodigo().equals(codigo)) {
                return livro;
            }
        }
        return null;
    }
}