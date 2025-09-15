import factory.VeiculoEletricoFactory;
import model.VeiculoEletrico;
import model.enums.TipoVeiculo;

public class Main {
    public static void main(String[] args) {
        VeiculoEletrico carroEletico = VeiculoEletricoFactory.criarVeiculoEletrico(TipoVeiculo.CARRO.getNome());
        VeiculoEletrico motoEletrica = VeiculoEletricoFactory.criarVeiculoEletrico(TipoVeiculo.MOTO.getNome());
        VeiculoEletrico patineteEletrico = VeiculoEletricoFactory.criarVeiculoEletrico(TipoVeiculo.PATINETE.getNome());

        carroEletico.carregar();
        motoEletrica.carregar();
        patineteEletrico.carregar();
    }
}