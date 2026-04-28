package com.teste.entidades;

public enum Role {
    user("user"),
    admin("admin"),
    moderador("moderaror");

    String role;

    Role(String r) {
        this.role = r;
    }
}
