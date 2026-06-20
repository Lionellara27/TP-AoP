package com.tpaop.service;

import com.tpaop.model.Concurso;
import com.tpaop.model.Inscripto;
import com.tpaop.repository.ConcursoRepository;
import com.tpaop.repository.InscriptoRepository;

import java.util.List;

/**
 * Capa de servicio: contiene la lógica de negocio.
 * La UI solo habla con esta clase; no conoce los repositorios directamente.
 */
public class InscripcionService {

    private final ConcursoRepository concursoRepo;
    private final InscriptoRepository inscriptoRepo;

    public InscripcionService() {
        this.concursoRepo = new ConcursoRepository();
        this.inscriptoRepo = new InscriptoRepository();
    }

    public InscripcionService(ConcursoRepository concursoRepo, InscriptoRepository inscriptoRepo) {
        this.concursoRepo = concursoRepo;
        this.inscriptoRepo = inscriptoRepo;
    }

    /**
     * Retorna los concursos con inscripción abierta.
     */
    public List<Concurso> obtenerConcursosAbiertos() {
        return concursoRepo.obtenerConcursosAbiertos();
    }

    /**
     * Crea y guarda una nueva inscripción.
     */
    public void inscribir(String apellido, String nombre, String telefono,
                          String email, int idConcurso) {
        Inscripto inscripto = new Inscripto(apellido, nombre, telefono, email, idConcurso);
        inscriptoRepo.guardar(inscripto);
    }
}
