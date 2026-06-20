package com.tpaop;

import com.tpaop.repository.ConcursoRepository;
import com.tpaop.repository.InscriptoRepository;
import com.tpaop.service.InscripcionService;
import com.tpaop.ui.RadioCompetition;

import javax.swing.*;

public class Main {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                try {
                    new Main().start();
                } catch (Exception e) {
                    System.out.println(e);
                }
            }
        });
    }

    private void start() {
        //Instancio los repositorios (puedes usar los de archivo o DB)
        ConcursoRepository concursoRepo = new ConcursoRepository();
        InscriptoRepository inscriptoRepo = new InscriptoRepository();

        //inyecto en el servicio
        InscripcionService service = new InscripcionService(concursoRepo, inscriptoRepo);

        // Pasás el servicio a la UI
        new RadioCompetition(service);
    }

}
