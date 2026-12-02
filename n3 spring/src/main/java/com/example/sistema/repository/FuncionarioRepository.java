package com.example.sistema.repository;

import com.example.sistema.entity.Funcionario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FuncionarioRepository  extends JpaRepository <Funcionario, Long> {
}
