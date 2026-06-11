package com.ProjetoVidaAluno360.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ProjetoVidaAluno360.Entity.Pessoa;

public interface PessoaRepository extends JpaRepository<Pessoa, Long>{

}
