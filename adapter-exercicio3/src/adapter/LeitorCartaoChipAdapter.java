package adapter;

import model.LeitorCartao;
import model.LeitorCartaoChip;

public class LeitorCartaoChipAdapter implements LeitorCartao {
    LeitorCartaoChip leitorCartaoChip;

    public LeitorCartaoChipAdapter(LeitorCartaoChip leitorCartaoChip) {
        this.leitorCartaoChip = leitorCartaoChip;
    }

    @Override
    public void lerDados(String dados) {
        System.out.println("Usando adapter para ler cartão com chip...");
        leitorCartaoChip.lerChip(dados);
    }
}
