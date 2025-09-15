public class DescontoFixo implements DescontoStrategy {
    private double valorDesconto = 50.0;

    @Override
    public double aplicarDesconto(double valorTotal, int qtdItens) {
        return Math.max(0, valorTotal - valorDesconto);
    }
}
