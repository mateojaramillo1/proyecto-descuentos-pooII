/**
 * CalculoFuncional.java
 * Hice esta interfaz funcional (@FunctionalInterface) para poder aplicar el descuento con una expresion lambda.
 */
package com.iudigital.libreria.descuento;

@FunctionalInterface
public interface CalculoFuncional {

    double descontar(double monto);
}
