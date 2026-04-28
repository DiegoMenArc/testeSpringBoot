package com.teste.repository;

import com.teste.entidades.Mensagem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MsgRepo extends JpaRepository<Mensagem, Long> {
}
