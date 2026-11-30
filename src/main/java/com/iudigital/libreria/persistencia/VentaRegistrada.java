/**
 * VentaRegistrada.java
 * Aqui represento cada venta que traigo guardada desde la tabla ventas de la base de datos.
 */
package com.iudigital.libreria.persistencia;

public record VentaRegistrada(int id, String fecha, String regla,
                              double subtotal, double descuento, double total) {
}
