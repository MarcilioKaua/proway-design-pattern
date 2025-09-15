import java.util.List;
import java.util.ArrayList;

public class Pasta implements ItemSistema {
    private String nome;
    private List<ItemSistema> itens = new ArrayList<>();

    public Pasta(String nome) {
        this.nome = nome;
    }

    public void adicionar(ItemSistema item) {
        itens.add(item);
    }

    public void remover(ItemSistema item) {
        itens.remove(item);
    }

    public void exibir() {
        System.out.println("Pasta: " + nome);
        for (ItemSistema item : itens) {
            item.exibir();
        }
    }
}
