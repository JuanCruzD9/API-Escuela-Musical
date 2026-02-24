package com.juancruz.escuelamusical.domain.model;

import java.util.HashMap;
import java.util.Map;

import jakarta.persistence.*;

@Entity
@Table(name = "Estudiantes")
public class Estudiante extends Usuario {

    @Column(nullable = false)
    private Integer anosExperiencia;

    @ManyToMany
    @MapKey(name = "id")
    @JoinTable(name = "estudiante_clase",
    joinColumns = @JoinColumn(name = "estudiante_id"), 
    inverseJoinColumns = @JoinColumn(name = "clase_id"))
    private Map<Long, Clase> misClases = new HashMap<>();

    protected Estudiante(){}

    public Estudiante(String nick, String contrasena, String nombre, Instrumento instr, Integer anosExperiencia){
        super(nick, contrasena, nombre, instr);
        this.anosExperiencia = anosExperiencia;
    }

    public Integer getAnosExperiencia(){
        return this.anosExperiencia;
    }

    public void setAnosExperiencia(Integer anosExperiencia){
        this.anosExperiencia = anosExperiencia;
    }

    public void anotarmeClase(Clase c){
        this.misClases.put(c.getId(),c);
    }

    public void borrarmeClase(Clase c){
        this.misClases.remove(c.getId());
    }

    public void borrarmeTodasClases(){
        this.misClases.clear();
    }
}
