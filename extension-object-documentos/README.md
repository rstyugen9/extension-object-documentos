# Extension Object: documentos con capacidades opcionales

## Problema y caso de uso
Un sistema maneja distintos tipos de documento: un **Informe** se puede exportar e imprimir, una **Nota** solo exportar, un **Contrato** solo imprimir y un **Borrador** ninguna de las dos. Si la clase base `Documento` implementara `exportar()` e `imprimir()`, todos los documentos las heredarían aunque no las necesiten, y cada capacidad nueva (firmar, auditar, traducir...) inflaría más la clase.

Con Extension Object, el documento mantiene su contrato principal y las capacidades opcionales viven en **objetos de extensión separados** que el cliente consulta cuando las necesita.

## Patrón aplicado: Extension Object
| Rol del patrón | Clase |
|---|---|
| Extensible Object (contrato) | `Documento` |
| Implementación base (registro de extensiones) | `DocumentoBase` y sus subclases `Informe`, `Nota`, `Contrato`, `Borrador` |
| Extension (tipo común) | `ExtensionDocumento` |
| Extensiones específicas | `Exportable`, `Imprimible` |
| Extensiones concretas | `ExportadorDocumento`, `ImpresoraDocumento` |
| Client | `ClienteDocumentos` |

## Estructura de carpetas
```
.
├── README.md
├── ejecutar.sh                       # compila y ejecuta
├── src/documentos/
│   ├── Principal.java
│   ├── base/        Documento, DocumentoBase, ExtensionDocumento
│   ├── extensiones/ Exportable, Imprimible, ExportadorDocumento, ImpresoraDocumento
│   ├── modelo/      Informe, Nota, Contrato, Borrador
│   └── cliente/     ClienteDocumentos
└── docs/
    ├── flujo_agentico.md
    ├── infografia_patron.png
    ├── ejecucion_ejemplo.txt         # salida de una ejecución real
    └── uml/
        ├── diagrama_clases.svg
        └── diagrama_secuencia.svg
```

## Requisitos
- JDK 17 o superior (probado con Java 21).
- No requiere internet ni librerías externas.

## Cómo ejecutar
```bash
./ejecutar.sh
```
O manualmente:
```bash
mkdir -p out
javac -encoding UTF-8 -d out $(find src -name "*.java")
java -Dfile.encoding=UTF-8 -cp out documentos.Principal
```
En Windows (PowerShell): `javac -encoding UTF-8 -d out (Get-ChildItem -Recurse src -Filter *.java).FullName` y luego `java -cp out documentos.Principal`.

## Qué demuestra la ejecución
- El cliente obtiene y usa `Exportable` o `Imprimible` cuando el documento las ofrece.
- Cuando una extensión no está presente, `obtenerExtension` devuelve un `Optional` vacío y el cliente lo maneja de forma explícita con un mensaje («No disponible...»).
- Al final se **agrega una extensión en tiempo de ejecución** a una `Nota` y esta pasa a ser imprimible.

La salida completa está en `docs/ejecucion_ejemplo.txt`.

## Cómo se agregan extensiones
1. Definir la capacidad como interfaz que extienda `ExtensionDocumento` (por ejemplo `Firmable` con `firmar()`).
2. Crear la clase concreta que la implementa (por ejemplo `FirmadorDocumento`), que recibe el `Documento` para usar su contrato principal.
3. Registrarla en el documento que la ofrezca:
   ```java
   documento.registrarExtension(Firmable.class, new FirmadorDocumento(documento));
   ```
   Puede hacerse en el constructor del documento concreto o después, en tiempo de ejecución.
4. El cliente la consulta con `documento.obtenerExtension(Firmable.class)` y decide qué hacer si no está.

`Documento` y `DocumentoBase` no cambian al agregar capacidades nuevas.

## Diferencia frente a Decorator
- **Decorator** envuelve un objeto con otro que tiene **la misma interfaz** y amplía su comportamiento de forma transparente: el cliente sigue llamando los mismos métodos, sin saber que hay capas.
- **Extension Object** no envuelve ni cambia el comportamiento existente: ofrece **capacidades adicionales con interfaces distintas** como objetos aparte. El cliente debe pedir explícitamente la extensión y manejar que no exista.

En resumen, Decorator modifica o enriquece lo que el objeto ya hace; Extension Object le agrega *nuevas* capacidades opcionales sin tocar su interfaz principal.

## Limitaciones
- El cliente debe consultar y manejar la ausencia de cada extensión; no es transparente.
- La búsqueda por tipo en un mapa se resuelve en ejecución, así que pierde parte de la verificación del compilador.
- Con pocas capacidades fijas puede ser más complejo de lo necesario.

## Documentación adicional
- Flujo de trabajo asistido: [`docs/flujo_agentico.md`](docs/flujo_agentico.md)
- UML: [`docs/uml/diagrama_clases.svg`](docs/uml/diagrama_clases.svg) y [`docs/uml/diagrama_secuencia.svg`](docs/uml/diagrama_secuencia.svg)
- Infografía: [`docs/infografia_patron.png`](docs/infografia_patron.png)
