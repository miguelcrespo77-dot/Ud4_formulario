package com.miguel.formulario.model;

import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDate;

public class Usuario {
    private Long id;
    private String nombre;
    private String email;
    private String password;
    private LocalDate fechaNacimiento;
    private String genero;
    private EstadoCivil estadoCivil;
    private Long cursoId;
    private String cursoNombre;
    private boolean acepto;
    private String fotoNombre;
    private MultipartFile foto;


    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public String getPassword() {
        return password;
    }
    public void setPassword(String password) {
        this.password = password;
    }
    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }
    public void setFechaNacimiento(LocalDate fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }
    public String getGenero() {
        return genero;
    }
    public void setGenero(String genero) {
        this.genero = genero;
    }
    public EstadoCivil getEstadoCivil() {
        return estadoCivil;
    }
    public void setEstadoCivil(EstadoCivil estadoCivil) {
        this.estadoCivil = estadoCivil;
    }
    public Long getCursoId() {
        return cursoId;
    }
    public void setCursoId(Long cursoId) {
        this.cursoId = cursoId;
    }
    public String getCursoNombre() {
        return cursoNombre;
    }
    public void setCursoNombre(String cursoNombre) {
        this.cursoNombre = cursoNombre;
    }
    public boolean isAcepto() {
        return acepto;
    }
    public void setAcepto(boolean acepto) {
        this.acepto = acepto;
    }
    public String getFotoNombre() { return fotoNombre; }
    public void setFotoNombre(String fotoNombre) { this.fotoNombre = fotoNombre; }

    public MultipartFile getFoto() {
        return foto;
    }

    public void setFoto(MultipartFile foto) {
        this.foto = foto;
    }

}
