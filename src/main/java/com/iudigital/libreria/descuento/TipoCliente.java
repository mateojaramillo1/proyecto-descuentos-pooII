/**
 * TipoCliente.java
 * Hice este enum para definir los tipos de clientes y el porcentaje que tiene cada uno.
 */
package com.iudigital.libreria.descuento;

public enum TipoCliente {
    GENERAL("Cliente general", 0),
    EGRESADO("Egresado", 8),
    ESTUDIANTE("Estudiante con carnet", 10),
    DOCENTE("Docente", 15);

    private final String etiqueta;
    private final double porcentaje;

    TipoCliente(String etiqueta, double porcentaje) {
        this.etiqueta = etiqueta;
        this.porcentaje = porcentaje;
    }

    public String getEtiqueta() {
        return etiqueta;
    }

    public double getPorcentaje() {
        return porcentaje;
    }
}
