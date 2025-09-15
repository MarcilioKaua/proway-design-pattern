import adapter.LeitorCartaoAntigoAdapter;
import adapter.LeitorCartaoChipAdapter;
import model.LeitorCartao;
import model.LeitorCartaoAntigo;
import model.LeitorCartaoChip;

public class Main {
    public static void main(String[] args) {
        LeitorCartaoAntigo leitorCartaoAntigo = new LeitorCartaoAntigo();
        LeitorCartaoChip leitorCartaoChip = new LeitorCartaoChip();

        LeitorCartao leitorCartaoAntigoAdapter = new LeitorCartaoAntigoAdapter(leitorCartaoAntigo);
        LeitorCartao leitorCartaoChipAdapter = new LeitorCartaoChipAdapter(leitorCartaoChip);

        leitorCartaoAntigoAdapter.lerDados("1111 1111 1111 1111");
        leitorCartaoChipAdapter.lerDados("2222 2222 2222 2222");
    }
}