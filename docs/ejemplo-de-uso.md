# Ejemplo de uso de MarketCLI

Una tienda recibe cinco unidades de arroz a $30 cada una. En la misma ejecución, el cajero vende dos y el administrador vuelve a entrar para consultar las existencias y los historiales.

La transcripción combina la salida de una ejecución real con los valores ingresados después de cada solicitud. Se omiten los menús repetidos. Puedes consultar todas las opciones en la [tabla de menús](../README.md#menús-de-la-aplicación).

## 1. Administrador · Recibir mercancía

Se registra el arroz por unidad, se da de alta al proveedor y se reciben cinco unidades. El administrador cierra sesión con la opción 0 de su menú.

```text
1) Iniciar sesión
0) Salir
Opción: 1
Usuario: admin
Contraseña: admin123
Menú de administrador
1) Registrar producto
2) Consultar catálogo de productos
3) Modificar producto
4) Dar de baja producto
5) Registrar proveedor
6) Modificar proveedor
7) Dar de baja proveedor
8) Registrar entrada de mercancía
9) Consultar precio y existencias
10) Consultar historial de entradas
11) Consultar historial de ventas
0) Cerrar sesión
Opción: 1
Nombre: Arroz
1) Unidad
2) Kilogramo
Medida: 1
Precio: 30
Producto registrado con SKU 1.
Opción: 5
Nombre del proveedor: Proveedor Norte
Proveedor registrado con id 1.
Opción: 8
Productos activos:
1) Arroz (Unidad)
Proveedores activos:
1) Proveedor Norte
SKU: 1
Id del proveedor: 1
Cantidad: 5
Entrada 1 registrada. Existencias: 5
Opción: 0
```

## 2. Cajero · Consultar y vender

El cajero consulta el saldo e intenta agregar seis unidades. La consola indica que hay cinco disponibles. El cajero agrega dos unidades, cobra $100 y el sistema devuelve $40 de cambio.

```text
1) Iniciar sesión
0) Salir
Opción: 1
Usuario: cajero
Contraseña: cajero123
Menú de cajero
1) Consultar precio y existencias
2) Preparar venta
0) Cerrar sesión
Opción: 1
SKU: 1
Nombre: Arroz
Precio: $30.00
Medida: Unidad
Existencias: 5
Opción: 2
1) Agregar producto
2) Cambiar cantidad
3) Retirar partida
4) Consultar total
5) Cobrar
0) Cancelar
Opción: 1
Productos disponibles:
SKU 1 | Arroz | Precio: $30.00 | Unidad | Disponible: 5
SKU: 1
Cantidad: 6
Stock insuficiente para el SKU 1. Disponible: 5
Opción: 1
Productos disponibles:
SKU 1 | Arroz | Precio: $30.00 | Unidad | Disponible: 5
SKU: 1
Cantidad: 2
Partida actualizada. SKU 1 | Cantidad: 2
Opción: 5
Total a cobrar: $60.00
Efectivo: 100
Venta 1 confirmada | Total: $60.00 | Efectivo: $100.00 | Cambio: $40.00
Opción: 0
```

## 3. Administrador · Verificar saldo e historiales

Al volver a entrar, el administrador comprueba que quedan tres unidades y que el historial conserva la entrada de cinco. Luego cambia el nombre del producto a Arroz nuevo y el precio a $35. El historial de ventas sigue mostrando Arroz y el precio original de $30 por unidad.

```text
1) Iniciar sesión
0) Salir
Opción: 1
Usuario: admin
Contraseña: admin123
Menú de administrador
1) Registrar producto
2) Consultar catálogo de productos
3) Modificar producto
4) Dar de baja producto
5) Registrar proveedor
6) Modificar proveedor
7) Dar de baja proveedor
8) Registrar entrada de mercancía
9) Consultar precio y existencias
10) Consultar historial de entradas
11) Consultar historial de ventas
0) Cerrar sesión
Opción: 9
SKU: 1
Nombre: Arroz
Precio: $30.00
Medida: Unidad
Existencias: 3
Opción: 10
Entrada 1 | Fecha: 2026-11-29 19:20:14 | SKU: 1 | Cantidad: 5 | Medida: Unidad | Proveedor: 1 - Proveedor Norte
Opción: 3
SKU: 1
Nuevo nombre: Arroz nuevo
Nuevo precio: 35
Producto actualizado.
Opción: 11
Venta 1 | Fecha: 2026-11-29 19:20:14 | Cajero: cajero | Total: $60.00 | Efectivo: $100.00 | Cambio: $40.00
  SKU: 1 | Producto: Arroz | Medida: Unidad | Cantidad: 2 | Precio unitario: $30.00 | Importe: $60.00
Opción: 0
Opción: 0
```
