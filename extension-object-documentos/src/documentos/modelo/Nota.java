package documentos.modelo;

import documentos.base.DocumentoBase;
import documentos.extensiones.ExportadorDocumento;
import documentos.extensiones.Exportable;

/** Documento que solo se puede exportar (al inicio no es imprimible). */
public class Nota extends DocumentoBase {
    public Nota(String titulo, String contenido) {
        super(titulo, contenido);
        registrarExtension(Exportable.class, new ExportadorDocumento(this));
    }
}
