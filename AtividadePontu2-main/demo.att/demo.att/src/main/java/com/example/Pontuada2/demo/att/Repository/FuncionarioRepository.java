package com.example.Pontuada2.demo.att.Repository;

import com.example.Pontuada2.demo.att.Model.FuncionarioModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface FuncionarioRepository extends JpaRepository<FuncionarioModel, Long> {


    Optional<FuncionarioModel> findByTelefone(String telefone);
}
