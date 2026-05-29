import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TelaEmprestar {

    public TelaEmprestar() {
        JFrame frame = new JFrame("Empréstimo");
        frame.setSize(400, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);
        frame.setLocationRelativeTo(null);

        JLabel labelSolicitante = new JLabel("Solicitante:");
        labelSolicitante.setBounds(20, 20, 100, 25);
        frame.add(labelSolicitante);

        JTextField nomeSolicitante = new JTextField();
        nomeSolicitante.setBounds(120, 20, 200, 25);
        frame.add(nomeSolicitante);

        JLabel labelLivro = new JLabel("Livro:");
        labelLivro.setBounds(20, 60, 100, 25);
        frame.add(labelLivro);

        // CENTRALIZADO: Busca os livros usando apenas a Fachada
        String[] livrosDisponiveis = SistemaFachada.getInstancia().obterTodosLivros().stream()
                .filter(livro -> livro.getStatus().equals("Disponível"))
                .map(Livro::getTitulo)
                .toArray(String[]::new);

        JComboBox<String> Livros = new JComboBox<>(livrosDisponiveis);
        Livros.setBounds(120, 60, 200, 25);
        frame.add(Livros);

        JLabel lblDias = new JLabel("Dias:");
        lblDias.setBounds(20, 100, 100, 25);
        frame.add(lblDias);

        JTextField Dias = new JTextField();
        Dias.setBounds(120, 100, 200, 25);
        frame.add(Dias);

        JLabel labelCod = new JLabel("Cód.:");
        labelCod.setBounds(20, 140, 100, 25);
        frame.add(labelCod);

        JTextField txtCodigo = new JTextField();
        txtCodigo.setBounds(120, 140, 200, 25);
        txtCodigo.setEditable(false);
        frame.add(txtCodigo);

        JButton botaoCadastrar = new JButton("Cadastrar");
        botaoCadastrar.setBounds(120, 190, 100, 30);
        frame.add(botaoCadastrar);

        JButton botaoVoltar = new JButton("Voltar");
        botaoVoltar.setBounds(10, 190, 100, 30);
        frame.add(botaoVoltar);

        Livros.addActionListener(e -> {
            String livroSelecionado = (String) Livros.getSelectedItem();
            // CENTRALIZADO: Busca informações do livro via Fachada
            Livro livro = SistemaFachada.getInstancia().obterTodosLivros().stream()
                    .filter(l -> l.getTitulo().equals(livroSelecionado))
                    .findFirst().orElse(null);
            if (livro != null) {
                txtCodigo.setText(livro.getCodigo());
            }
        });

        botaoVoltar.addActionListener(e -> {
            SistemaFachada.getInstancia().alternarTela(frame, "MENU");
        });

        botaoCadastrar.addActionListener(e -> {
            String solicitante = nomeSolicitante.getText();
            String livroSelecionado = (String) Livros.getSelectedItem();

            if (solicitante.isEmpty() || livroSelecionado == null) {
                JOptionPane.showMessageDialog(frame, "Preencha todos os campos!");
                return;
            }

            // CENTRALIZADO: Delega a regra de negócio do empréstimo totalmente para a Fachada
            boolean sucesso = SistemaFachada.getInstancia().realizarEmprestimo(livroSelecionado, solicitante);

            if (sucesso) {
                JOptionPane.showMessageDialog(frame, "Empréstimo realizado com sucesso!");
                SistemaFachada.getInstancia().alternarTela(frame, "MENU");
            } else {
                JOptionPane.showMessageDialog(frame, "Erro: Este livro não está disponível.");
            }
        });

        frame.setVisible(true);
    }
}