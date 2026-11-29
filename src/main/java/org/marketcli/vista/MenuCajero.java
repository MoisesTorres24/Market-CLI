package org.marketcli.vista;

import org.marketcli.modelo.acceso.Usuario;
import org.marketcli.util.lectura.LectorConsola;
import org.marketcli.vista.inventario.DialogoInventario;
import org.marketcli.vista.ventas.DialogoVenta;

import java.util.Objects;

/**
 * Presenta las consultas de existencias y la opción de venta del cajero.
 */
public final class MenuCajero implements Menu {

    protected final LectorConsola lector;
    protected final DialogoInventario dialogoInventario;
    protected final DialogoVenta dialogoVenta;

    /**
     * Crea el menú con los diálogos que atienden sus opciones.
     *
     * @param lector lector compartido de consola
     * @param dialogoInventario diálogo de consulta de precio y existencias
     * @param dialogoVenta diálogo para preparar y cobrar una venta
     */
    public MenuCajero(LectorConsola lector, DialogoInventario dialogoInventario, DialogoVenta dialogoVenta) {
        this.lector = Objects.requireNonNull(lector, "lector");
        this.dialogoInventario = Objects.requireNonNull(dialogoInventario, "dialogoInventario");
        this.dialogoVenta = Objects.requireNonNull(dialogoVenta, "dialogoVenta");
    }

    /**
     * Presenta las opciones de caja hasta que el usuario cierra sesión.
     *
     * @param usuario cuenta de cajero autenticada que se asocia con la venta
     */
    @Override
    public void ejecutar(Usuario usuario) {
        while (true) {
            System.out.println("""
                    Menú de cajero
                    1) Consultar precio y existencias
                    2) Preparar venta
                    0) Cerrar sesión""");
            switch (lector.pedirOpcion("Opción: ", 0, 2)) {
                case 1 -> dialogoInventario.consultarPrecioYExistencias();
                case 2 -> dialogoVenta.prepararVenta(usuario);
                case 0 -> {
                    return;
                }
            }
        }
    }
}
