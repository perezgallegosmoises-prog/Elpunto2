package elpunto2;

public class Inventario {
    
    private String nombreTienda;
    // Declaración del arreglo de objetos Producto con capacidad para 100 artículos
    private Producto[] listaProductos;
    // Variable contador que lleva el control de cuántos espacios están ocupados
    private int n; 

    public Inventario(String nombreTienda) {
        this.nombreTienda = nombreTienda;
        // Inicializamos el arreglo en memoria con 100 posiciones
        this.listaProductos = new Producto[100]; 
        this.n = 0;
    }

    public String getNombreTienda() {
        return nombreTienda;
    }

    public int getN() {
        return n;
    }

    // Devuelve el producto guardado en la posición (índice) indicada del arreglo
    public Producto get(int pos) {
        return listaProductos[pos];
    }

    // Operación 1: Agregar un producto nuevo en la siguiente posición libre del arreglo
    public boolean agregarProducto(Producto p) {
        // Verificamos que no se pase del límite de 100 espacios
        if (n < listaProductos.length) {
            listaProductos[n] = p; // Se guarda el objeto en la posición n
            n++; // Aumenta el contador de productos registrados
            return true;
        }
        return false; // Retorna false si el arreglo ya está lleno
    }

    // Operación 2: Búsqueda secuencial en el arreglo por nombre del producto
    public int buscarPorNombre(String nombreBuscado) {
        // Recorremos únicamente las posiciones ocupadas (de 0 a n - 1)
        for (int i = 0; i < n; i++) {
            // Comparamos sin importar mayúsculas o minúsculas
            if (listaProductos[i].getNombre().equalsIgnoreCase(nombreBuscado.trim())) {
                return i; // Regresa el índice donde se encontró el producto
            }
        }
        return -1; // Regresa -1 si terminó de buscar y no existe
    }

    // Operación 3: Recorrido del arreglo para calcular el valor total en dinero
    public double calcularValorInventario() {
        double total = 0;
        for (int i = 0; i < n; i++) {
            // Sumamos (precio * cantidad) de cada elemento del arreglo
            total += listaProductos[i].getValorTotal();
        }
        return total;
    }
}