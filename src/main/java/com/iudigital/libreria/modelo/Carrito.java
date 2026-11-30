/**
 * Carrito.java
 * Aqui guardo en una lista los productos que voy agregando a la compra.
 */
package com.iudigital.libreria.modelo;

import java.util.ArrayList;
import java.util.List;

public class Carrito {

    private final List<Producto> items = new ArrayList<>();

    public void agregar(Producto producto) {
        items.add(producto);
    }

    public boolean quitarUltimo() {
        if (items.isEmpty()) {
            return false;
        }
        items.remove(items.size() - 1);
        return true;
    }

    public void vaciar() {
        items.clear();
    }

    public int cantidad() {
        return items.size();
    }

    public List<Producto> getItems() {
        return List.copyOf(items);
    }

    public double subtotal() {
        return items.stream()
                .mapToDouble(Producto::getPrecio)
                .sum();
    }
}
