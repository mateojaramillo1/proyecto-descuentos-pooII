/**
 * VentaDao.java
 * En esta clase hice las consultas SQL para guardar las ventas en SQLite y consultar el historial.
 */
package com.iudigital.libreria.persistencia;

import com.iudigital.libreria.descuento.ResultadoDescuento;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class VentaDao {

    private static final String INSERTAR =
            "INSERT INTO ventas (fecha, regla, subtotal, descuento, total) VALUES (?, ?, ?, ?, ?)";
    private static final String LISTAR =
            "SELECT id, fecha, regla, subtotal, descuento, total FROM ventas ORDER BY id DESC";
    private static final String AHORRO_TOTAL =
            "SELECT COALESCE(SUM(descuento), 0) FROM ventas";

    private final ConexionSqlite conexion;

    public VentaDao(ConexionSqlite conexion) {
        this.conexion = conexion;
    }

    public int guardar(ResultadoDescuento resultado) throws SQLException {
        String fecha = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));

        try (Connection cn = conexion.abrir();
             PreparedStatement ps = cn.prepareStatement(INSERTAR, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, fecha);
            ps.setString(2, resultado.regla());
            ps.setDouble(3, resultado.subtotal());
            ps.setDouble(4, resultado.descuento());
            ps.setDouble(5, resultado.total());
            ps.executeUpdate();

            try (ResultSet llaves = ps.getGeneratedKeys()) {
                return llaves.next() ? llaves.getInt(1) : 0;
            }
        }
    }

    public List<VentaRegistrada> listar() throws SQLException {
        List<VentaRegistrada> ventas = new ArrayList<>();

        try (Connection cn = conexion.abrir();
             PreparedStatement ps = cn.prepareStatement(LISTAR);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                ventas.add(new VentaRegistrada(
                        rs.getInt("id"),
                        rs.getString("fecha"),
                        rs.getString("regla"),
                        rs.getDouble("subtotal"),
                        rs.getDouble("descuento"),
                        rs.getDouble("total")));
            }
        }
        return ventas;
    }

    public double totalAhorrado() throws SQLException {
        try (Connection cn = conexion.abrir();
             PreparedStatement ps = cn.prepareStatement(AHORRO_TOTAL);
             ResultSet rs = ps.executeQuery()) {

            return rs.next() ? rs.getDouble(1) : 0;
        }
    }
}
