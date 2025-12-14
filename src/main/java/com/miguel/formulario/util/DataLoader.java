package com.miguel.formulario.util;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.miguel.formulario.model.Curso;
import com.miguel.formulario.service.UsuarioService;

@Component
public class DataLoader implements CommandLineRunner {

    private final UsuarioService usuarioService;

    public DataLoader(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @Override
    public void run(String... args) {
        usuarioService.agregarCurso(new Curso(1L, "Primero"));
        usuarioService.agregarCurso(new Curso(2L, "Segundo"));
        usuarioService.agregarCurso(new Curso(3L, "Prácticas"));
    }
}