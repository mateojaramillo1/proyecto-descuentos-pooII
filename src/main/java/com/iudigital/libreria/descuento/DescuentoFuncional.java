/**
 * DescuentoFuncional.java
 * Esta clase la hice para conectar mi interfaz funcional CalculoFuncional con ReglaDescuento.
 */
package com.iudigital.libreria.descuento;

public class DescuentoFuncional implements ReglaDescuento {

    private final String nombre;
    private final CalculoFuncional calculo;

    public DescuentoFuncional(String nombre, CalculoFuncional calculo) {
        this.nombre = nombre;
        this.calculo = calculo;
    }

    @Override
    public String nombre() {
        return nombre;
    }

    @Override
    public double calcular(double subtotal) {
        return calculo.descontar(subtotal);
    }

    @Override
    public String toString() {
        return nombre;
    }
}
