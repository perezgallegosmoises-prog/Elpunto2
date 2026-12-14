/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package elpunto2;

/**
 *
 * @author perez
 */

public class Caja {
   
    private int ventasRealizadas;
    private double dineroCaja;
    private String historialVentas;

    public Caja() {
        this.ventasRealizadas = 0;
        this.dineroCaja = 0;
        this.historialVentas = "";
    }

    public int getVentasRealizadas() {
        return ventasRealizadas;
    }

    public void setVentasRealizadas(int ventasRealizadas) {
        this.ventasRealizadas = ventasRealizadas;
    }

    public double getDineroCaja() {
        return dineroCaja;
    }

    public void setDineroCaja(double dineroCaja) {
        this.dineroCaja = dineroCaja;
    }

    public String getHistorialVentas() {
        return historialVentas;
    }

    public void setHistorialVentas(String historialVentas) {
        this.historialVentas = historialVentas;
    }

    public void registrarVenta(String nombreProducto, int cantidad, double montoVenta) {
        this.dineroCaja += montoVenta;
        this.ventasRealizadas++;
        this.historialVentas += this.ventasRealizadas + ". " + nombreProducto
                + " (x" + cantidad + ") - $" + montoVenta + "\n";
    }
}