/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package elpunto2;

/**
 *
 * @author perez
 */
import javax.swing.JComboBox;
import javax.swing.JOptionPane;

public class Interfaz {

    public int muestraMenu(String tienda, double dineroCaja) {
        String[] opciones = {
            "Agregar o resurtir producto",
            "Registrar venta",
            "Ver inventario y valor total",
            "Ver dinero acumulado en caja"
        };

        JComboBox<String> combo = new JComboBox<>(opciones);
        Object[] mensaje = {"Elija una opción", combo};
        Object[] botones = {"Aceptar", "Salir"};

        int botonPresionado = JOptionPane.showOptionDialog(
                null,
                mensaje,
                "Menú General",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null,
                botones,
                botones[0]
        );

        if (botonPresionado != 0) {
            return 5;
        }

        return combo.getSelectedIndex() + 1;
    }

    public Producto pideDatosProducto() {
        String nombre = JOptionPane.showInputDialog("Nombre del producto:");
        if (nombre == null || nombre.trim().isEmpty()) {
            return null;
        }

        boolean mal = false;
        double precio = 0;
        do {
            try {
                mal = false;
                String s = JOptionPane.showInputDialog("Precio de " + nombre + ":");
                if (s == null) {
                    return null;
                }
                precio = Double.parseDouble(s);
            } catch (NumberFormatException e) {
                mal = true;
            }
        } while (mal);

        int cantidad = 0;
        do {
            try {
                mal = false;
                String s = JOptionPane.showInputDialog("Cantidad a agregar de " + nombre + ":");
                if (s == null) {
                    return null;
                }
                cantidad = Integer.parseInt(s);
            } catch (NumberFormatException e) {
                mal = true;
            }
        } while (mal);

        return new Producto(nombre.trim(), precio, cantidad);
    }

    public String pideNombreVenta() {
        return JOptionPane.showInputDialog("Nombre del producto a vender:");
    }

    public int pideCantidadVenta(Producto prod) {
        boolean mal = false;
        int cant = 0;
        do {
            try {
                mal = false;
                String s = JOptionPane.showInputDialog(
                        "Producto: " + prod.getNombre() + "\n"
                        + "Precio unitario: $" + prod.getPrecio() + "\n"
                        + "Disponibles: " + prod.getCantidad() + "\n\n"
                        + "¿Cuántas unidades desea vender?");
                if (s == null) {
                    return 0;
                }
                cant = Integer.parseInt(s);
            } catch (NumberFormatException e) {
                mal = true;
            }
        } while (mal);
        return cant;
    }

    public void muestraMensaje(String mensaje) {
        JOptionPane.showMessageDialog(null, mensaje);
    }

    public void muestraInventario(Inventario inv) {
        if (inv.getN() == 0) {
            JOptionPane.showMessageDialog(null, "El inventario está vacío.");
            return;
        }

        String cad = "INVENTARIO DE " + inv.getNombreTienda() + "\n\n";
        for (int i = 0; i < inv.getN(); i++) {
            Producto p = inv.get(i);
            cad = cad + (i + 1) + ". " + p.toString() + " | Valor: $" + p.getValorTotal() + "\n";
        }
        cad = cad + "\nValor total del inventario restante: $" + inv.calcularValorInventario();

        JOptionPane.showMessageDialog(null, cad);
    }

    public void muestraCaja(Caja sesion) {
        String cad = "Ventas realizadas: " + sesion.getVentasRealizadas() + "\n\n";
        if (sesion.getVentasRealizadas() == 0) {
            cad += "Aún no se han registrado ventas.\n\n";
        } else {
            cad += "Detalle de lo vendido:\n" + sesion.getHistorialVentas() + "\n";
        }
        cad += "Dinero total acumulado en caja: $" + sesion.getDineroCaja();
        JOptionPane.showMessageDialog(null, "CORTE DE CAJA\n\n" + cad);
    }
}