package com.miguel.formulario.form;

import java.time.LocalDate;

import com.miguel.formulario.model.EstadoCivil;

public class RegistroUsuarioForm {
    private Long id;
    private String nombre;
    private String email;
    private String password;
    private LocalDate fechaNacimiento;
    private EstadoCivil estadoCivil;
    private String genero;
    private Long cursoId;
    private boolean acepto;
    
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
}