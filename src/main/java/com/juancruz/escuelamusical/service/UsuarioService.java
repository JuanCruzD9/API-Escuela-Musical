package com.juancruz.escuelamusical.service;

import org.springframework.stereotype.Service;

import com.juancruz.escuelamusical.repository.UsuarioRepository;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }
}
