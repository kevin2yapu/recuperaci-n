/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.factura;

import vista.VistaFactura;

/**
 *
 * @author KEVIN
 */


public class Factura { 
    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                VistaFactura pantalla = new VistaFactura();
                pantalla.setLocationRelativeTo(null);
                pantalla.setVisible(true);
            }
        });
    }
}
