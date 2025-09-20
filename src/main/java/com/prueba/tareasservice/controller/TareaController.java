package com.prueba.tareasservice.controller;

import com.prueba.tareasservice.domain.Tarea;
import com.prueba.tareasservice.exception.NotFoundException;
import com.prueba.tareasservice.service.TareaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/tareas")
@RequiredArgsConstructor
public class TareaController {

    private final TareaService service;

    @PostMapping
    public ResponseEntity<Tarea> crear(@Valid @RequestBody Tarea t) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.crear(t));
    }

    @GetMapping
    public List<Tarea> listar() { return service.listar(); }

    @GetMapping("/{id}")
    public Tarea obtener(@PathVariable Long id) { return service.obtener(id); }

    @PutMapping("/{id}")
    public Tarea actualizar(@PathVariable Long id, @Valid @RequestBody Tarea t) {
        return service.actualizar(id, t);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(@PathVariable Long id) { service.eliminar(id); }

    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<Map<String,String>> notFound(NotFoundException ex){
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", ex.getMessage()));
    }
}
