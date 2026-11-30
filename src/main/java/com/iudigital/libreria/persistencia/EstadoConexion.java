/**
 * EstadoConexion.java
 * Cree este record para guardar si la base de datos conecto bien y el mensaje que voy a mostrar.
 */
package com.iudigital.libreria.persistencia;

public record EstadoConexion(boolean conectada, String mensaje) {
}
