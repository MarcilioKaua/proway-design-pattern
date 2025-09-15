package model;

public class CartaoCredito implements Pagamento {

    @Override
    public void realizarPagamento(double valor) {
        System.out.printf("Realizando Pagamento de R$%.2f no Crédito!%n", valor);
    }
}
