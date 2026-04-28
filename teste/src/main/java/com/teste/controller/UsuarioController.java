package com.teste.controller;

import com.teste.dto.usuario.UserRequestDTO;
import com.teste.dto.usuario.UserResponseDTO;
import com.teste.service.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@Controller
public class UsuarioController {

    private UsuarioService serv;

    public UsuarioController(UsuarioService s){
        this.serv =s;
    }

    @PostMapping("/user")
    public UserResponseDTO criar(@Valid @RequestBody UserRequestDTO dto) {
        return serv.salvaUser(dto);
    }

}
