package documentos;

import documentos.base.Documento;
import documentos.cliente.ClienteDocumentos;
import documentos.extensiones.ImpresoraDocumento;
import documentos.extensiones.Imprimible;
import documentos.modelo.Borrador;
import documentos.modelo.Contrato;
import documentos.modelo.Informe;
import documentos.modelo.Nota;

import java.util.List;

public class Principal {

    public static void main(String[] args) {
        ClienteDocumentos cliente = new ClienteDocumentos();
        Nota nota = new Nota("Ideas del proyecto", "Probar el patrón Extension Object");

        List<Documento> documentos = List.of(
                new Informe("Informe mensual", "Ventas en aumento"),
                nota,
                new Contrato("Contrato de servicio", "Cláusulas generales"),
                new Borrador("Borrador sin título", "Texto preliminar"));

        System.out.println("=== Capacidades de cada tipo de documento ===");
        documentos.forEach(cliente::procesar);

        System.out.println("=== Agregar una extensión en tiempo de ejecución a la nota ===");
        nota.registrarExtension(Imprimible.class, new ImpresoraDocumento(nota));
        cliente.procesar(nota);
    }
}
