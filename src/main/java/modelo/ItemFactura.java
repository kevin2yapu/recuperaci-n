/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author KEVIN
 */

// Clase padre que aplica herencia






public abstract class ItemFactura {
    protected String nombre;
    protected double precioUnitario;
    protected int cantidad;

    public ItemFactura(String nombre, double precio, int cantidad) {
        this.nombre = nombre;
        this.precioUnitario = precio;
        this.cantidad = cantidad;
    }

    public abstract double calcularSubtotal();

    // Getters necesarios para el Controlador
    public String getNombre() { return nombre; }
    public int getCantidad() { return cantidad; }
    public double getPrecioUnitario() { return precioUnitario; }
}