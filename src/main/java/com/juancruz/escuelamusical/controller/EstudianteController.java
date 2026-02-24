package com.juancruz.escuelamusical.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.juancruz.escuelamusical.domain.model.Estudiante;
import com.juancruz.escuelamusical.service.EstudianteService;

@RestController
@RequestMapping("/estudiantes")
public class EstudianteController {
    
    private final EstudianteService service;

    public EstudianteController(EstudianteService service) {
        this.service = service;
    }

    @GetMapping
    public List<Estudiante> listar() {
        return service.listar();
    }

    @PostMapping
    public Estudiante crear(@RequestBody Estudiante e) {
        return service.crear(e);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> elminar(@PathVariable Long id){
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Void> actualizar(@PathVariable Long id, @RequestBody Estudiante estudiante){
        service.actualizar(id,estudiante);
        return ResponseEntity.noContent().build();
    }
}
