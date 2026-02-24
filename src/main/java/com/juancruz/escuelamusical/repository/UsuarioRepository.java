package com.juancruz.escuelamusical.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.juancruz.escuelamusical.domain.model.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    boolean existsByNick(String nick);
}
