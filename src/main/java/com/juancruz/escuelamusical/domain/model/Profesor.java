package com.juancruz.escuelamusical.domain.model;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.HashMap;
import java.util.Map;

import jakarta.persistence.*;

@Entity
@Table(name = "Profesores")
public class Profesor extends Usuario {

    
    @Column(nullable = false)
    LocalTime horaEntrada;

    @Column(nullable = false)
    LocalTime horaSalida;

    @OneToMany(mappedBy = "profesor")
    @MapKey(name = "id")
    private Map<Integer,Clase> clases = new HashMap<>();

    protected Profesor(){};

    public Profesor(String nick, String contrasena, String nombre, Instrumento instr, LocalTime horaEntrada, LocalTime horaSalida){
        super(nick, contrasena, nombre, instr);
        this.horaEntrada = horaEntrada;
        this.horaSalida = horaSalida;
    }

    public LocalTime getHoraEntrada(){
        return this.horaEntrada;
    }

    public LocalTime getHoraSalida(){
        return this.horaSalida;
    }

    public void setHoraEntrada(LocalTime horaEntrada) {
        this.horaEntrada = horaEntrada;
    }

    public void setHoraSalida(LocalTime horaSalida) {
        this.horaSalida = horaSalida;
    }

    public boolean estaTrabajando(LocalDateTime DiaHora){
        LocalTime hora = DiaHora.toLocalTime();
        return (hora.isAfter(horaEntrada) && hora.isBefore(horaSalida));
    }

    public void agregarClase(Clase c){
        clases.put(c.getId().intValue(),c);
    }

    public void borrarClase(Clase c){
        clases.remove(c.getId().intValue(),c);
    }

}
