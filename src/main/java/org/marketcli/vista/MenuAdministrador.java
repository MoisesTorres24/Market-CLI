package org.marketcli.vista;

import org.marketcli.modelo.acceso.Usuario;
import org.marketcli.util.lectura.LectorConsola;
import org.marketcli.vista.inventario.DialogoInventario;
import org.marketcli.vista.ventas.DialogoVenta;

import java.util.Objects;

/**
 * Presenta las opciones de catálogos, inventario e historiales del administrador.
 */
public final class MenuAdministrador implements Menu {

    // AGREGACIÓN: reutiliza los componentes de consola durante la sesión.
    protected final LectorConsola lector;
    protected final DialogoInventario dialogoInventario;
    protected final DialogoVenta dialogoVenta;

    /**
     * Crea el menú con los diálogos que atienden sus opciones.
     *
     * @param lector lector compartido de consola
     * @param dialogoInventario diálogo de catálogos y existencias
     * @param dialogoVenta diálogo que presenta el historial de ventas
     */
    public MenuAdministrador(LectorConsola lector, DialogoInventario dialogoInventario, DialogoVenta dialogoVenta) {
        this.lector = Objects.requireNonNull(lector, "lector");
        this.dialogoInventario = Objects.requireNonNull(dialogoInventario, "dialogoInventario");
        this.dialogoVenta = Objects.requireNonNull(dialogoVenta, "dialogoVenta");
    }

    /**
     * Presenta las opciones de administración hasta que el usuario cierra sesión.
     *
     * @param usuario cuenta de administrador autenticada
     */
    @Override
    public void ejecutar(Usuario usuario) {
        while (true) {
            System.out.println("""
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
                    0) Cerrar sesión""");
            switch (lector.pedirOpcion("Opción: ", 0, 11)) {
                case 1 -> dialogoInventario.registrarProducto();
                case 2 -> dialogoInventario.consultarProductos();
                case 3 -> dialogoInventario.modificarProducto();
                case 4 -> dialogoInventario.darDeBajaProducto();
                case 5 -> dialogoInventario.registrarProveedor();
                case 6 -> dialogoInventario.modificarProveedor();
                case 7 -> dialogoInventario.darDeBajaProveedor();
                case 8 -> dialogoInventario.registrarEntrada();
                case 9 -> dialogoInventario.consultarPrecioYExistencias();
                case 10 -> dialogoInventario.mostrarHistorialEntradas();
                case 11 -> dialogoVenta.mostrarHistorialVentas();
                case 0 -> {
                    return;
                }
            }
        }
    }
}
