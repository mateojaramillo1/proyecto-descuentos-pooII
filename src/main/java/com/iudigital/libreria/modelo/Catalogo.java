/**
 * Catalogo.java
 * En esta clase arme la lista con los libros que aparecen en el combo de la ventana.
 */
package com.iudigital.libreria.modelo;

import java.util.List;

public class Catalogo {

    private Catalogo() {
    }

    public static List<Producto> productos() {
        return List.of(
                new Libro("Cien anos de soledad", "Gabriel Garcia Marquez", 58000, true),
                new Libro("El amor en los tiempos del colera", "Gabriel Garcia Marquez", 54000, true),
                new Libro("Cronica de una muerte anunciada", "Gabriel Garcia Marquez", 32000, false),
                new Libro("El coronel no tiene quien le escriba", "Gabriel Garcia Marquez", 26000, false),
                new Libro("Narraciones extraordinarias", "Edgar Allan Poe", 48000, true),
                new Libro("El cuervo y otros poemas", "Edgar Allan Poe", 35000, false),
                new Libro("El gato negro y otros relatos", "Edgar Allan Poe", 30000, false),
                new Libro("La caida de la Casa Usher", "Edgar Allan Poe", 42000, true));
    }
}
