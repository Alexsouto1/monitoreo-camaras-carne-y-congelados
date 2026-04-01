package com.alex.estadocamaras.controllers;

import com.alex.estadocamaras.models.Lectura;
import com.alex.estadocamaras.services.LecturaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity; // ¡ESTA ES LA LÍNEA QUE FALTABA!
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/lecturas")

public class LecturaController {

    @Autowired
    private LecturaService service;

    // Endpoint para ver todas las lecturas
    @GetMapping
    public List<Lectura> listar() {
        return service.obtenerTodas();
    }

    // Endpoint para recibir datos (Automáticos o Manuales)
    @PostMapping
    public ResponseEntity<Lectura> guardar(@RequestBody Lectura lectura) {
        // ResponseEntity ayuda a devolver códigos HTTP correctos (como el 200 OK)
        return ResponseEntity.ok(service.registrar(lectura));
    }
}