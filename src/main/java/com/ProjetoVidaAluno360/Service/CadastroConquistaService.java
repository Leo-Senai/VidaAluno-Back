package com.ProjetoVidaAluno360.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ProjetoVidaAluno360.Entity.CadastroConquista;
import com.ProjetoVidaAluno360.Repository.CadastroConquistaRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CadastroConquistaService {
	private final CadastroConquistaRepository repository;
	
	public CadastroConquista cadastrar(CadastroConquista cadastroConquista) {
		return repository.save(cadastroConquista);
	}
	
	public List<CadastroConquista> listar(){
		return repository.findAll();
	}
	
	public CadastroConquista buscarPorId(Long id) {
		return repository.findById(id).orElseThrow(()-> new RuntimeException("Hobbie não encontrado"));
				
	}
	
	public CadastroConquista atualizar(Long id,CadastroConquista cadastroConquista) {
		CadastroConquista cadastroConquistaExistente=buscarPorId(id);
		
		cadastroConquistaExistente.setId(cadastroConquista.getId());
		cadastroConquistaExistente.setTitulo(cadastroConquista.getTitulo());
		cadastroConquistaExistente.setDescricao(cadastroConquista.getDescricao());
		cadastroConquistaExistente.setDataConquista(cadastroConquista.getDataConquista());
		cadastroConquistaExistente.setCategoria(cadastroConquista.getCategoria());
		cadastroConquistaExistente.setPontuacao(cadastroConquista.getPontuacao());
		cadastroConquistaExistente.setNivel(cadastroConquista.getNivel());
		
		
		
		return repository.save(cadastroConquistaExistente);
	}
	
	public void deletar(Long id) {
		CadastroConquista cadastroConquista= buscarPorId(id);
	repository.delete(cadastroConquista);
	}
}
