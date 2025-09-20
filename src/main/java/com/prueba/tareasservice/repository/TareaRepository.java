package com.prueba.tareasservice.repository;

import com.prueba.tareasservice.domain.Tarea;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TareaRepository extends JpaRepository<Tarea, Long> { }
