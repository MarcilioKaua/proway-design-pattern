package model;

public class Contrato implements Documento{
    @Override
    public void assinar() {
        System.out.println("Assinando Contrato!");
    }
}
