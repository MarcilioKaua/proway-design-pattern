public class DescontoProgressivo implements  DescontoStrategy{
    @Override
    public double aplicarDesconto(double valorTotal, int qtdItens) {
        double percentual = Math.min(0.05 * qtdItens, 0.30);
        return valorTotal * (1 - percentual);
    }
}
