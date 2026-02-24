package com.juancruz.escuelamusical.domain.model;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.*;

@Entity 
@Inheritance(strategy = InheritanceType.JOINED)
public abstract class Usuario {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String nick;

    @Column(nullable = false)
    private String contrasena;

    @Column(nullable = false)
    private String nombre;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    public Instrumento instr;

    protected Usuario(){}

    public Usuario(String nick, String contrasena, String nombre, Instrumento instr){
        this.nick = nick;
        this.contrasena = contrasena;
        this.nombre = nombre;
        this.instr = instr;
    }

    public Long getId(){
        return this.id;
    }
    public String getNick() {
        return this.nick;
    }

    public String getContrasena() {
        return this.contrasena;
    }

    public String getNombre() {
        return this.nombre;
    }

    public Instrumento getInstr() {
        return this.instr;
    }

    public void setNick(String nick) {
        this.nick = nick;
    }

    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setInstr(Instrumento instr) {
        this.instr = instr;
    }

}
