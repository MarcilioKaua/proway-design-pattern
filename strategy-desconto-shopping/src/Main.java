public class Main {
    public static void main(String[] args) {
        Carrinho carrinho = new Carrinho();
        carrinho.adicionarItem(200.0);
        carrinho.adicionarItem(150.0);
        carrinho.adicionarItem(100.0);

        System.out.println("Valor sem desconto: " + carrinho.calcularTotal());

        carrinho.setEstrategiaDesconto(new DescontoFixo());
        System.out.println("Com Desconto Fixo: " + carrinho.calcularTotal());

        carrinho.setEstrategiaDesconto(new DescontoPercentual());
        System.out.println("Com Desconto Percentual: " + carrinho.calcularTotal());

        carrinho.setEstrategiaDesconto(new DescontoProgressivo());
        System.out.println("Com Desconto Progressivo: " + carrinho.calcularTotal());
    }
}