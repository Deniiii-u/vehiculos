/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.vehiculos;

/**
 *
 * @author denin
 */
public class Vehiculos {

    public static void main(String[] args) {
        automovil carro = new automovil(4, "Toyota", "Corolla", 2020);
        carro.arrancar();
        carro.mostrarDetalles();
        System.out.println("                  ");
        
        motocicleta moto = new motocicleta(250, "Honda", "CBR", 2022);
        moto.arrancar();
        moto.mostrarDetalles();
        System.out.println("                  ");

        camioncarga camion = new camioncarga(15.5, "Volvo", "FH16", 2021);
        camion.arrancar();
        camion.mostrarDetalles();
        camion.cargarMercancia();
    }
}
