package com.miguel.formulario.mapper;

import com.miguel.formulario.form.RegistroUsuarioForm;
import com.miguel.formulario.model.Curso;
import com.miguel.formulario.model.Usuario;

public class UsuarioMapper {
    public static Usuario toUsuario(RegistroUsuarioForm form, Curso curso) {
        Usuario usuario = new Usuario();

        usuario.setId(form.getId());
        usuario.setNombre(form.getNombre());
        usuario.setEmail(form.getEmail());
        usuario.setPassword(form.getPassword());
        usuario.setFechaNacimiento(form.getFechaNacimiento());
        usuario.setGenero(form.getGenero());
        usuario.setEstadoCivil(form.getEstadoCivil());
        usuario.setCursoId(form.getCursoId());
        usuario.setCursoNombre(curso != null ? curso.getNombre() : "No asignado");
        usuario.setAcepto(form.isAcepto());
        usuario.setFotoNombre(
                form.getFoto() != null && !form.getFoto().getOriginalFilename().isEmpty()
                ? form.getFoto().getOriginalFilename() : null
        );

        return usuario;
    }
}
