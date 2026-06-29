/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.vehiculos;

/**
 *
 * @author denin
 */
public class motocicleta extends vehiculo {

    //atributo extra
    private int cilindrada;
    
    
    public motocicleta(int cilindrada, String marca, String modelo, int año) {
        super(marca, modelo, año);
        this.cilindrada = cilindrada;
    }

    public int getCilindrada() {
        return cilindrada;
    }

    public void setCilindrada(int cilindrada) {
        this.cilindrada = cilindrada;
    }

    @Override
    public void arrancar() {
        System.out.println("La motocicleta arranca con una patada de encendido");
    }

    @Override
    public void mostrarDetalles() {
        System.out.println("Marca: " + marca);
        System.out.println("Modelo: " + modelo);
        System.out.println("Año: " + año);
        System.out.println("Cilindrada: " + cilindrada);
    }

}