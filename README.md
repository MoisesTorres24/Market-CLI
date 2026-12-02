# MarketCLI — Sistema de inventario y ventas para una tienda

![Java 26](https://img.shields.io/badge/Java-26-ED8B00?logo=openjdk&logoColor=white)
![Maven](https://img.shields.io/badge/compilación-Maven-C71A36?logo=apachemaven&logoColor=white)
![JUnit 5](https://img.shields.io/badge/pruebas-JUnit%205-25A162?logo=junit5&logoColor=white)
![Licencia MIT](https://img.shields.io/badge/licencia-MIT-blue)

**MarketCLI** es una aplicación de consola para controlar las existencias y las ventas en efectivo de una tienda. Se desarrolló como proyecto académico de **Diseño y Programación Orientada a Objetos**. Los datos se mantienen en memoria durante la ejecución y se conservan al cerrar sesión y entrar con otra cuenta.

## Características

- **Administrador.** Gestiona los catálogos de productos y proveedores, registra entradas de mercancía y consulta los historiales de entradas y ventas.
- **Cajero.** Consulta precios y existencias, prepara ventas con productos disponibles y cobra en efectivo. También puede cancelar una captura.
- **Inventario.** Cada producto empieza con stock cero. Una entrada aumenta las existencias y una venta confirmada las descuenta. El historial conserva el proveedor de la entrada y el precio aplicado en cada venta.

## Video de explicación del proyecto

https://drive.google.com/file/d/1Hvvi5tSUDlWL3XrL4q7s0PIrWT3gRsvC/view?usp=sharing

## Documentación Javadoc

La documentación de clases, métodos y paquetes de MarketCLI esta disponible en:

https://moisestorres24.github.io/Market-CLI/javadoc/


### Diagrama de clases

El diagrama completo de MarketCLI:

![Diagrama de clases de MarketCLI](docs/diagrama-de-clases.png)

Archivo editable: [`docs/diagrama-de-clases.drawio`](docs/diagrama-de-clases.drawio) (se abre en [draw.io](https://app.diagrams.net)).

### Estructura de carpetas

```text
Market-CLI/
├── docs/
│   ├── requisitos-funcionales.md
│   ├── identificacion-de-clases.md
│   ├── ejemplo-de-uso.md
│   ├── diagrama-de-clases.png
│   └── diagrama-de-clases.drawio
├── src/
│   ├── main/java/org/marketcli/
│   │   ├── app/                      # Main y cuentas de demostración
│   │   ├── controlador/              # Operaciones de acceso, inventario y ventas
│   │   ├── modelo/                   # Clases del dominio y datos en memoria
│   │   ├── util/                     # Lectura, validación y excepciones
│   │   └── vista/                    # Menús por rol y diálogos de cada módulo
│   └── test/java/org/marketcli/       # Pruebas JUnit y datos de apoyo
├── pom.xml
└── README.md
```

## Instalación y ejecución

Usa **JDK 26** y **Maven**. Desde la carpeta del proyecto:

```bash
mvn compile
java -cp target/classes org.marketcli.app.Main
```

En IntelliJ IDEA, abre el proyecto como Maven, selecciona el JDK 26 y ejecuta `org.marketcli.app.Main`.

| Rol | Usuario | Contraseña de demostración |
| --- | --- | --- |
| Administrador | `admin` | `admin123` |
| Cajero | `cajero` | `cajero123` |

## Menús de la aplicación

| Menú | Opción | Qué hace |
| --- | --- | --- |
| Acceso | 1) Iniciar sesión | Pide usuario y contraseña. Abre el menú del rol autenticado. |
| Acceso | 0) Salir | Cierra la aplicación. |
| Administrador | 1) Registrar producto | Pide nombre, medida y precio. Asigna un SKU y deja el stock en cero. |
| Administrador | 2) Consultar catálogo de productos | Lista los productos registrados con precio, medida, existencias y estado. |
| Administrador | 3) Modificar producto | Cambia el nombre y el precio de un SKU. Conserva su medida y existencias. |
| Administrador | 4) Dar de baja producto | Da de baja un producto si su stock es cero. |
| Administrador | 5) Registrar proveedor | Registra un proveedor por nombre y le asigna un ID. |
| Administrador | 6) Modificar proveedor | Cambia el nombre del proveedor seleccionado por ID. |
| Administrador | 7) Dar de baja proveedor | Excluye al proveedor de nuevas entradas. Conserva sus datos en las entradas históricas. |
| Administrador | 8) Registrar entrada de mercancía | Pide un SKU, un proveedor activo y la cantidad recibida. Suma esa cantidad al stock y registra la entrada. |
| Administrador | 9) Consultar precio y existencias | Muestra el nombre, precio, medida y saldo del SKU. |
| Administrador | 10) Consultar historial de entradas | Lista las entradas con fecha, SKU, cantidad, medida y proveedor guardado. |
| Administrador | 11) Consultar historial de ventas | Muestra las ventas confirmadas con su detalle, total, efectivo y cambio. |
| Administrador | 0) Cerrar sesión | Regresa a la pantalla de acceso. |
| Cajero | 1) Consultar precio y existencias | Muestra el nombre, precio, medida y saldo del SKU. |
| Cajero | 2) Preparar venta | Abre el menú para capturar y cobrar una venta. |
| Cajero | 0) Cerrar sesión | Regresa a la pantalla de acceso. |
| Preparar venta | 1) Agregar producto | Muestra los productos con stock. Agrega la cantidad al SKU si hay existencias suficientes. |
| Preparar venta | 2) Cambiar cantidad | Reemplaza la cantidad de una partida si la nueva cantidad es válida y hay stock suficiente. |
| Preparar venta | 3) Retirar partida | Quita un SKU de la captura. |
| Preparar venta | 4) Consultar total | Muestra las partidas capturadas y el total. |
| Preparar venta | 5) Cobrar | Pide el efectivo. Si el cobro se confirma, descuenta existencias, registra la venta y muestra el cambio. |
| Preparar venta | 0) Cancelar | Descarta la captura y vuelve al menú de cajero sin cambiar existencias ni historial. |
| Medida del producto | 1) Unidad | Registra el producto para entradas y ventas en cantidades enteras. |
| Medida del producto | 2) Kilogramo | Registra el producto a granel y admite cantidades de hasta tres decimales. |

## Ejemplo de uso

Una sesión de consola muestra cómo recibir mercancía, responder a un intento de venta con stock insuficiente, cobrar una venta y consultar ambos historiales al cambiar de rol. [Ver la sesión de ejemplo](docs/ejemplo-de-uso.md)

## Casos de prueba

Seis pruebas existentes de **JUnit 5**, ejecutadas localmente. Para ejecutar la suite del proyecto, usa `mvn test`.

| ID | Descripción | Entrada | Resultado esperado | Resultado obtenido | Estatus |
| --- | --- | --- | --- | --- | --- |
| CP-01 | Iniciar y cerrar sesión · `ControladorAccesoTest.autenticaYCierraSesion` | Credenciales inválidas, acceso de administrador e intento de acceso de cajero antes y después del cierre. | Las credenciales inválidas y la segunda sesión se rechazan. El cajero puede entrar después del cierre. | Se rechazaron ambos intentos y el cajero inició sesión tras el cierre. | Pass |
| CP-05 | Registrar una entrada y conservar el proveedor · `InventarioTest.registraEntradaYConservaProveedorHistorico` | Entrada de 2.750 kg de frijol de Granos del Valle. Después se renombra y se da de baja al proveedor. | El saldo sube a 2.750 kg y la entrada conserva el ID y el nombre original del proveedor. | El saldo quedó en 2.750 kg y el historial conservó al proveedor original. | Pass |
| CP-07 | Validar cantidad según la medida · `ProductoTest.distingueCantidadPorUnidadYGranel` | Cantidad 1.5 para un jabón por unidad y frijol por kilogramo. | El jabón rechaza la cantidad y el frijol la acepta. | Se rechazó 1.5 para el jabón y se aceptó 1.5 kg para el frijol. | Pass |
| CP-08 | Cancelar una venta · `DialogoVentaTest.descartaCapturaAlCancelar` | Hay 5 unidades de aceite. Se agregan 2 a la captura y se cancela. | Quedan 5 unidades y el historial sigue vacío. | Se mostró la cancelación, quedaron 5 unidades y no se registró una venta. | Pass |
| CP-09 | Confirmar una venta en efectivo · `ControladorVentasTest.confirmaDosPartidasConUnSoloDescuento` | Se venden 2 aceites a $30 y 1 sal a $20. Hay 5 aceites y 1 sal. Se reciben $100. | Se registra una venta de $80, se devuelven $20 y quedan 3 unidades de aceite y 0 de sal. | Se registró una venta con el cambio y los saldos esperados. | Pass |
| CP-10 | Conservar el precio histórico · `DialogoVentaTest.muestraPrecioHistoricoEnDetalle` | Venta de 0.250 kg de frijol a $20.04/kg con $10. Después se cambia el nombre y el precio a $30/kg. | El historial conserva Frijol, $20.04/kg, total de $5.01 y cambio de $4.99. | El detalle mostró el nombre y el precio originales, el total de $5.01 y el cambio de $4.99. | Pass |

## Uso de IA en el proyecto

Durante el desarrollo de MarketCLI usamos herramientas de Inteligencia Artificial como apoyo para resolver dudas puntuales y revisar ideas, sin que hiciera el proyecto por nosotros.

En la parte de diseño, nos ayudó a confirmar cómo organizar los paquetes (app, vista, controlador, modelo y util) y a pulir algunos detalles de POO, como separar ProductoUnidad y ProductoGranel a partir de Producto, o usar interfaces como Menu e InventarioParaVenta para no acoplar tanto las clases.

Ya programando, la consultamos sobre todo como referencia rápida para dudas de Java —por ejemplo, el redondeo con BigDecimal, el manejo del Scanner en consola o casos raros al validar stock— y para asegurarnos de no olvidar escenarios importantes en las pruebas con JUnit 5.

También nos sirvió para darle una revisada de redacción y formato a la documentación (README.md, requisitos, Javadoc y ejemplo de uso). Al final, toda la lógica, el código y las pruebas las implementamos y verificamos nosotros directamente corriendo el programa y mvn test.

## Licencia

Proyecto académico de Diseño y Programación Orientada a Objetos.

[Licencia MIT](LICENSE)
