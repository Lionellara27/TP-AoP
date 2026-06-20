package com.tpaop.repository;

import com.tpaop.model.Concurso;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Versión del repositorio de concursos usando base de datos relacional.
 *
 * Tabla necesaria:
 *
 * CREATE TABLE concursos (
 *     id                    INT PRIMARY KEY AUTO_INCREMENT,
 *     nombre                VARCHAR(200) NOT NULL,
 *     fecha_inicio_inscripcion DATE NOT NULL,
 *     fecha_fin_inscripcion    DATE NOT NULL
 * );
 */
public class ConcursoRepositoryDB {

    private final Connection connection;

    public ConcursoRepositoryDB(Connection connection) {
        this.connection = connection;
    }

    /**
     * Retorna concursos cuya inscripción está abierta (fecha actual entre inicio y fin).
     */
    public List<Concurso> obtenerConcursosAbiertos() {
        List<Concurso> concursos = new ArrayList<>();
        String sql = "SELECT id, nombre, fecha_inicio_inscripcion, fecha_fin_inscripcion " +
                     "FROM concursos " +
                     "WHERE CURRENT_DATE BETWEEN fecha_inicio_inscripcion AND fecha_fin_inscripcion";

        try (PreparedStatement ps = connection.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                int id = rs.getInt("id");
                String nombre = rs.getString("nombre");
                LocalDate fechaInicio = rs.getDate("fecha_inicio_inscripcion").toLocalDate();
                LocalDate fechaFin = rs.getDate("fecha_fin_inscripcion").toLocalDate();
                concursos.add(new Concurso(id, nombre, fechaInicio, fechaFin));
            }

        } catch (SQLException e) {
            System.err.println("Error al consultar concursos: " + e.getMessage());
            throw new RuntimeException("Error de base de datos", e);
        }

        return concursos;
    }
}
