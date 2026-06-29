/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.vehiculos;

/**
 *
 * @author denin
 */
public class camioncarga extends vehiculo {

    //atributo extra
    private double capacidadToneladas;
    public camioncarga(double capacidadToneladas, String marca, String modelo, int año) {
        super(marca, modelo, año);
        this.capacidadToneladas = capacidadToneladas;
    }

    public double getCapacidadToneladas() {
        return capacidadToneladas;
    }

    public void setCapacidadToneladas(double capacidadToneladas) {
        this.capacidadToneladas = capacidadToneladas;
    }

    @Override
    public void mostrarDetalles() {
        System.out.println("Marca: " + marca);
        System.out.println("Modelo: " + modelo);
        System.out.println("Año: " + año);
        System.out.println("Capacidad en toneladas: " + capacidadToneladas);
    }
    //metodo exclusivo
    public void cargarMercancia() {
        System.out.println("El camion esta siendo cargado");
    }

}
