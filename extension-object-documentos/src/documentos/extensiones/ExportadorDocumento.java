package documentos.extensiones;

import documentos.base.Documento;

/** Extensión concreta de Exportable: usa el contrato principal del documento. */
public class ExportadorDocumento implements Exportable {

    private final Documento documento;

    public ExportadorDocumento(Documento documento) {
        this.documento = documento;
    }

    @Override
    public String nombreCapacidad() {
        return "Exportable";
    }

    @Override
    public String exportar(String formato) {
        return "Exportado a " + formato.toUpperCase() + ": [" + documento.obtenerTitulo() + "] "
                + documento.obtenerContenido();
    }
}
