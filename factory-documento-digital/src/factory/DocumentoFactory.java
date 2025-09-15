package factory;

import model.*;

public class DocumentoFactory {

    public static Documento criarDocumento(TipoDocumento tipoDocumento) {
        switch (tipoDocumento) {
            case CONTRATO:
                return new Contrato();
            case NOTA_FISCAL:
                return new NotaFiscal();
            case RECIBO:
                return new Recibo();
            default:
                throw new IllegalArgumentException("Tipo do Documento Desconhecido!");
        }
    }
}
