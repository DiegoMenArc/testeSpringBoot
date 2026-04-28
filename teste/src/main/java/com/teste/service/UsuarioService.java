package com.teste.service;

import com.teste.dto.usuario.UserRequestDTO;
import com.teste.dto.usuario.UserResponseDTO;
import com.teste.entidades.Role;
import com.teste.entidades.Usuario;
import com.teste.repository.UserRepo;

import org.apache.catalina.User;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService {

    private UserRepo repo;
    public UsuarioService(UserRepo repo) {
        this.repo = repo;
    }

    public UserResponseDTO salvaUser(UserRequestDTO dto){
        if(repo.findByEmail(dto.getEmail()).isPresent()){
            throw new RuntimeException("Email já cadastrado");
        }

        Usuario u = new Usuario();
        u.setEmail(dto.getEmail());
        u.setId(dto.getId());
        u.setNome(dto.getNome());
        u.setRole(Role.user);//usuários criados são automaticamente users
        u.setSenha(dto.getSenha());
        u = repo.save(u);

        return new UserResponseDTO( u.getId(), u.getNome(), u.getEmail(), u.getRole() );

    }
}
