package com.juancruz.escuelamusical.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.juancruz.escuelamusical.domain.model.Profesor;

public interface ProfesorRepository
        extends JpaRepository<Profesor, Long> {

    boolean existsByNick(String nick);
}
