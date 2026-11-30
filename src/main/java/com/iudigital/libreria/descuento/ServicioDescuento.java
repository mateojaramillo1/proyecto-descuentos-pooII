/**
 * ServicioDescuento.java
 * En esta clase separe toda la logica del calculo para no mezclarla con la ventana (bajo acoplamiento).
 */
package com.iudigital.libreria.descuento;

public class ServicioDescuento {

    public double interpretarMonto(String texto) throws MontoInvalidoException {
        if (texto == null || texto.isBlank()) {
            throw new MontoInvalidoException("Escriba el monto de la compra.");
        }

        double monto;
        try {
            monto = Double.parseDouble(texto.trim().replace(",", "."));
        } catch (NumberFormatException e) {
            throw new MontoInvalidoException("El monto \"" + texto.trim() + "\" no es un numero valido.");
        }

        if (monto < 0) {
            throw new MontoInvalidoException("El monto no puede ser negativo.");
        }
        return monto;
    }

    public ResultadoDescuento aplicar(double subtotal, ReglaDescuento regla) {
        return ResultadoDescuento.de(subtotal, regla);
    }
}
