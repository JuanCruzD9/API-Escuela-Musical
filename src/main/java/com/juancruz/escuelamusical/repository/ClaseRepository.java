package com.juancruz.escuelamusical.repository;

import java.time.LocalDateTime;

import org.springframework.data.jpa.repository.JpaRepository;

import com.juancruz.escuelamusical.domain.model.Clase;

public interface ClaseRepository
        extends JpaRepository<Clase, Long> {

    boolean existsByDiaHora(LocalDateTime diaHora);
}

