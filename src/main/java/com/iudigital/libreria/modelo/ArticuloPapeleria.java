/**
 * ArticuloPapeleria.java
 * Otra clase hija que hereda de Producto para cumplir con herencia y polimorfismo.
 */
package com.iudigital.libreria.modelo;

public class ArticuloPapeleria extends Producto {

    private final boolean escolar;

    public ArticuloPapeleria(String nombre, double precio, boolean escolar) {
        super(nombre, precio);
        this.escolar = escolar;
    }

    @Override
    public String categoria() {
        return escolar ? "Papeleria escolar" : "Papeleria de oficina";
    }
}
