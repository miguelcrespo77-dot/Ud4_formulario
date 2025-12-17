package com.miguel.formulario.controller;

import java.util.List;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.miguel.formulario.form.RegistroUsuarioForm;
import com.miguel.formulario.mapper.UsuarioMapper;
import com.miguel.formulario.model.Curso;
import com.miguel.formulario.model.Usuario;
import com.miguel.formulario.service.UsuarioService;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import javax.naming.Binding;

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
    public String procesarFormulario(@Valid @ModelAttribute("usuario") RegistroUsuarioForm registroForm,
                                     BindingResult bindingResult, Model model,
                                     RedirectAttributes redirectAttributes) {
        //COMPROBAMOS SI HAY ERRORES DE VALIDACION
        if (bindingResult.hasErrors()) {
            model.addAttribute("listaCursos", usuarioService.obtenerCursos());
            return "registroForm";
        }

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

    //***** MOSTRAMOS EL FORMULARIO DE EDICION DE UN USUARIO EXISTENTE *****
    @GetMapping("/editar/{id}")
    public String mostrarFormularioEdicion(@PathVariable Long id, Model model) {
        Usuario usuarioExistente = usuarioService.obtenerPorId(id);
        System.out.println(usuarioExistente.toString());
        if (usuarioExistente == null) {
            return "redirect:/usuarios";
        }
        //convertimos la entidad en un formulario con los datos del usuario
        RegistroUsuarioForm form = new RegistroUsuarioForm();
        form.setId(usuarioExistente.getId());
        form.setNombre(usuarioExistente.getNombre());
        form.setEmail(usuarioExistente.getEmail());
        form.setPassword(usuarioExistente.getPassword());
        form.setFechaNacimiento(usuarioExistente.getFechaNacimiento());
        form.setGenero(usuarioExistente.getGenero());
        form.setEstadoCivil(usuarioExistente.getEstadoCivil());
        form.setCursoId(usuarioExistente.getCursoId());
        form.setAcepto(usuarioExistente.isAcepto());
        model.addAttribute("usuario", form);
        model.addAttribute("listaCursos", usuarioService.obtenerCursos());
        return "registroForm";
    }
}
