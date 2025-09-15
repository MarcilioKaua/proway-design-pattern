public class DescontoPercentual implements DescontoStrategy {
    private double percentual = 0.10;

    @Override
    public double aplicarDesconto(double valorTotal, int qtdItens) {
        return valorTotal * (1 - percentual);
    }
}
