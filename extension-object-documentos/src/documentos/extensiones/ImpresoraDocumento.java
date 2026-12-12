package documentos.extensiones;

import documentos.base.Documento;

/** Extensión concreta de Imprimible. */
public class ImpresoraDocumento implements Imprimible {

    private final Documento documento;

    public ImpresoraDocumento(Documento documento) {
        this.documento = documento;
    }

    @Override
    public String nombreCapacidad() {
        return "Imprimible";
    }

    @Override
    public String imprimir() {
        return "Imprimiendo \"" + documento.obtenerTitulo() + "\" (" + documento.obtenerContenido().length()
                + " caracteres)";
    }
}
