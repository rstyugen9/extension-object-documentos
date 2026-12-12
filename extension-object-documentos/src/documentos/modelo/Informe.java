package documentos.modelo;

import documentos.base.DocumentoBase;
import documentos.extensiones.ExportadorDocumento;
import documentos.extensiones.Exportable;
import documentos.extensiones.ImpresoraDocumento;
import documentos.extensiones.Imprimible;

/** Documento que se puede exportar e imprimir. */
public class Informe extends DocumentoBase {
    public Informe(String titulo, String contenido) {
        super(titulo, contenido);
        registrarExtension(Exportable.class, new ExportadorDocumento(this));
        registrarExtension(Imprimible.class, new ImpresoraDocumento(this));
    }
}
