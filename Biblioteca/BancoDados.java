import java.util.ArrayList;
import java.util.List;
import java.util.Collections;

public class BancoDados {
    // 1. Instância estática privada única
    private static BancoDados instancia;
    private List<Livro> livros;

    // 2. Construtor privado impede novos "new" externos
    private BancoDados() {
        this.livros = new ArrayList<>();
    }

    // 3. Ponto de acesso global
    public static synchronized BancoDados getInstancia() {
        if (instancia == null) {
            instancia = new BancoDados();
        }
        return instancia;
    }

    // Métodos de acesso encapsulados
    public List<Livro> getLivros() {
        return this.livros;
    }

    public void adicionarLivro(Livro livro) {
        this.livros.add(livro);
    }

    public void removerLivro(Livro livro) {
        this.livros.remove(livro);
    }
}