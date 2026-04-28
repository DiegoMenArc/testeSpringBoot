package com.teste.entidades;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;

import java.util.List;

@Entity
public class Chat {

    @GeneratedValue @Id
    private Long id;

    private String nome;

    @ManyToMany
    List<Usuario> users;

    private tipoChat tipoChat;

    public List<Usuario> getUsers() {
        return users;
    }

    public Long getId() {
        return id;
    }

    public com.teste.entidades.tipoChat getTipoChat() {
        return tipoChat;
    }

    public String getNome() {
        return nome;
    }


    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setTipoChat(com.teste.entidades.tipoChat tipoChat) {
        this.tipoChat = tipoChat;
    }

    public void setUsers(List<Usuario> users) {
        this.users = users;
    }
}

enum tipoChat{
    inbox("Inbox"),
    brupo("Grupo");

    String tipoChat;
    tipoChat(String t){
        this.tipoChat=t;
    }
}
