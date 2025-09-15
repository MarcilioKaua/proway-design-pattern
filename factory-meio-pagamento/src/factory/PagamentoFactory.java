package factory;

import model.Boleto;
import model.CartaoCredito;
import model.CartaoDebito;
import model.Pagamento;
import model.enums.TipoPagamento;

public class PagamentoFactory {

    public static Pagamento criarPagamento(TipoPagamento tipoPagamento) {
        switch (tipoPagamento) {
            case CARTAO_CREDITO:
                return new CartaoCredito();
            case CARTAO_DEBITO:
                return new CartaoDebito();
            case BOLETO:
                return new Boleto();
            default:
                throw new IllegalArgumentException("Tipo de Pagamento Desconhecido: " + tipoPagamento);
        }
    }
}
