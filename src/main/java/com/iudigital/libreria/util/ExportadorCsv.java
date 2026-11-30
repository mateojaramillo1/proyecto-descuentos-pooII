/**
 * ExportadorCsv.java
 * Hice esta clase para poder guardar el historial de ventas en un archivo CSV.
 */
package com.iudigital.libreria.util;

import com.iudigital.libreria.persistencia.VentaRegistrada;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Locale;

public class ExportadorCsv {

    public int exportar(List<VentaRegistrada> ventas, Path destino) throws IOException {
        try (BufferedWriter out = Files.newBufferedWriter(destino, StandardCharsets.UTF_8)) {
            out.write("id,fecha,regla,subtotal,descuento,total");
            out.newLine();

            for (VentaRegistrada v : ventas) {
                out.write(v.id() + "," + v.fecha() + ",\"" + v.regla() + "\","
                        + String.format(Locale.US, "%.2f", v.subtotal()) + ","
                        + String.format(Locale.US, "%.2f", v.descuento()) + ","
                        + String.format(Locale.US, "%.2f", v.total()));
                out.newLine();
            }
        }
        return ventas.size();
    }
}
