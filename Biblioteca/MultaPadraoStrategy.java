public class MultaPadraoStrategy implements CalculoMultaStrategy {
    @Override
    public double calcular(int diasEmprestados) {
        int diasAtraso = diasEmprestados - 7;
        if (diasAtraso > 0) {
            return diasAtraso * 5.0;
        }
        return 0.0;
    }
}