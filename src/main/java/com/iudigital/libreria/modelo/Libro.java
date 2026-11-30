/**
 * Libro.java
 * Clase hija que hereda de Producto para representar los libros.
 */
package com.iudigital.libreria.modelo;

public class Libro extends Producto {

    private final String autor;
    private final boolean tapaDura;

    public Libro(String nombre, String autor, double precio, boolean tapaDura) {
        super(nombre, precio);
        this.autor = autor;
        this.tapaDura = tapaDura;
    }

    public String getAutor() {
        return autor;
    }

    @Override
    public String categoria() {
        return tapaDura ? "Libro de tapa dura" : "Libro de bolsillo";
    }

    @Override
    public String detalle() {
        return super.detalle() + " (autor " + autor + ")";
    }
}
