package com.tpaop.repository;

import com.tpaop.model.Inscripto;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class InscriptoRepository {

    private static final String ARCHIVO = "inscriptos.txt";

    /**
     * Graba un inscripto al final del archivo inscriptos.txt.
     * Formato: apellido, nombre, teléfono, email, idconcurso
     */
    public void guardar(Inscripto inscripto) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(ARCHIVO, true))) {
            bw.write(inscripto.toString());
            bw.newLine();
        } catch (IOException e) {
            System.err.println("Error al escribir en " + ARCHIVO + ": " + e.getMessage());
            throw new RuntimeException("No se pudo guardar la inscripción", e);
        }
    }
}
