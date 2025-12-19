package com.miguel.formulario.form;

import jakarta.validation.constraints.*;

import java.time.LocalDate;

import com.miguel.formulario.model.EstadoCivil;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.multipart.MultipartFile;

public class RegistroUsuarioForm {
    private Long id;
    @NotBlank(message="El nombre es obligatorio")
    private String nombre;
    @NotBlank(message = "El email es obligatorio")
    @Email(message = "El formato del mail es incorrecto")
    private String email;
    @NotBlank(message = "La contraseña no puede estar vacia")
    private String password;
    @NotNull(message = "La fecha de nacimiento es obligatoria")
    @Past(message = "La fecha de nacimiento no puede ser futura")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate fechaNacimiento;
    @NotNull(message = "El estado civil es obligatorio")
    private EstadoCivil estadoCivil;
    @NotBlank(message = "El genero es obligatorio")
    private String genero;
    @NotNull(message = "Debe seleccionar un curso")
    @Min(value = 1, message = "Debe seleccionar un curso valido")
    private Long cursoId;
    @AssertTrue(message = "Debe aceptar los terminos y condiciones")
    private boolean acepto;
    private MultipartFile foto;
    private String fotoNombre;
    
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public String getEmail() { return email; }
    public void setEmail(String email) {
        this.email = email;
    }
    public String getPassword() { return password; }
    public void setPassword(String password) {
        this.password = password;
    }
    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }
    public void setFechaNacimiento(LocalDate fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }
    public EstadoCivil getEstadoCivil() {
        return estadoCivil;
    }
    public void setEstadoCivil(EstadoCivil estadoCivil) {
        this.estadoCivil = estadoCivil;
    }
    public String getGenero() {
        return genero;
    }
    public void setGenero(String genero) {
        this.genero = genero;
    }
    public Long getCursoId() {
        return cursoId;
    }
    public void setCursoId(Long cursoId) {
        this.cursoId = cursoId;
    }
    public boolean isAcepto() {
        return acepto;
    }
    public void setAcepto(boolean acepto) {
        this.acepto = acepto;
    }
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public MultipartFile getFoto() { return foto; }
    public void setFoto(MultipartFile foto) { this.foto = foto; }

    public String getFotoNombre() {
        return fotoNombre;
    }

    public void setFotoNombre(String fotoNombre) {
        this.fotoNombre = fotoNombre;
    }
}