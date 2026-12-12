package documentos.base;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

/** Implementación base: guarda título y contenido y administra el registro de extensiones. */
public abstract class DocumentoBase implements Documento {

    private final String titulo;
    private final String contenido;
    private final Map<Class<? extends ExtensionDocumento>, ExtensionDocumento> extensiones = new HashMap<>();

    protected DocumentoBase(String titulo, String contenido) {
        this.titulo = titulo;
        this.contenido = contenido;
    }

    @Override
    public String obtenerTitulo() {
        return titulo;
    }

    @Override
    public String obtenerContenido() {
        return contenido;
    }

    @Override
    public <T extends ExtensionDocumento> Optional<T> obtenerExtension(Class<T> tipo) {
        return Optional.ofNullable(tipo.cast(extensiones.get(tipo)));
    }

    @Override
    public <T extends ExtensionDocumento> void registrarExtension(Class<T> tipo, T extension) {
        extensiones.put(tipo, extension);
    }
}
