package documentos.extensiones;

import documentos.base.ExtensionDocumento;

/** Capacidad opcional: enviar el documento a la impresora. */
public interface Imprimible extends ExtensionDocumento {
    String imprimir();
}
