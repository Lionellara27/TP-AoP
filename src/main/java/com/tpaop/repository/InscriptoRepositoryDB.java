package com.tpaop.repository;

import com.tpaop.model.Inscripto;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

/**
 * Versión del repositorio de inscriptos usando base de datos relacional.
 *
 * Tabla necesaria:
 *
 * CREATE TABLE inscriptos (
 *     id          INT PRIMARY KEY AUTO_INCREMENT,
 *     apellido    VARCHAR(100) NOT NULL,
 *     nombre      VARCHAR(100) NOT NULL,
 *     telefono    VARCHAR(20)  NOT NULL,
 *     email       VARCHAR(150) NOT NULL,
 *     id_concurso INT NOT NULL,
 *     FOREIGN KEY (id_concurso) REFERENCES concursos(id)
 * );
 */
public class InscriptoRepositoryDB {

    private final Connection connection;

    public InscriptoRepositoryDB(Connection connection) {
        this.connection = connection;
    }

    /**
     * Inserta un inscripto en la base de datos.
     */
    public void guardar(Inscripto inscripto) {
        String sql = "INSERT INTO inscriptos (apellido, nombre, telefono, email, id_concurso) " +
                     "VALUES (?, ?, ?, ?, ?)";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, inscripto.getApellido());
            ps.setString(2, inscripto.getNombre());
            ps.setString(3, inscripto.getTelefono());
            ps.setString(4, inscripto.getEmail());
            ps.setInt(5, inscripto.getIdConcurso());
            ps.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Error al guardar inscripto: " + e.getMessage());
            throw new RuntimeException("Error de base de datos", e);
        }
    }
}
