package com.juancruz.escuelamusical.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.juancruz.escuelamusical.domain.model.Estudiante;

public interface EstudianteRepository
        extends JpaRepository<Estudiante, Long> {

    boolean existsByNick(String nick);
}
