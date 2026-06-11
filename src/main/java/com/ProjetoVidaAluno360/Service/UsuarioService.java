package com.ProjetoVidaAluno360.Service;

import org.springframework.stereotype.Service;

import com.ProjetoVidaAluno360.Entity.Usuario;
import com.ProjetoVidaAluno360.Repository.UsuarioRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UsuarioService {

	private final UsuarioRepository repository;
	private Usuario usuarioLogado;
	
	//CADASTRAR
	public String cadastrar(Usuario usuario) {
		
		Usuario usuarioExistente = repository.findByEmail(usuario.getEmail());
		if(usuarioExistente != null) {
			return"Email já cadastrado";
		}
		repository.save(usuario);
		return "Usuáriocadastrado";
	}
	
	//Login
	public String login(Usuario usuario) {
	
		Usuario usuarioBanco=repository.findByEmail(usuario.getEmail());
		
		if(usuarioBanco==null) {
			return "Usuário não encontrado";
		}
		if(!usuarioBanco.getSenha().equals(usuario.getSenha())){
			return"Senha incorreta";
		}
		
		usuarioLogado= usuarioBanco;
		
		return "Login realizado";
	}
	//LOGADO
	public Usuario logado() {
		return usuarioLogado;
	}		
	}
