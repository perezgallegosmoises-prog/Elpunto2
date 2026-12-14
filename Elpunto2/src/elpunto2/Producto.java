/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package elpunto2;

/**
 *
 * @author perez
 */
public class Producto {
    private String nombre;
    private double precio;
    private int cantidad;

    public Producto() {
    }

    public Producto(String nombre, double precio, int cantidad) {
        this.nombre = nombre;
        this.precio = precio;
        this.cantidad = cantidad;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public void descontarCantidad(int vendidos) {
        this.cantidad = this.cantidad - vendidos;
    }

    public void agregarCantidad(int nuevos) {
        this.cantidad = this.cantidad + nuevos;
    }

    public double getValorTotal() {
        return this.precio * this.cantidad;
    }

    @Override
    public String toString() {
        return nombre + " | Precio: $" + precio + " | Stock: " + cantidad;
    }
}