import java.util.ArrayList;
import java.util.List;

public class Carrinho {
    private List<Double> itens = new ArrayList<>();
    private DescontoStrategy estrategiaDesconto;

    public void adicionarItem(double preco) {
        itens.add(preco);
    }

    public void setEstrategiaDesconto(DescontoStrategy estrategiaDesconto) {
        this.estrategiaDesconto = estrategiaDesconto;
    }

    public double calcularTotal() {
        double valorTotal = itens.stream().mapToDouble(Double::doubleValue).sum();
        int qtdItens = itens.size();

        if (estrategiaDesconto == null) {
            return valorTotal;
        }
        return estrategiaDesconto.aplicarDesconto(valorTotal, qtdItens);
    }
}
