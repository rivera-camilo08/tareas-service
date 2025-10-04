package com.prueba.tareasservice.service;

import com.prueba.tareasservice.domain.Tarea;
import com.prueba.tareasservice.exception.NotFoundException;
import com.prueba.tareasservice.repository.TareaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class TareaService {

    private final TareaRepository repo;

    @Transactional
    public Tarea crear(Tarea t) {
        t.setId(null); // asegura creación
        return repo.save(t);
    }

    public List<Tarea> listar() {
        return repo.findAll();
    }

    public Page<Tarea> listar(Pageable pageable) {
        return repo.findAll(pageable);
    }

    public Tarea obtener(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new NotFoundException("No existe tarea " + id));
    }

    @Transactional
    public Tarea actualizar(Long id, Tarea t) {
        Tarea actual = obtener(id);
        actual.setTitulo(t.getTitulo());
        actual.setDescripcion(t.getDescripcion());
        actual.setVencimiento(t.getVencimiento());
        actual.setPrioridad(t.getPrioridad());
        actual.setEstado(t.getEstado());
        return repo.save(actual);
    }

    @Transactional
    public void eliminar(Long id) {
        if (!repo.existsById(id)) {
            throw new NotFoundException("No existe tarea " + id);
        }
        repo.deleteById(id);
    }
}
