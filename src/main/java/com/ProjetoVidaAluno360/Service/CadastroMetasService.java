package com.ProjetoVidaAluno360.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ProjetoVidaAluno360.Entity.CadastroMetas;

import com.ProjetoVidaAluno360.Repository.CadastroMetasRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CadastroMetasService {
private final CadastroMetasRepository repository;
	
	public CadastroMetas cadastrar(CadastroMetas cadastroMetas) {
		return repository.save(cadastroMetas);
	}
	
	public List<CadastroMetas> listar(){
		return repository.findAll();
	}
	
	public CadastroMetas buscarPorId(Long id) {
		return repository.findById(id).orElseThrow(()-> new RuntimeException("Meta não encontrado"));
				
	}
	
	public CadastroMetas atualizar(Long id,CadastroMetas cadastroMetas) {
		CadastroMetas cadastroMetasExistente=buscarPorId(id);
		
		cadastroMetasExistente.setId(cadastroMetas.getId());
		cadastroMetasExistente.setTitulo(cadastroMetas.getTitulo());
		cadastroMetasExistente.setDescricao(cadastroMetas.getDescricao());
		cadastroMetasExistente.setCategoria(cadastroMetas.getCategoria());
		cadastroMetasExistente.setPrazo(cadastroMetas.getPrazo());
		cadastroMetasExistente.setProgresso(cadastroMetas.getProgresso());
		cadastroMetasExistente.setStatus(cadastroMetas.getStatus());
		
		
		
		
		return repository.save(cadastroMetasExistente);
	}
	
	public void deletar(Long id) {
		CadastroMetas cadastroMetas= buscarPorId(id);
	repository.delete(cadastroMetas);
	}
	
}
