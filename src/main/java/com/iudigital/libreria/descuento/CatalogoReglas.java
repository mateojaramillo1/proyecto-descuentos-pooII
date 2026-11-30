/**
 * CatalogoReglas.java
 * Aqui puse todas las promociones disponibles. Si quiero meter otra regla nueva
 * solo la agrego a esta lista sin tener que tocar la ventana ni el servicio.
 */
package com.iudigital.libreria.descuento;

import java.util.List;

public class CatalogoReglas {

    private CatalogoReglas() {
    }

    public static List<ReglaDescuento> vigentes() {
        return List.of(
                new DescuentoPorcentaje("Sin descuento", 0),

                // Aqui implemente la expresion lambda: si la compra pasa de 100.000 le aplico el 15% de descuento
                new DescuentoFuncional("Compra mayor a 100.000, 15 por ciento",
                        monto -> monto > 100_000 ? monto * 0.15 : 0),

                new DescuentoPorCliente(TipoCliente.EGRESADO),
                new DescuentoPorCliente(TipoCliente.ESTUDIANTE),
                new DescuentoPorCliente(TipoCliente.DOCENTE),

                new BonoFijo("Bono de 8.000 desde 60.000", 8_000, 60_000),

                new DescuentoPorcentaje("Dia del libro, 20 por ciento", 20));
    }
}
