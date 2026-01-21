/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import BDD.ConexionBdd;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import modelo.Factura;
import modelo.ItemFactura;

/**
 *
 * @author KEVIN
 */
public class FacturaControlador {
  
    private ConexionBdd conexionBdd;

    public FacturaControlador() {
        this.conexionBdd = new ConexionBdd();
    }

    public void guardarFacturaEnBase(Factura factura) {
        String sqlFactura = "INSERT INTO Facturas (cliente, fecha, total) VALUES (?, ?, ?)";
        String sqlDetalle = "INSERT INTO Detalle_Factura (id_factura, producto, cantidad, precio) VALUES (?, ?, ?, ?)";

        try (Connection conn = conexionBdd.conectar();
             PreparedStatement psF = conn.prepareStatement(sqlFactura, Statement.RETURN_GENERATED_KEYS)) {
            
            // 1. Guardar Encabezado
            psF.setString(1, factura.getCliente());
            psF.setString(2, factura.getFecha());
            psF.setDouble(3, factura.getTotal());
            psF.executeUpdate();

            // 2. Obtener ID generado
            ResultSet rs = psF.getGeneratedKeys();
            if (rs.next()) {
                int idFactura = rs.getInt(1);
                
                // 3. Guardar Detalles
                PreparedStatement psD = conn.prepareStatement(sqlDetalle);
                for (ItemFactura item : factura.getLineas()) {
                    psD.setInt(1, idFactura);
                    psD.setString(2, item.getNombre());
                    psD.setInt(3, item.getCantidad());
                    psD.setDouble(4, item.getPrecioUnitario());
                    psD.addBatch();
                }
                psD.executeBatch();
            }
            System.out.println("Factura guardada con éxito.");
        } catch (SQLException e) {
            System.out.println("Error al guardar: " + e.getMessage());
        }
    }
}

