package com.miguel.formulario.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.miguel.formulario.form.RegistroUsuarioForm;
import com.miguel.formulario.mapper.UsuarioMapper;
import com.miguel.formulario.model.Curso;
import com.miguel.formulario.model.Usuario;
import com.miguel.formulario.service.UsuarioService;

@Controller
public class UsuarioController {

    @Autowired
    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @GetMapping("/")
    public String mostrarInicio() {
        return "index";
    }

    @GetMapping("/registro")
    public String mostrarFormulario(Model model) {
        model.addAttribute("usuario", new RegistroUsuarioForm());
        model.addAttribute("listaCursos", usuarioService.obtenerCursos());
        return "registroForm";
    }

    @PostMapping("/registro")
    public String procesarFormulario(@ModelAttribute RegistroUsuarioForm registroForm, Model model) {
        Curso curso=usuarioService.obtenerCursoPorId(registroForm.getCursoId());
        Usuario usuario=UsuarioMapper.toUsuario(registroForm,curso); //NEED EXPLICACION
        usuarioService.guardar(usuario);
        model.addAttribute("usuario", usuario);
        return "registroResultado";
    }

    @GetMapping("/usuarios")
    public String mostrarUsuarios(Model model) {
        List<Usuario> usuarios = usuarioService.obtenerTodos();
            model.addAttribute("usuarios", usuarios);
            return "usuarios";
    }
}
