/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author KEVIN
 */

public class ProductoFisico extends ItemFactura {
    
    public ProductoFisico(String nombre, double precio, int cantidad, double peso) {
        // Llama al constructor del padre (ItemFactura)
        super(nombre, precio, cantidad);
    }

    @Override
    public double calcularSubtotal() {
        return precioUnitario * cantidad;
    }
}
    

