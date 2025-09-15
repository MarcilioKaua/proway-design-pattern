package model;

public class CartaoDebito implements Pagamento{

    @Override
    public void realizarPagamento(double valor) {
        System.out.printf("Realizando Pagamento de R$%.2f no Débito!%n", valor);
    }
}
