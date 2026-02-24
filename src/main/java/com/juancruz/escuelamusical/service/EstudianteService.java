package com.juancruz.escuelamusical.service;

import java.util.List;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.juancruz.escuelamusical.domain.model.Clase;
import com.juancruz.escuelamusical.domain.model.Estudiante;
import com.juancruz.escuelamusical.repository.EstudianteRepository;
import com.juancruz.escuelamusical.repository.UsuarioRepository;

@Service
public class EstudianteService {

    private final UsuarioRepository usuarioRepository;
    private final EstudianteRepository estudianteRepository;

    public EstudianteService(UsuarioRepository usuarioRepository, EstudianteRepository estudianteRepository) {
        this.estudianteRepository = estudianteRepository;
        this.usuarioRepository = usuarioRepository;
    }

    public Estudiante crear(Estudiante estudiante) {
        if (usuarioRepository.existsByNick(estudiante.getNick())){
            throw new IllegalStateException("El nick ya existe");
        }
        return estudianteRepository.save(estudiante);
    }

    public List<Estudiante> listar() {
        return estudianteRepository.findAll();
    }

    public void eliminar(Long id) {
        if (!estudianteRepository.existsById(id)){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,"No existe un estudiante con ese id");
        }
        estudianteRepository.deleteById(id);
    }

    public void actualizar(Long id, Estudiante datos) {
        Estudiante existente = estudianteRepository.findById(id)
            .orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND));

        if (datos.getNick() != null) {
            if (!datos.getNick().equals(existente.getNick()) && usuarioRepository.existsByNick(datos.getNick())){
                throw new IllegalStateException("nick al que desea cambiar ya existe");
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
            if(!datos.getInstr().equals(existente.getInstr())){
                existente.borrarmeTodasClases(); // Ya no toca el instrumento
            }
            existente.setInstr(datos.getInstr());
        }

        if (datos.getAnosExperiencia() != null) {
            existente.setAnosExperiencia(datos.getAnosExperiencia());
        }

        estudianteRepository.save(existente);
    }

}
