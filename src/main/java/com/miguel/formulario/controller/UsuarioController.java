package com.miguel.formulario.controller;

import java.util.List;

import com.miguel.formulario.form.BuscarUsuarioForm;
import com.miguel.formulario.service.FileStorageService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import com.miguel.formulario.form.RegistroUsuarioForm;
import com.miguel.formulario.mapper.UsuarioMapper;
import com.miguel.formulario.model.Curso;
import com.miguel.formulario.model.Usuario;
import com.miguel.formulario.service.UsuarioService;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class UsuarioController {

    @Autowired
    private final UsuarioService usuarioService;
    private final FileStorageService fileStorageService; //AGREGAMOS PARA SERVICIO DE ARCHIVOS

    public UsuarioController(UsuarioService usuarioService, FileStorageService fileStorageService) {
        this.usuarioService = usuarioService;
        this.fileStorageService = fileStorageService;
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
                                     BindingResult bindingResult, @RequestParam("foto") MultipartFile foto,
                                     Model model, RedirectAttributes redirectAttributes) {
        //COMPROBAMOS SI HAY ERRORES DE VALIDACION
        if (bindingResult.hasErrors()) {
            model.addAttribute("listaCursos", usuarioService.obtenerCursos());
            return "registroForm";
        }

        Curso curso=usuarioService.obtenerCursoPorId(registroForm.getCursoId());
        Usuario usuario=UsuarioMapper.toUsuario(registroForm,curso); //NEED EXPLICACION

        if (!foto.isEmpty()) {
            String nombreGuardado = fileStorageService.store(foto);
            usuario.setFotoNombre(nombreGuardado);
        }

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
        form.setFoto(usuarioExistente.getFoto());
        form.setFotoNombre(usuarioExistente.getFotoNombre());
        model.addAttribute("usuario", form);
        model.addAttribute("listaCursos", usuarioService.obtenerCursos());
        return "registroForm";
    }

    @GetMapping("/usuarios/buscar")
    public String buscarUsuarios(@ModelAttribute("filtro")BuscarUsuarioForm filtro, Model model){
        //el objeto filtro se rellena automaticamente con los parametros GET de la URL
        List<Usuario> resultados = usuarioService.buscar(filtro);
        //cargamos los resultados
        model.addAttribute("resultados", resultados);
        model.addAttribute("listaCursos", usuarioService.obtenerCursos());
        return "buscarUsuarios";
    }

    //AÑADIMOS ESTE METODO PARA QUE NO NOS DE ERROR AL INTENTAR CARGAR EL FILTRO CONTINUAMENTE
    @ModelAttribute("filtro")
    public BuscarUsuarioForm cargarFiltroBucar() {
        return new BuscarUsuarioForm();
    }

    @GetMapping("/files/{filename:.+}")
    @ResponseBody
    public ResponseEntity<Resource> serveFile(@PathVariable String filename) {
        Resource file = fileStorageService.loadAsResource(filename);
        return ResponseEntity.ok().body(file);
    }
}
