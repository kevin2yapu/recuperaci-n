/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BDD;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author KEVIN
 */

public class ConexionBdd {
    // Asegúrate de que el nombre de la base de datos sea el que creaste
    private static final String URL = "jdbc:mysql://localhost:3306/factura";
    private static final String USER = "root"; 
    private static final String PASSWORD = "Weak"; // Si tienes contraseña en MySQL, ponla aquí

    public Connection conectar() {
        Connection conn = null;
        try {
            // Cargar el driver (necesario en algunas versiones de JDK)
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("CONEXION EXITOSA");
        } catch (ClassNotFoundException | SQLException e) {
            System.out.println("ERROR DE CONEXION: " + e.getMessage());
        }
        return conn;
    }
}

