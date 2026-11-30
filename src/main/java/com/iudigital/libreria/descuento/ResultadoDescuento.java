/**
 * ResultadoDescuento.java
 * Aqui guardo los datos finales despues de calcular el descuento (subtotal, descuento y total).
 */
package com.iudigital.libreria.descuento;

public record ResultadoDescuento(String regla, double subtotal, double descuento, double total) {

    public static ResultadoDescuento de(double subtotal, ReglaDescuento regla) {
        // valido con Math.min para que el descuento nunca vaya a quedar mayor que el subtotal
        double descuento = Math.min(regla.calcular(subtotal), subtotal);
        return new ResultadoDescuento(regla.nombre(), subtotal, descuento, subtotal - descuento);
    }

    public double porcentajeEfectivo() {
        return subtotal == 0 ? 0 : descuento * 100 / subtotal;
    }
}
