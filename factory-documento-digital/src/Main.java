import factory.DocumentoFactory;
import model.Documento;
import model.TipoDocumento;

public class Main {
    public static void main(String[] args) {
        Documento contrato = DocumentoFactory.criarDocumento(TipoDocumento.CONTRATO);
        Documento notaFiscal = DocumentoFactory.criarDocumento(TipoDocumento.NOTA_FISCAL);
        Documento recibo = DocumentoFactory.criarDocumento(TipoDocumento.RECIBO);

        contrato.assinar();
        notaFiscal.assinar();
        recibo.assinar();
    }
}