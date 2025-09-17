package com.exemplo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Glicose {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String usuario;
    private Double glicose;

    public Glicose() {}

    public Glicose(String usuario, Double glicose){
        this.usuario = usuario;
        this.glicose = glicose;
    }

    //? Getters and Setters
    public Long getId() {return id;}
    public String getUsuario() {return usuario;}
    public Double getGlicose() {return glicose;}

    public void setId(Long id) {this.id = id;}
    public void setUsuario(String usuario) {this.usuario = usuario;}
    public void setGlicose(Double glicose) {this.glicose= glicose;}
}