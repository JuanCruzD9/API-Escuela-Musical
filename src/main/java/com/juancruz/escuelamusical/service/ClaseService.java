package com.juancruz.escuelamusical.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.juancruz.escuelamusical.domain.model.Clase;
import com.juancruz.escuelamusical.domain.model.Estudiante;
import com.juancruz.escuelamusical.domain.model.Profesor;
import com.juancruz.escuelamusical.repository.ClaseRepository;
import com.juancruz.escuelamusical.repository.EstudianteRepository;
import com.juancruz.escuelamusical.repository.ProfesorRepository;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class ClaseService {

    private final ClaseRepository claseRepository;
    private final ProfesorRepository profesorRepository;
    private final EstudianteRepository estudianteRepository;

    public ClaseService(ClaseRepository claseRepository, ProfesorRepository profesorRepository, EstudianteRepository estudianteRepository) {
        this.profesorRepository = profesorRepository;
        this.claseRepository = claseRepository;
        this.estudianteRepository = estudianteRepository;
    }

    public List<Clase> listar() {
        return claseRepository.findAll();
    }

    public Clase obtener(Long id) {
        return claseRepository.getReferenceById(id);
    }

    public Clase crear(Clase c) {
        Profesor profesor = profesorRepository.findById(c.getProfesor().getId()).orElseThrow(() ->
            new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "Profesor no encontrado"
        )
    );
        if (!profesor.estaTrabajando(c.getDiaHora())){
            throw new ResponseStatusException(HttpStatus.CONFLICT, "El profesor no esta trabajando a esa hora");
        }

        LocalDateTime inicio = c.getDiaHora();

        // Debe comenzar en hora exacta
        if (inicio.getMinute() != 0 || inicio.getSecond() != 0 || inicio.getNano() != 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"La clase debe comenzar en hora exacta");
        }     
        if (claseRepository.existsByDiaHora(c.getDiaHora())){ 
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Ya existe una clase en ese horario"); }
        if (c.getCapacidad() < 0){
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Ingrese un cupo valido");
        }
        if (!profesor.getInstr().equals(c.getInstrumento())){
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Un profesor solo puede dar clases de su instrumento");
        }
        return claseRepository.save(c);
    }

    public void eliminar(Long id) {
        if (!claseRepository.existsById(id)){
            throw new ResponseStatusException(HttpStatus.CONFLICT, "No existe una clase con ese id");
        }
        Clase c = claseRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        for (Estudiante e : c.getEstudiantes()){
            e.borrarmeClase(c);
        }
        c.getProfesor().borrarClase(c);

        claseRepository.deleteById(id);
        return;
    }

    public void actualizar(Long id, Clase datos) {

        Clase existente = claseRepository.findById(id)
            .orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND));

        if (datos.getDiaHora() != null) {
            if (!datos.getDiaHora().equals(existente.getDiaHora()) && claseRepository.existsByDiaHora(datos.getDiaHora())) {
                throw new ResponseStatusException(HttpStatus.CONFLICT, "Ya existe una clase en ese horario"
                );
            }
            existente.setDiaHora(datos.getDiaHora());
        }



        if(datos.getEsAvanzada()== true || datos.getEsAvanzada()==false) {
            if (existente.getEstudiantes().size() == 0){ // Solo podemos cambiar el nivel requerido cuando no se anoto nadie.
                existente.setAvanzada(datos.getEsAvanzada());
            }
        }
        if (datos.getCapacidad() != null) {
            if (datos.getCapacidad() < existente.getEstudiantes().size()) {
                throw new IllegalStateException(
                    "La capacidad no puede ser menor a los estudiantes inscriptos"
                );
            }
            existente.setCapacidad(datos.getCapacidad());
        }

        if (datos.getProfesor() != null) {

            Profesor profesorNuevo = profesorRepository.findById(datos.getProfesor().getId()
            ).orElseThrow(() ->
                    new ResponseStatusException(HttpStatus.NOT_FOUND,
                            "Profesor no encontrado")
            );
            if (!profesorNuevo.getInstr().equals(existente.getInstrumento())){
                throw new IllegalStateException("El nuevo profesor debe tener el instrumwnto de la clase");
            }
            if ((datos.getDiaHora() != null && !profesorNuevo.estaTrabajando(datos.getDiaHora())) || (datos.getDiaHora() == null && !profesorNuevo.estaTrabajando(existente.getDiaHora()))){
                throw new IllegalStateException("El profesor no esta trabajando a esa hora");
            }
            profesorNuevo.agregarClase(existente);
            existente.getProfesor().borrarClase(existente);
            existente.setProfesor(profesorNuevo);

        }

    claseRepository.save(existente);
}


    public void inscribir(Long claseId, Long estudianteId) {
        Clase clase = claseRepository.findById(claseId)
            .orElseThrow(() ->
            new ResponseStatusException(HttpStatus.NOT_FOUND, "Clase no encontrada")
        );

        Estudiante estudiante = estudianteRepository.findById(estudianteId)
            .orElseThrow(() ->
            new ResponseStatusException(HttpStatus.NOT_FOUND, "Estudiante no encontrado")
         );

        if (estudiante.getAnosExperiencia() < 3 && clase.getEsAvanzada()){
            throw new IllegalStateException("La clase es para avanzados");
        }
        if (!estudiante.getInstr().equals(clase.getInstrumento())){
            throw new IllegalStateException("El instrumento del estudiante no coincide con el de la clase");
        }
        if(!clase.tieneCupoDisponible()){
            throw new IllegalStateException("La clase no tiene cupos disponibles");
        }
        clase.agregarEstudiante(estudiante);
        estudiante.anotarmeClase(clase);

        estudianteRepository.save(estudiante);
    }

    public void desinscribir(Long claseId, Long estudianteId) {
        Clase clase = claseRepository.findById(claseId)
            .orElseThrow(() ->
            new ResponseStatusException(HttpStatus.NOT_FOUND, "Clase no encontrada")
        );

        Estudiante estudiante = estudianteRepository.findById(estudianteId)
            .orElseThrow(() ->
            new ResponseStatusException(HttpStatus.NOT_FOUND, "Estudiante no encontrado")
        );
        clase.borrarEstudiante(estudiante);
        estudiante.borrarmeClase(clase);

        estudianteRepository.save(estudiante);
    }

    public List<Clase> listarClasesEstudiante(Long estudianteId) {
        Estudiante e = estudianteRepository.findById(estudianteId)
            .orElseThrow(() ->
            new ResponseStatusException(HttpStatus.NOT_FOUND, "Estudiante no encontrado"));
        List<Clase> misClases = new ArrayList<>();
        for (Clase c : claseRepository.findAll()){
            if (c.getEstudiantes().contains(e)){
                misClases.add(c);
            }
        }
        return misClases;
    }

    public List<Clase> listarClasesProfesor(Long profesorId) {
        Profesor p = profesorRepository.findById(profesorId
            ).orElseThrow(() ->
                    new ResponseStatusException(HttpStatus.NOT_FOUND,
                            "Profesor no encontrado"));
        List<Clase> misClases = new ArrayList<>();
        for (Clase c : claseRepository.findAll()){
            if (c.getProfesor().equals(p)){
                misClases.add(c);
            }
        }
        return misClases;
    }
}
