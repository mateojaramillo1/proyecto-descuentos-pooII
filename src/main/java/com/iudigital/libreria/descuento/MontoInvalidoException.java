/**
 * MontoInvalidoException.java
 * Cree esta excepcion propia para validar cuando escriben mal el monto en la caja de texto.
 */
package com.iudigital.libreria.descuento;

public class MontoInvalidoException extends Exception {

    private static final long serialVersionUID = 1L;

    public MontoInvalidoException(String mensaje) {
        super(mensaje);
    }
}
