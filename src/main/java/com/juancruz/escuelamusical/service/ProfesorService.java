package com.juancruz.escuelamusical.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.juancruz.escuelamusical.domain.model.Profesor;
import com.juancruz.escuelamusical.repository.ProfesorRepository;
import com.juancruz.escuelamusical.repository.UsuarioRepository;

@Service
public class ProfesorService {

    private final UsuarioRepository usuarioRepository;
    private final ProfesorRepository profesorRepository;

    public ProfesorService(UsuarioRepository usuarioRepository,
                           ProfesorRepository profesorRepository) {
        this.usuarioRepository = usuarioRepository;
        this.profesorRepository = profesorRepository;
    }

public Profesor crear(Profesor profesor) {
    if (usuarioRepository.existsByNick(profesor.getNick())) {
        throw new ResponseStatusException(
                HttpStatus.CONFLICT,
                "El nick ya existe"
        );
    }
    if (profesor.getHoraEntrada().isAfter(profesor.getHoraSalida())) {
        throw new ResponseStatusException(
                HttpStatus.CONFLICT,
                "La hora de entrada no puede ser posterior a la de salida"
        );
    }

    return profesorRepository.save(profesor);
}

    public List<Profesor> listar(){
        return profesorRepository.findAll();
    }

    public void eliminar(Long id) {
        if (!profesorRepository.existsById(id)){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,"No existe un profesor con ese id");
        }
        profesorRepository.deleteById(id);
    }

    public void actualizar(Long id, Profesor datos) {
        Profesor existente = profesorRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));

        if (datos.getNick() != null) {
            if (!datos.getNick().equals(existente.getNick()) && usuarioRepository.existsByNick(datos.getNick())){
                throw new IllegalStateException("El nick al que desea cambiar ya existe");
            }
            existente.setNick(datos.getNick());
        }

        if (datos.getContrasena() != null) {
            existente.setContrasena(datos.getContrasena());
        }

        if (datos.getNombre() != null) {
            existente.setNombre(datos.getNombre());
        }

        if (datos.getInstr() != null) {
            existente.setInstr(datos.getInstr());
        }

        if (datos.getHoraEntrada() != null) {
            if (datos.getHoraEntrada().isAfter(existente.getHoraSalida())){
            throw new IllegalStateException("La hora de entrada no puede ser posterior a la de salida");
        }
            existente.setHoraEntrada(datos.getHoraEntrada());
        }

        if (datos.getHoraSalida() != null) {
            if (datos.getHoraSalida().isBefore(existente.getHoraEntrada())){
            throw new IllegalStateException("La hora de entrada no puede ser posterior a la de salida");
            }
            existente.setHoraSalida(datos.getHoraSalida());
        }

        profesorRepository.save(existente);
    }
}

