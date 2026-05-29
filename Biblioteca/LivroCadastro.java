import javax.swing.*;
import java.awt.*;

public class LivroCadastro {
    private JFrame frame;

    public LivroCadastro() {
        frame = new JFrame("Biblioteca - Cadastro de Livros");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 300);
        frame.setLocationRelativeTo(null);

        JPanel panel = new JPanel(new BorderLayout());
        JPanel pesquisaPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton backButton = new JButton("Voltar");
        backButton.addActionListener(e -> {
            SistemaFachada.getInstancia().alternarTela(frame, "MENU");
        });
        pesquisaPanel.add(backButton);

        JTabbedPane tabbedPane = new JTabbedPane();
        JPanel livrosPanel = new JPanel(new GridLayout(5, 2, 5, 5));
        tabbedPane.addTab("Livros", livrosPanel);

        JTextField tituloField = new JTextField();
        JTextField autorField = new JTextField();
        JTextField isbnField = new JTextField();
        JTextField codField = new JTextField();

        livrosPanel.add(new JLabel("Título:"));   livrosPanel.add(tituloField);
        livrosPanel.add(new JLabel("Autor:"));    livrosPanel.add(autorField);
        livrosPanel.add(new JLabel("ISBN:"));     livrosPanel.add(isbnField);
        livrosPanel.add(new JLabel("Cod.:"));     livrosPanel.add(codField);

        JButton cadastrarButton = new JButton("Cadastrar");
        cadastrarButton.addActionListener(e -> {
            String titulo = tituloField.getText();
            String autor = autorField.getText();
            String isbn = isbnField.getText();
            String codigo = codField.getText();

            if (!titulo.isEmpty() && !autor.isEmpty() && !isbn.isEmpty() && !codigo.isEmpty()) {
                Livro novoLivro = new Livro(titulo, autor, isbn, codigo);

                // CENTRALIZADO: A tela não mexe com o BancoDados, ela chama a Fachada
                SistemaFachada.getInstancia().cadastrarNovoLivro(novoLivro);

                JOptionPane.showMessageDialog(frame, "Livro cadastrado com sucesso!");
                tituloField.setText(""); autorField.setText(""); isbnField.setText(""); codField.setText("");
            } else {
                JOptionPane.showMessageDialog(frame, "Preencha todos os campos!");
            }
        });

        livrosPanel.add(new JLabel());
        livrosPanel.add(cadastrarButton);
        panel.add(pesquisaPanel, BorderLayout.NORTH);
        panel.add(tabbedPane, BorderLayout.CENTER);
        frame.add(panel);
        frame.setVisible(true);
    }
}