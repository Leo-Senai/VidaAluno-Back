package com.ProjetoVidaAluno360.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ProjetoVidaAluno360.Entity.CadastroCurso;
import com.ProjetoVidaAluno360.Repository.CadastroCursoRepositoty;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CadastroCursoService {

	private final CadastroCursoRepositoty repository;
	
	public CadastroCurso cadastrar(CadastroCurso cadastroCurso) {
		return repository.save(cadastroCurso);
	}
	
	public List<CadastroCurso> listar(){
		return repository.findAll();
	}
	
	public CadastroCurso buscarPorId(Long id) {
		return repository.findById(id).orElseThrow(()-> new RuntimeException("Curso não encontrado"));
				
	}
	
	public CadastroCurso atualizar(Long id,CadastroCurso cadastroCurso) {
		CadastroCurso cadastroCursoExistente=buscarPorId(id);
		
		cadastroCursoExistente.setId(cadastroCurso.getId());
		cadastroCursoExistente.setNome(cadastroCurso.getNome());
		cadastroCursoExistente.setInstituicao(cadastroCurso.getInstituicao());
		cadastroCursoExistente.setCargaHoraria(cadastroCurso.getCargaHoraria());
		cadastroCursoExistente.setArea(cadastroCurso.getArea());
		cadastroCursoExistente.setStatus(cadastroCurso.getStatus());
		cadastroCursoExistente.setNivel(cadastroCurso.getNivel());
		
		
		
		
		return repository.save(cadastroCursoExistente);
	}
	
	public void deletar(Long id) {
		CadastroCurso cadastroCurso= buscarPorId(id);
	repository.delete(cadastroCurso);
	}
	

}
