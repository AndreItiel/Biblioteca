import javax.swing.*;
import java.awt.*;

public class Selecionar {
    private JFrame frame;

    // ALTERAÇÃO: Construtor sem parâmetros (Pós-Singleton)
    public Selecionar() {
        // Criando o frame principal
        frame = new JFrame("Sistema de Biblioteca");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 400);
        frame.setLayout(null);
        frame.setLocationRelativeTo(null);

        // Ícone da biblioteca
        JLabel iconLabel = new JLabel(new ImageIcon(Selecionar.class.getResource("imu.png")));
        iconLabel.setBounds(150, 10, 100, 100);
        frame.add(iconLabel);

        // Botão "Cadastrar Livro"
        JButton btnCadastrarLivro = new JButton("Cadastrar Livro");
        btnCadastrarLivro.setBounds(50, 120, 300, 30);
        frame.add(btnCadastrarLivro);

        // Botão "Livros Emprestados/Disponíveis"
        JButton btnLivrosStatus = new JButton("Livros Emprestados/Disponíveis");
        btnLivrosStatus.setBounds(50, 160, 300, 30);
        frame.add(btnLivrosStatus);

        // Botão "Emprestar Livros"
        JButton btnEmprestar = new JButton("Emprestar Livros");
        btnEmprestar.setBounds(50, 200, 300, 30);
        frame.add(btnEmprestar);

        // Botão "Devolver Livros"
        JButton btnDevolver = new JButton("Devolver Livros");
        btnDevolver.setBounds(50, 240, 300, 30);
        frame.add(btnDevolver);

        // Configurando fundo
        frame.getContentPane().setBackground(Color.decode("#87CEEB"));

        // ALTERAÇÃO: Uso da Fachada para abrir as respectivas telas
        btnCadastrarLivro.addActionListener(e -> {
            SistemaFachada.getInstancia().alternarTela(frame, "CADASTRO");
        });

        btnLivrosStatus.addActionListener(e -> {
            SistemaFachada.getInstancia().alternarTela(frame, "BUSCA");
        });

        btnEmprestar.addActionListener(e -> {
            SistemaFachada.getInstancia().alternarTela(frame, "EMPRESTIMO");
        });

        btnDevolver.addActionListener(e -> {
            SistemaFachada.getInstancia().alternarTela(frame, "DEVOLUCAO");
        });

        frame.setVisible(true);
    }
}