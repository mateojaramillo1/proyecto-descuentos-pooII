/**
 * Producto.java
 * Esta la hice como clase base abstracta para los productos de la libreria.
 */
package com.iudigital.libreria.modelo;

public abstract class Producto {

    private final String nombre;
    private final double precio;

    protected Producto(String nombre, double precio) {
        if (precio < 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo: " + nombre);
        }
        this.nombre = nombre;
        this.precio = precio;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    /** Deje este metodo abstracto para aplicar polimorfismo en las clases hijas. */
    public abstract String categoria();

    public String detalle() {
        return categoria() + ": " + nombre;
    }

    @Override
    public String toString() {
        return nombre + "  ($" + String.format("%,.0f", precio) + ")";
    }
}
