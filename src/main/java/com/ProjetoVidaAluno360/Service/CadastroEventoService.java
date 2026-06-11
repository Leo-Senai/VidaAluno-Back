package com.ProjetoVidaAluno360.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ProjetoVidaAluno360.Entity.CadastroEvento;
import com.ProjetoVidaAluno360.Repository.CadastroEventoRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CadastroEventoService {

	private final CadastroEventoRepository repository;
	
	public CadastroEvento cadastrar(CadastroEvento cadastroEvento) {
		return repository.save(cadastroEvento);
	}
	
	public List<CadastroEvento> listar(){
		return repository.findAll();
	}
	
	public CadastroEvento buscarPorId(Long id) {
		return repository.findById(id).orElseThrow(()-> new RuntimeException("Evento não encontrado"));
				
	}
	
	public CadastroEvento atualizar(Long id,CadastroEvento cadastroEvento) {
		CadastroEvento cadastroEventoExistente=buscarPorId(id);
		
		cadastroEventoExistente.setId(cadastroEvento.getId());
		cadastroEventoExistente.setNome(cadastroEvento.getNome());
		cadastroEventoExistente.setDescricao(cadastroEvento.getDescricao());
		cadastroEventoExistente.setLocal(cadastroEvento.getLocal());
		cadastroEventoExistente.setData(cadastroEvento.getData());
		cadastroEventoExistente.setHorario(cadastroEvento.getHorario());
		cadastroEventoExistente.setTipo(cadastroEvento.getTipo());
		
		
		
		return repository.save(cadastroEventoExistente);
	}
	
	public void deletar(Long id) {
		CadastroEvento cadastroEvento= buscarPorId(id);
	repository.delete(cadastroEvento);
	}
	
}
