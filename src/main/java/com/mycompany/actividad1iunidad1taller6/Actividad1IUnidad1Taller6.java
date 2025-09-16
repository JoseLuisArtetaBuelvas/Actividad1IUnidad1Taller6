/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.actividad1iunidad1taller6;

/**
 *
 * @author Zaduke
 */
public class Actividad1IUnidad1Taller6 {

    public static void main(String[] args) {
        Gerente gerente = new Gerente("Juan Pérez", 5000.0, "Ventas");
        gerente.mostrarInformacion();
        
        System.out.println();
        
        // Prueba Ejercicio 2
        Moto moto = new Moto("Deportiva", "Honda", 600);
        moto.mostrarDatos();
        
        System.out.println();
        
        // Prueba Ejercicio 3
        BancoSeguro cuenta = new BancoSeguro(1000.0);
        System.out.println("Saldo inicial: " + cuenta.getSaldo());
        cuenta.depositar(500.0);
        System.out.println("Después del depósito: " + cuenta.getSaldo());
        cuenta.retirar(200.0);
        System.out.println("Después del retiro: " + cuenta.getSaldo());
    }
}
