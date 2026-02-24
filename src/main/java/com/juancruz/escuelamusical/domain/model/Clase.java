package com.juancruz.escuelamusical.domain.model;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.*;

@Entity
@Table(name = "Clases")
public class Clase {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "profesor_id", referencedColumnName = "id")
    private Profesor profesor;
    
    @ManyToMany(mappedBy = "misClases")                     // esta no es la relacion dueña, 
    private Set<Estudiante> estudiantes = new HashSet<>();  // la relacion se guarda en el campo 
                                                            // misClases de la entidad estudiante 
    
    @Column(nullable = false)
    private boolean avanzada;

    @Column(nullable = false, unique = true)
    private LocalDateTime diaHora;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Instrumento inst;


    @Column(nullable = false)
    private Integer capacidad;

    protected Clase(){}

    public Clase(Instrumento inst, boolean avanzada, Integer capacidad, LocalDateTime diaHora, Profesor profesor){
        this.inst = inst;
        this.avanzada = avanzada;
        this.capacidad = capacidad;
        this.diaHora = diaHora;
        this.profesor = profesor;
    }

    public Long getId(){
        return this.id;
    }

    public Profesor getProfesor(){
        return this.profesor;
    }

    public Set<Estudiante> getEstudiantes(){
        return this.estudiantes;
    }

    public LocalDateTime getDiaHora(){
        return this.diaHora;
    }

    public boolean getEsAvanzada(){
        return this.avanzada;
    }

    public Instrumento getInstrumento(){
        return this.inst;
    }

    public Integer getCapacidad(){
        return this.capacidad;
    }

    public boolean tieneCupoDisponible() {
        return estudiantes.size() < capacidad;
    }

    public void agregarEstudiante(Estudiante e) {
        if (!tieneCupoDisponible()) {
            throw new IllegalStateException("Clase sin cupo");
        }
        estudiantes.add(e);
    }

    public void borrarEstudiante(Estudiante e){
        estudiantes.remove(e);
    }

    public void setDiaHora(LocalDateTime diaHora) { 
        this.diaHora = diaHora; 
    }

    public void setInst(Instrumento inst) { 
        this.inst = inst; 
    }

    public void setCapacidad(Integer capacidad) { 
        this.capacidad = capacidad; 
    }

    public void setAvanzada(boolean avanzada) { 
        this.avanzada = avanzada; 
    }

    public void setProfesor(Profesor profesor) { 
        this.profesor = profesor; 
    }

}