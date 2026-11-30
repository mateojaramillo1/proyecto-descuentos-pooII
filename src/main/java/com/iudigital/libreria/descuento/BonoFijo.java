/**
 * BonoFijo.java
 * Esta regla la hice para descontar un bono fijo cuando la compra supera un monto minimo.
 */
package com.iudigital.libreria.descuento;

public class BonoFijo implements ReglaDescuento {

    private final String nombre;
    private final double valor;
    private final double compraMinima;

    public BonoFijo(String nombre, double valor, double compraMinima) {
        this.nombre = nombre;
        this.valor = valor;
        this.compraMinima = compraMinima;
    }

    @Override
    public String nombre() {
        return nombre;
    }

    @Override
    public double calcular(double subtotal) {
        return subtotal >= compraMinima ? valor : 0;
    }

    @Override
    public String toString() {
        return nombre;
    }
}
