package adapter;

import model.LeitorCartao;
import model.LeitorCartaoAntigo;

public class LeitorCartaoAntigoAdapter implements LeitorCartao {
    LeitorCartaoAntigo leitorCartaoAntigo;

    public LeitorCartaoAntigoAdapter(LeitorCartaoAntigo leitorCartaoAntigo) {
        this.leitorCartaoAntigo = leitorCartaoAntigo;
    }

    @Override
    public void lerDados(String dados) {
        System.out.println("Usando adapter para ler cartão Antigo...");
        leitorCartaoAntigo.lerTarjaMagnetica(dados);
    }
}
