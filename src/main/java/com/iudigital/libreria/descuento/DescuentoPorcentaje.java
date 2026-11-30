/**
 * DescuentoPorcentaje.java
 * Esta clase la use para calcular un descuento por porcentaje normal sobre el subtotal.
 */
package com.iudigital.libreria.descuento;

public class DescuentoPorcentaje implements ReglaDescuento {

    private final String nombre;
    private final double porcentaje;

    public DescuentoPorcentaje(String nombre, double porcentaje) {
        this.nombre = nombre;
        this.porcentaje = porcentaje;
    }

    @Override
    public String nombre() {
        return nombre;
    }

    @Override
    public double calcular(double subtotal) {
        return subtotal * porcentaje / 100;
    }

    @Override
    public String toString() {
        return nombre;
    }
}
