import javax.swing.*;
import java.util.List;

public class SistemaFachada {
    private static SistemaFachada instancia;

    private SistemaFachada() {}

    public static synchronized SistemaFachada getInstancia() {
        if (instancia == null) {
            instancia = new SistemaFachada();
        }
        return instancia;
    }

    // ==========================================
    // OPERAÇÕES CENTRALIZADAS DE NEGÓCIO (NOVO)
    // ==========================================

    public List<Livro> obterTodosLivros() {
        return BancoDados.getInstancia().getLivros();
    }

    public void cadastrarNovoLivro(Livro livro) {
        BancoDados.getInstancia().getLivros().add(livro);
    }

    public boolean realizarEmprestimo(String tituloLivro, String solicitante) {
        Livro livro = obterTodosLivros().stream()
                .filter(l -> l.getTitulo().equals(tituloLivro) && l.getStatus().equals("Disponível"))
                .findFirst()
                .orElse(null);

        if (livro != null) {
            livro.setStatus("Emprestado");
            livro.setEmprestador(solicitante);
            return true; // Empréstimo com sucesso
        }
        return false; // Livro não disponível ou não encontrado
    }

    // ==========================================
    // FACHADA PARA NAVEGAÇÃO CENTRALIZADA
    // ==========================================
    public void alternarTela(JFrame telaAtual, String novaTela) {
        if (telaAtual != null) {
            telaAtual.dispose();
        }

        switch (novaTela.toUpperCase()) {
            case "LOGIN": new TelaLogin(); break;
            case "MENU": new Selecionar(); break;
            case "CADASTRO": new LivroCadastro(); break;
            case "BUSCA": new BibliotecaBuscar(); break;
            case "EMPRESTIMO": new TelaEmprestar(); break;
            case "DEVOLUCAO": new TelaDevolucao(); break;
        }
    }
}