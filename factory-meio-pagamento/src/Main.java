import factory.PagamentoFactory;
import model.Pagamento;
import model.enums.TipoPagamento;

public class Main {
    public static void main(String[] args) {
        Pagamento cartaoCredito = PagamentoFactory.criarPagamento(TipoPagamento.CARTAO_CREDITO);
        Pagamento cartaoDebito = PagamentoFactory.criarPagamento(TipoPagamento.CARTAO_DEBITO);
        Pagamento boleto = PagamentoFactory.criarPagamento(TipoPagamento.BOLETO);

        cartaoCredito.realizarPagamento(28.99);
        cartaoDebito.realizarPagamento(33.50);
        boleto.realizarPagamento(101.00);
    }
}