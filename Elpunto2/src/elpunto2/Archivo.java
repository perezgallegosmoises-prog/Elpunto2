package elpunto2;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

public class Archivo {

    // Método para guardar todo el inventario y el estado de la caja en archivos .txt
    public void guardarDatos(Inventario inv, Caja caja) {
        try {
            // 1. Abrimos inventario.txt para escribir desde cero con los datos actuales
            PrintWriter pwInv = new PrintWriter(new FileWriter("inventario.txt"));
            
            // Recorremos el arreglo de productos desde 0 hasta n (total registrados)
            for (int i = 0; i < inv.getN(); i++) {
                Producto p = inv.get(i);
                // Escribimos cada producto en una línea separando sus datos con ";"
                pwInv.println(p.getNombre() + ";" + p.getPrecio() + ";" + p.getCantidad());
            }
            // Cerramos el flujo para asegurar que se guarden los cambios en el archivo
            pwInv.close();

            // 2. Abrimos caja.txt para guardar el acumulado de ventas y el historial
            PrintWriter pwCaja = new PrintWriter(new FileWriter("caja.txt"));
            pwCaja.println(caja.getVentasRealizadas()); // Línea 1: número de ventas
            pwCaja.println(caja.getDineroCaja());       // Línea 2: dinero total en caja
            pwCaja.print(caja.getHistorialVentas());    // Línea 3+: detalle de ventas
            pwCaja.close();
            
        } catch (IOException e) {
            // Si ocurre un error de entrada/salida en el disco, se muestra en consola
            System.out.println("Error al guardar archivos: " + e.getMessage());
        }
    }

    // Método para leer los archivos .txt al iniciar el programa y pasarlos a memoria
    public void cargarDatos(Inventario inv, Caja caja) {
        try {
            // 1. Verificar si existe inventario.txt antes de intentar leerlo
            File fInv = new File("inventario.txt");
            if (fInv.exists()) {
                Scanner sc = new Scanner(fInv);
                // Leemos el archivo línea por línea mientras haya contenido
                while (sc.hasNextLine()) {
                    String linea = sc.nextLine();
                    if (!linea.trim().isEmpty()) {
                        // Dividimos la línea en 3 partes usando el ";" como separador
                        String[] partes = linea.split(";");
                        String nombre = partes[0];
                        double precio = Double.parseDouble(partes[1]);
                        int cantidad = Integer.parseInt(partes[2]);
                        // Creamos el objeto Producto y lo agregamos al arreglo en memoria
                        inv.agregarProducto(new Producto(nombre, precio, cantidad));
                    }
                }
                sc.close();
            }

            // 2. Verificar si existe caja.txt para recuperar ventas anteriores
            File fCaja = new File("caja.txt");
            if (fCaja.exists()) {
                Scanner sc = new Scanner(fCaja);
                // La primera línea corresponde al contador de ventas realizadas
                if (sc.hasNextLine()) {
                    caja.setVentasRealizadas(Integer.parseInt(sc.nextLine()));
                }
                // La segunda línea corresponde al dinero acumulado en caja
                if (sc.hasNextLine()) {
                    caja.setDineroCaja(Double.parseDouble(sc.nextLine()));
                }
                // Las líneas restantes se juntan para reconstruir el historial de ventas
                String historial = "";
                while (sc.hasNextLine()) {
                    historial += sc.nextLine() + "\n";
                }
                caja.setHistorialVentas(historial);
                sc.close();
            }
        } catch (Exception e) {
            System.out.println("Error al cargar archivos: " + e.getMessage());
        }
    }
}