/**
 * ConexionSqlite.java
 * En esta clase hice la conexion con SQLite usando JDBC y creo la tabla de ventas si todavia no existe.
 */
package com.iudigital.libreria.persistencia;

import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class ConexionSqlite {

    private static final String DRIVER = "org.sqlite.JDBC";
    private static final String URL = "jdbc:sqlite:libreria.db";

    private static final String CREAR_TABLA = """
            CREATE TABLE IF NOT EXISTS ventas (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                fecha TEXT NOT NULL,
                regla TEXT NOT NULL,
                subtotal REAL NOT NULL,
                descuento REAL NOT NULL,
                total REAL NOT NULL
            )
            """;

    public Connection abrir() throws SQLException {
        return DriverManager.getConnection(URL);
    }

    /** Cuando arranca el programa pruebo la conexion y devuelvo el mensaje para mostrarlo en el JTextArea. */
    public EstadoConexion probar() {
        try {
            Class.forName(DRIVER);
        } catch (ClassNotFoundException e) {
            return new EstadoConexion(false,
                    "ERROR: no se encontro el driver " + DRIVER + "." + System.lineSeparator()
                            + "Agregue el jar de sqlite-jdbc a la carpeta lib y al classpath.");
        }

        // use try-with-resources como pide el documento para que la conexion se cierre sola
        try (Connection conexion = abrir();
             Statement sentencia = conexion.createStatement()) {

            sentencia.execute(CREAR_TABLA);
            DatabaseMetaData meta = conexion.getMetaData();

            return new EstadoConexion(true,
                    "Conectado a " + meta.getDatabaseProductName() + " " + meta.getDatabaseProductVersion()
                            + System.lineSeparator()
                            + "Archivo de datos: libreria.db (tabla ventas lista)");

        } catch (SQLException e) {
            return new EstadoConexion(false,
                    "ERROR de base de datos (SQLException)" + System.lineSeparator()
                            + "Mensaje: " + e.getMessage() + System.lineSeparator()
                            + "Codigo SQL: " + e.getSQLState());
        }
    }
}
