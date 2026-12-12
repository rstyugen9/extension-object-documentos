package documentos.modelo;

import documentos.base.DocumentoBase;
import documentos.extensiones.ImpresoraDocumento;
import documentos.extensiones.Imprimible;

/** Documento que solo se puede imprimir (no se exporta). */
public class Contrato extends DocumentoBase {
    public Contrato(String titulo, String contenido) {
        super(titulo, contenido);
        registrarExtension(Imprimible.class, new ImpresoraDocumento(this));
    }
}
