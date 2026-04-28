package com.teste.entidades;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import org.apache.catalina.User;
import org.hibernate.annotations.CreationTimestamp;

@Entity
public class Mensagem {

    private String conteudo;

    @ManyToOne
    private User autor;

    @CreationTimestamp
    private CreationTimestamp TScreation;

    //getters


    public CreationTimestamp getTScreation() {
        return TScreation;
    }

    public String getConteudo() {
        return conteudo;
    }

    public User getAutor() {
        return autor;
    }


    public void setAutor(User autor) {
        this.autor = autor;
    }

    public void setConteudo(String conteudo) {
        this.conteudo = conteudo;
    }

    public void setTScreation(CreationTimestamp TScreation) {
        this.TScreation = TScreation;
    }
}
