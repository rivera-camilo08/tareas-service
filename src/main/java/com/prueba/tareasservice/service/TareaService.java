package com.prueba.tareasservice.service;

import com.prueba.tareasservice.domain.Tarea;
import com.prueba.tareasservice.exception.NotFoundException;
import com.prueba.tareasservice.repository.TareaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TareaService {

    private final TareaRepository repo;

    public Tarea crear(Tarea t) { return repo.save(t); }

    public List<Tarea> listar() { return repo.findAll(); }

    public Tarea obtener(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new NotFoundException("No existe tarea " + id));
    }

    public Tarea actualizar(Long id, Tarea t) {
        Tarea actual = obtener(id);
        actual.setTitulo(t.getTitulo());
        actual.setDescripcion(t.getDescripcion());
        actual.setVencimiento(t.getVencimiento());
        actual.setPrioridad(t.getPrioridad());
        actual.setEstado(t.getEstado());
        return repo.save(actual);
    }

    public void eliminar(Long id) {
        Tarea actual = obtener(id);
        repo.delete(actual);
    }
}
