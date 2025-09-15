package model;

public class Recibo implements Documento {

    @Override
    public void assinar() {
        System.out.println("Assinando Recibo!");
    }
}
