package com.juancruz.escuelamusical.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.juancruz.escuelamusical.domain.model.Clase;
import com.juancruz.escuelamusical.service.ClaseService;

@RestController
@RequestMapping("/clases")
public class ClaseController {

    private final ClaseService service;

    public ClaseController(ClaseService service) {
        this.service = service;
    }

    @GetMapping
    public List<Clase> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public Clase obtener(@PathVariable Long id) {
        return service.obtener(id);
    }

    @PostMapping
    public Clase crear(@RequestBody Clase c) {
        return service.crear(c);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Void> actualizar(@PathVariable Long id,
                                           @RequestBody Clase datos) {
        service.actualizar(id, datos);
        return ResponseEntity.noContent().build();
    }

    // Inscribir estudiante en clase
    @PostMapping("/{claseId}/inscribir/{estudianteId}")
    public ResponseEntity<Void> inscribir(@PathVariable Long claseId,@PathVariable Long estudianteId) {
        service.inscribir(claseId, estudianteId);
        return ResponseEntity.ok().build();
    }

    // Cancelar inscripcion
    @DeleteMapping("/{claseId}/desinscribir/{estudianteId}")
    public ResponseEntity<Void> desinscribir(@PathVariable Long claseId,@PathVariable Long estudianteId) {
        service.desinscribir(claseId, estudianteId);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/consultarClasesEstudiante/{estudianteId}")
    public List<Clase> misClasesEst(@PathVariable Long estudianteId) {
        return service.listarClasesEstudiante(estudianteId);
    }

    @GetMapping("/consultarClasesProfesor/{profesorId}")
    public List<Clase> misClasesProf(@PathVariable Long profesorId) {
        return service.listarClasesProfesor(profesorId);
    }

}
