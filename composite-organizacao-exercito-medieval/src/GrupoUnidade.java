import java.util.ArrayList;
import java.util.List;

public class GrupoUnidade implements Unidade {
    private String nome;
    private List<Unidade> unidades = new ArrayList<>();

    public GrupoUnidade(String nome) {
        this.nome = nome;
    }

    public void adicionar(Unidade unidade) {
        this.unidades.add(unidade);
    }

    public void remover(Unidade unidade) {
        this.unidades.remove(unidade);
    }

    @Override
    public int getPoderAtaque() {
        return unidades.stream().mapToInt(Unidade::getPoderAtaque).sum();
    }

    @Override
    public void exibir() {
        System.out.println(nome + " (Poder Total: " + getPoderAtaque() + ")");
        for (Unidade unidade: unidades) {
            unidade.exibir();
        }
    }
}
