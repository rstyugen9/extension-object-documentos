package documentos.extensiones;

import documentos.base.ExtensionDocumento;

/** Capacidad opcional: exportar el documento a un formato. */
public interface Exportable extends ExtensionDocumento {
    String exportar(String formato);
}
