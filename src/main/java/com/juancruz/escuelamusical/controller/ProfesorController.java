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

import com.juancruz.escuelamusical.service.ProfesorService;
import com.juancruz.escuelamusical.domain.model.Profesor;



@RestController
@RequestMapping("/profesores")
public class ProfesorController {
    
    private final ProfesorService service;

    public ProfesorController(ProfesorService service){
        this.service = service;
    }

    @GetMapping
    public List<Profesor> listar() {
        return service.listar();
    }

    @PostMapping
    public Profesor crear(@RequestBody Profesor p) {
        return service.crear(p);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> elminar(@PathVariable Long id){
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Void> actualizar(@PathVariable Long id, @RequestBody Profesor profesor){
        service.actualizar(id,profesor);
        return ResponseEntity.noContent().build();
    }
}
