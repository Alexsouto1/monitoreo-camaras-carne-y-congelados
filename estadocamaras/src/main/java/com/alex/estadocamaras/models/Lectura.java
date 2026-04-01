package com.alex.estadocamaras.models;

import com.fasterxml.jackson.annotation.JsonFormat; // ¡Faltaba esta importación!
import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Table(name = "lecturas")
@Data
public class Lectura {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nombreCamara;

    @Column(nullable = false)
    private Double temperatura;

    @Column(nullable = false)
    private Double humedad;

    // Formato europeo para que React lo lea fácil
    @JsonFormat(pattern = "dd/MM/yyyy HH:mm:ss")
    @Column(name = "fecha_registro", updatable = false)
    private LocalDateTime fechaRegistro;

    // Se ejecuta justo antes de guardar en la DB
    @PrePersist
    protected void onCreate() {
        if (this.fechaRegistro == null) {
            this.fechaRegistro = LocalDateTime.now();
        }
    }
}