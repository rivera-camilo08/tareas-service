package com.prueba.tareasservice.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.Instant;
import java.time.LocalDate;

@Entity
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor @Builder
public class Tarea {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Size(max = 120)
    private String titulo;

    @Size(max = 1000)
    private String descripcion;

    private LocalDate vencimiento;

    @Enumerated(EnumType.STRING)
    private Prioridad prioridad = Prioridad.MEDIUM;

    @Enumerated(EnumType.STRING)
    private Estado estado = Estado.PENDIENTE;

    @CreationTimestamp
    private Instant createdAt;

    @UpdateTimestamp
    private Instant updatedAt;

    public enum Prioridad { LOW, MEDIUM, HIGH }
    public enum Estado { PENDIENTE, EN_PROGRESO, HECHA }
}
