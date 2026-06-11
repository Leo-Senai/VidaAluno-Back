package com.ProjetoVidaAluno360.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


import com.ProjetoVidaAluno360.Entity.CadastroCurso;
import com.ProjetoVidaAluno360.Service.CadastroCursoService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/cadastroCurso")
@CrossOrigin("*")
public class CadastroCursoController {
private final CadastroCursoService service;
	
	@PostMapping
	public CadastroCurso cadastrar(@RequestBody CadastroCurso cadastroCurso) {
		return service.cadastrar(cadastroCurso);
	}
	@GetMapping()
	public List<CadastroCurso> listar(){
		return service.listar();
	}
	@GetMapping("/{id}")
	public List<CadastroCurso> buscarPorId(@PathVariable Long id){
	    return service.listar();
	}
	
	@PutMapping("/{id}")
	public CadastroCurso atualizar(@PathVariable Long id, @RequestBody CadastroCurso cadastroCurso) {
		return service.atualizar(id, cadastroCurso);
	}
	@DeleteMapping("/{id}")
	public String deletar(@PathVariable Long id) {
		service.deletar(id);
		return"Curso deletado com sucesso";
	}
	
}
