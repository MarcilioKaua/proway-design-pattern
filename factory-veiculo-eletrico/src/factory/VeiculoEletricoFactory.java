package factory;

import model.CarroEletrico;
import model.MotoEletica;
import model.PatineteEletrico;
import model.VeiculoEletrico;

public class VeiculoEletricoFactory {

    public static VeiculoEletrico criarVeiculoEletrico(String tipo) {
        switch (tipo.toLowerCase()) {
            case "carro":
                return  new CarroEletrico();
            case "moto":
                return new MotoEletica();
            case "patinete":
                return new PatineteEletrico();
            default:
                throw new IllegalArgumentException("Tipo de veículo elétrico desconhecido: " + tipo);
        }
    }
}
