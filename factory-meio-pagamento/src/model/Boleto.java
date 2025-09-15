package model;

public class Boleto implements Pagamento {

    @Override
    public void realizarPagamento(double valor) {
        System.out.printf("Realizando Pagamento de R$%.2f no Boleto!%n", valor);
    }
}
