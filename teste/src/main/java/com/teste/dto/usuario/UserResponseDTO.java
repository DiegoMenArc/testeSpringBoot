package com.teste.dto.usuario;

import com.teste.entidades.Role;

public class UserResponseDTO {
    private Long id;
    private String nome;
    private String email;
    private Role role;

    public UserResponseDTO(Long id, String nome, String email, Role r) {
        this.id = id;
        this.nome = nome;
        this.email = email;
        this.role = r;
    }

    // Getters (sem setters, imutável)
    public Long getId() { return id; }
    public String getNome() { return nome; }
    public String getEmail() { return email; }
    public Role getRole(){return roles; }
}
