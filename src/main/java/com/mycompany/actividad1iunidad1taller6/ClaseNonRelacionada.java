/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.actividad1iunidad1taller6;

/**
 *
 * @author Zaduke
 */
public class ClaseNonRelacionada {
    public void intentarAcceso() {
        Vehiculo vehiculo = new Vehiculo("Auto", "Toyota");
        // Las siguientes líneas causarían errores de compilación:
        // System.out.println(vehiculo.tipo); // Error: tipo tiene acceso protected
        // System.out.println(vehiculo.marca); // Error: marca tiene acceso protected
    }
}
