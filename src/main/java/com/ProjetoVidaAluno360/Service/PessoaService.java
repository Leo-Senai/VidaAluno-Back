package com.ProjetoVidaAluno360.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ProjetoVidaAluno360.Entity.Pessoa;
import com.ProjetoVidaAluno360.Repository.PessoaRepository;

import lombok.RequiredArgsConstructor;


//teste de envio
@Service
@RequiredArgsConstructor
public class PessoaService {

private final PessoaRepository repository;
	
	public Pessoa cadastrar(Pessoa pessoa) {
		return repository.save(pessoa);
	}
	
	public List<Pessoa> listar(){
		return repository.findAll();
	}
	
	public Pessoa buscarPorId(Long id) {
		return repository.findById(id).orElseThrow(()-> new RuntimeException("Pessoa não encontrado"));
				
	}
	
	public Pessoa atualizar(Long id,Pessoa pessoa) {
		Pessoa pessoaExistente=buscarPorId(id);
		
		pessoaExistente.setNome(pessoa.getNome());
		pessoaExistente.setIdade(pessoa.getIdade());
		
		
		return repository.save(pessoaExistente);
	}
	
	public void deletar(Long id) {
		Pessoa pessoa= buscarPorId(id);
	repository.delete(pessoa);
	}
	
	
	
	
	
	
	
}
