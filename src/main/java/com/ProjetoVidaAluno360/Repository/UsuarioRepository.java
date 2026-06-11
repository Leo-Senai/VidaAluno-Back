package com.ProjetoVidaAluno360.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ProjetoVidaAluno360.Entity.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
	Usuario findByEmail(String email);
}
