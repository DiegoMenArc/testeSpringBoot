package com.teste.entidades;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity
public class Usuario {

    private String nome, email, senha;
    @GeneratedValue @Id
    private Long id;

    private Role role;

    //getters

    public String getNome() {
        return nome;
    }

    public Long getId() {
        return id;
    }

    public Role getRole() {
        return role;
    }

    public String getEmail() {
        return email;
    }

    public String getSenha() {
        return senha;
    }

    //setters


    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }
}

