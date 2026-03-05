package com.rodrigo.first.services;

import com.rodrigo.first.models.Tarea;
import com.rodrigo.first.repositories.TareaRepository;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class TareaService {
    private final TareaRepository tareaRepository;

    public TareaService(TareaRepository tareaRepository) {
        this.tareaRepository = tareaRepository;
    }

    public List<Tarea> listarTareas() {
        return tareaRepository.findAll();
    }

    public Optional<Tarea> obtenerTarea(String id) {
        return tareaRepository.findById(id);
    }

    public Tarea crearTarea(Tarea tarea) {
        tarea.setFechaCreacion(LocalDateTime.now());
        tarea.setCompletada(false);
        Tarea guardada = tareaRepository.save(tarea);
        procesarTareaAsync(guardada);
        return guardada;
    }

    public void eliminarTarea(String id) {
        tareaRepository.deleteById(id);
    }

    @Async
    public void procesarTareaAsync(Tarea tarea) {
        try {
            Thread.sleep(5000);
            tarea.setCompletada(true);
            tarea.setFechaCompletada(LocalDateTime.now());
            tareaRepository.save(tarea);
            System.out.println("Tarea completada: " + tarea.getNombre());
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}