package org.marketcli.app;

import org.marketcli.controlador.acceso.ControladorAcceso;
import org.marketcli.controlador.inventario.ControladorInventario;
import org.marketcli.controlador.ventas.ControladorVentas;
import org.marketcli.modelo.acceso.Rol;
import org.marketcli.modelo.acceso.Usuario;
import org.marketcli.modelo.inventario.Inventario;
import org.marketcli.util.lectura.LectorConsola;
import org.marketcli.vista.MenuAdministrador;
import org.marketcli.vista.MenuCajero;
import org.marketcli.vista.acceso.PantallaAcceso;
import org.marketcli.vista.inventario.DialogoInventario;
import org.marketcli.vista.ventas.DialogoVenta;

import java.util.Map;
import java.util.Scanner;

/**
 * Ensambla la aplicación y abre la pantalla de acceso.
 */
public final class Main {

    private Main() {
    }

    /**
     * Crea las cuentas de demostración e inicia MarketCLI con un inventario compartido.
     *
     * @param args argumentos de ejecución
     */
    public static void main(String[] args) {
        Usuario administrador = new Usuario("admin", "admin123", Rol.ADMINISTRADOR);
        Usuario cajero = new Usuario("cajero", "cajero123", Rol.CAJERO);
        ControladorAcceso controladorAcceso = new ControladorAcceso(administrador, cajero);
        Inventario inventario = new Inventario();
        ControladorInventario controladorInventario = new ControladorInventario(inventario);
        ControladorVentas controladorVentas = new ControladorVentas(inventario);

        try (Scanner scanner = new Scanner(System.in)) {
            LectorConsola lector = new LectorConsola(scanner);
            DialogoInventario dialogoInventario = new DialogoInventario(lector, controladorInventario);
            DialogoVenta dialogoVenta = new DialogoVenta(lector, controladorVentas);
            MenuAdministrador menuAdministrador = new MenuAdministrador(lector, dialogoInventario, dialogoVenta);
            MenuCajero menuCajero = new MenuCajero(lector, dialogoInventario, dialogoVenta);
            PantallaAcceso pantalla = new PantallaAcceso(lector, controladorAcceso,
                    Map.of(Rol.ADMINISTRADOR, menuAdministrador, Rol.CAJERO, menuCajero));
            pantalla.ejecutar();
        }
    }
}
