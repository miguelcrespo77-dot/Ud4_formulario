package com.miguel.formulario.service;

import java.util.ArrayList;
import java.util.List;

import com.miguel.formulario.form.BuscarUsuarioForm;
import org.springframework.stereotype.Service;

import com.miguel.formulario.model.Curso;
import com.miguel.formulario.model.Usuario;

@Service
public class UsuarioService {

    private final List<Usuario> usuarios = new ArrayList<>();
    private final List<Curso> listaCursos = new ArrayList<>();
    private long nextId = 1;

    public Usuario guardar(Usuario usuario) {
        if (usuario.getId() == null) {
            usuario.setId(nextId++);
            usuarios.add(usuario);
        } else {
            for (Usuario u : usuarios) {
                if (u.getId().equals(usuario.getId())) {
                    u.setNombre(usuario.getNombre());
                    u.setEmail(usuario.getEmail());
                    u.setPassword(usuario.getPassword());
                    u.setFechaNacimiento(usuario.getFechaNacimiento());
                    u.setGenero(usuario.getGenero());
                    u.setEstadoCivil(usuario.getEstadoCivil());
                    u.setCursoId(usuario.getCursoId());
                    u.setCursoNombre(usuario.getCursoNombre());
                    u.setAcepto(usuario.isAcepto());
                    break;
                }
            }
        }
        return usuario;
    }

    public List<Usuario> obtenerTodos() {
        return usuarios;
    }

    public Usuario obtenerPorId(Long id) {
        for (Usuario u : usuarios) {
            if (u.getId().equals(id)) return u;
        }
        return null;
    }

    public List<Curso> obtenerCursos() {
        return listaCursos;
    }

    public Curso obtenerCursoPorId(Long id) {
        for (Curso c : listaCursos) {
            if (c.getId().equals(id)) return c;
        }
        return null;
    }

    public void agregarCurso(Curso curso) {
        listaCursos.add(curso);
    }

    //***** CREAMOS LA LOGICA DEL FILTRO *****//
    public List<Usuario> buscar(BuscarUsuarioForm filtro) {
        List<Usuario> resultados = new ArrayList<>();

        //creamos boolean para detectar filtros vacios
        boolean sinNombre = filtro.getNombre() == null || filtro.getNombre().isBlank();
        boolean sinCurso = filtro.getCursoId() == null;
        boolean sinEmail = filtro.getEmail() == null || filtro.getEmail().isBlank();

        if (sinNombre && sinCurso && sinEmail) {
            return obtenerTodos();
        }

        List<Usuario> todos = obtenerTodos();
        for (Usuario usuario : todos) {
            boolean coincideNombre = true;
            boolean coincideCurso = true;
            boolean coincideEmail = true;

            if (!sinNombre) {
                coincideNombre = usuario.getNombre().toLowerCase().contains(filtro.getNombre().toLowerCase());
            }
            if (!sinEmail) {
                coincideEmail = usuario.getEmail().toLowerCase().contains(filtro.getEmail().toLowerCase());
            }
            if (!sinCurso) {
                coincideCurso = usuario.getCursoId() != null && usuario.getCursoId().equals(filtro.getCursoId());
            }
            if (coincideNombre && coincideCurso && coincideEmail) {
                resultados.add(usuario);
            }
        }
        return resultados;
    }
}
