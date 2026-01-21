/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author KEVIN
 */


public class Factura {
    private String cliente;
    private String fecha;
    private List<ItemFactura> lineas;

    public Factura(String cliente, String fecha) {
        this.cliente = cliente;
        this.fecha = fecha;
        this.lineas = new ArrayList<ItemFactura>(); // Se especifica el tipo por compatibilidad
    }

    public void setCliente(String cliente) { this.cliente = cliente; }
    public String getCliente() { return cliente; }
    public List<ItemFactura> getLineas() { return lineas; }

    public void agregarLinea(ItemFactura item) {
        this.lineas.add(item);
    }
public void setFecha(String fecha) { this.fecha = fecha; }

public String getFecha() { return fecha; }


 public double getSubtotal() {
    double sub = 0;
    for (ItemFactura item : lineas) {
        sub += item.calcularSubtotal();
    }
    return sub;

    
}

    public double getIva() { return getSubtotal() * 0.15; }
    public double getTotal() { return getSubtotal() + getIva(); }
}