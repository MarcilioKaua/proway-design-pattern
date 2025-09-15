package model;

public class NotaFiscal implements Documento{
    @Override
    public void assinar() {
        System.out.println("Assinando Nota Fiscal!");
    }
}
