/**
 * DescuentoPorCliente.java
 * Aqui aplico el descuento dependiendo de si el cliente es estudiante, egresado o docente.
 */
package com.iudigital.libreria.descuento;

public class DescuentoPorCliente implements ReglaDescuento {

    private final TipoCliente tipo;

    public DescuentoPorCliente(TipoCliente tipo) {
        this.tipo = tipo;
    }

    @Override
    public String nombre() {
        return tipo.getEtiqueta() + ", " + (int) tipo.getPorcentaje() + " por ciento";
    }

    @Override
    public double calcular(double subtotal) {
        return subtotal * tipo.getPorcentaje() / 100;
    }

    @Override
    public String toString() {
        return nombre();
    }
}
