package documentos.cliente;

import documentos.base.Documento;
import documentos.extensiones.Exportable;
import documentos.extensiones.Imprimible;

import java.util.Optional;

/** Cliente: pide cada extensión al documento y maneja explícitamente su ausencia. */
public class ClienteDocumentos {

    public void procesar(Documento documento) {
        System.out.println("Documento: " + documento.obtenerTitulo()
                + " (" + documento.getClass().getSimpleName() + ")");

        Optional<Exportable> exportable = documento.obtenerExtension(Exportable.class);
        if (exportable.isPresent()) {
            System.out.println("   [Exportable] " + exportable.get().exportar("pdf"));
        } else {
            System.out.println("   [Exportable] No disponible: este documento no se puede exportar.");
        }

        Optional<Imprimible> imprimible = documento.obtenerExtension(Imprimible.class);
        if (imprimible.isPresent()) {
            System.out.println("   [Imprimible] " + imprimible.get().imprimir());
        } else {
            System.out.println("   [Imprimible] No disponible: este documento no se puede imprimir.");
        }
        System.out.println();
    }
}
