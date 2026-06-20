package com.tpaop.repository;

import com.tpaop.model.Concurso;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class ConcursoRepository {

    private static final String ARCHIVO = "concursos.txt";
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy/MM/dd");

    /**
     * Lee el archivo concursos.txt y retorna solo los concursos con inscripción abierta.
     */
    public List<Concurso> obtenerConcursosAbiertos() {
        List<Concurso> concursos = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(ARCHIVO))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                linea = linea.trim();
                // Ignorar líneas vacías o encabezado
                if (linea.isEmpty() || linea.startsWith("idconcurso")) continue;

                String[] partes = linea.split(",");
                if (partes.length < 4) continue;

                int id = Integer.parseInt(partes[0].trim());
                String nombre = partes[1].trim();
                LocalDate fechaInicio = LocalDate.parse(partes[2].trim(), FORMATTER);
                LocalDate fechaFin = LocalDate.parse(partes[3].trim(), FORMATTER);

                Concurso concurso = new Concurso(id, nombre, fechaInicio, fechaFin);

                if (concurso.inscripcionAbierta()) {
                    concursos.add(concurso);
                }
            }
        } catch (IOException e) {
            System.err.println("Error al leer " + ARCHIVO + ": " + e.getMessage());
        }

        return concursos;
    }
}
