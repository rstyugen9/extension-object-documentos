package documentos.base;

import java.util.Optional;

/** Contrato principal del objeto base más la consulta y el registro de extensiones. */
public interface Documento {

    String obtenerTitulo();

    String obtenerContenido();

    /** Devuelve la extensión si el documento la ofrece; vacío si no. */
    <T extends ExtensionDocumento> Optional<T> obtenerExtension(Class<T> tipo);

    /** Agrega (o reemplaza) una capacidad opcional, incluso en tiempo de ejecución. */
    <T extends ExtensionDocumento> void registrarExtension(Class<T> tipo, T extension);
}
