package com.ProjetoVidaAluno360.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ProjetoVidaAluno360.Entity.CadastroHobbie;
import com.ProjetoVidaAluno360.Repository.CadastroHobbiesRepository;

import lombok.RequiredArgsConstructor;


@Service
@RequiredArgsConstructor
public class CadastroHobbieService {
private final CadastroHobbiesRepository repository;
	
	public CadastroHobbie cadastrar(CadastroHobbie cadastroHobbie) {
		return repository.save(cadastroHobbie);
	}
	
	public List<CadastroHobbie> listar(){
		return repository.findAll();
	}
	
	public CadastroHobbie buscarPorId(Long id) {
		return repository.findById(id).orElseThrow(()-> new RuntimeException("Hobbie não encontrado"));
				
	}
	
	public CadastroHobbie atualizar(Long id,CadastroHobbie cadastroHobbie) {
		CadastroHobbie cadastroHobbieExistente=buscarPorId(id);
		
		cadastroHobbieExistente.setId(cadastroHobbie.getId());
		cadastroHobbieExistente.setNome(cadastroHobbie.getNome());
		cadastroHobbieExistente.setCategoria(cadastroHobbie.getCategoria());
		cadastroHobbieExistente.setPlataforma(cadastroHobbie.getPlataforma());
		cadastroHobbieExistente.setTempoSemanal(cadastroHobbie.getTempoSemanal());
		cadastroHobbieExistente.setNivelHabilidade(cadastroHobbie.getNivelHabilidade());
		cadastroHobbieExistente.setStatus(cadastroHobbie.getStatus());
		
		
		
		
		return repository.save(cadastroHobbieExistente);
	}
	
	public void deletar(Long id) {
		CadastroHobbie cadastroHobbie= buscarPorId(id);
	repository.delete(cadastroHobbie);
	}
	

}
