package elpunto2;

public class puntodeventa {

    public static void main(String[] args) {
        Interfaz interfaz = new Interfaz();
        Inventario inventario = new Inventario("EL PUNTO");
        Caja sesion = new Caja();
        // Creamos el objeto Archivo para conectar el programa con los .txt
        Archivo archivo = new Archivo();

        // Cargar datos previos desde inventario.txt y caja.txt al iniciar el programa
        archivo.cargarDatos(inventario, sesion);

        int opcion;
        do {
            opcion = interfaz.muestraMenu(inventario.getNombreTienda(), sesion.getDineroCaja());

            switch (opcion) {
                case 1:
                    Producto nuevo = interfaz.pideDatosProducto();
                    if (nuevo != null) {
                        if (nuevo.getPrecio() <= 0 || nuevo.getCantidad() <= 0) {
                            interfaz.muestraMensaje("El precio y la cantidad deben ser mayores a 0.");
                            break;
                        }
                        int posExistente = inventario.buscarPorNombre(nuevo.getNombre());
                        if (posExistente != -1) {
                            Producto existente = inventario.get(posExistente);
                            existente.agregarCantidad(nuevo.getCantidad());
                            existente.setPrecio(nuevo.getPrecio());
                            // Actualizamos inventario.txt tras resurtir un producto existente
                            archivo.guardarDatos(inventario, sesion);
                            interfaz.muestraMensaje("Producto resurtido. Stock actualizado a: "
                                    + existente.getCantidad());
                        } else if (inventario.agregarProducto(nuevo)) {
                            // Guardamos en inventario.txt el nuevo producto registrado
                            archivo.guardarDatos(inventario, sesion);
                            interfaz.muestraMensaje("Producto agregado correctamente.");
                        } else {
                            interfaz.muestraMensaje("Inventario lleno.");
                        }
                    }
                    break;

                case 2: 
                    if (inventario.getN() == 0) {
                        interfaz.muestraMensaje("No hay productos registrados para vender.");
                        break;
                    }
                    String nombreBuscado = interfaz.pideNombreVenta();
                    if (nombreBuscado == null || nombreBuscado.trim().isEmpty()) {
                        break;
                    }
                    int pos = inventario.buscarPorNombre(nombreBuscado);
                    if (pos == -1) {
                        interfaz.muestraMensaje("Producto no encontrado.");
                    } else {
                        Producto prod = inventario.get(pos);
                        int cantVenta = interfaz.pideCantidadVenta(prod);

                        if (cantVenta <= 0) {
                            interfaz.muestraMensaje("Operación cancelada o cantidad inválida.");
                        } else if (cantVenta > prod.getCantidad()) {
                            interfaz.muestraMensaje("Stock insuficiente. Solo hay " + prod.getCantidad() + " unidades.");
                        } else {
                            prod.descontarCantidad(cantVenta);
                            double totalVenta = prod.getPrecio() * cantVenta;
                            sesion.registrarVenta(prod.getNombre(), cantVenta, totalVenta);
                            // Guardamos en inventario.txt y caja.txt los cambios tras la venta
                            archivo.guardarDatos(inventario, sesion);
                            interfaz.muestraMensaje("Venta registrada por $" + totalVenta
                                    + "\nExistencias restantes: " + prod.getCantidad());
                        }
                    }
                    break;

                case 3: 
                    interfaz.muestraInventario(inventario);
                    break;

                case 4:
                    interfaz.muestraCaja(sesion);
                    break;

                case 5:
                    // Respaldo final de inventario.txt y caja.txt antes de cerrar el sistema
                    archivo.guardarDatos(inventario, sesion);
                    interfaz.muestraCaja(sesion);
                    interfaz.muestraMensaje("Cerrando sistema EL PUNTO.");
                    break;

                default:
                    interfaz.muestraMensaje("Opción no válida. Elige del 1 al 5.");
                    break;
            }
        } while (opcion != 5);

        System.exit(0);
    }
}