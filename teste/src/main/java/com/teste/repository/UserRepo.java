package com.teste.repository;

import com.teste.entidades.Usuario;
import org.apache.catalina.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepo extends JpaRepository<User, Long> {

    Usuario save(Usuario u);
    Boolean existsByEmail();
    Optional<Usuario> findByEmail(String e);
}
