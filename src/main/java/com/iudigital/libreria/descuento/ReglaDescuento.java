/**
 * ReglaDescuento.java
 * Cree esta interfaz para las reglas de descuento. Asi cumplo con el principio
 * abierto/cerrado de SOLID porque puedo crear nuevas reglas sin modificar las demas clases.
 */
package com.iudigital.libreria.descuento;

public interface ReglaDescuento {

    String nombre();

    /** Con este metodo calculo el valor en pesos que se le va a descontar al subtotal. */
    double calcular(double subtotal);
}
