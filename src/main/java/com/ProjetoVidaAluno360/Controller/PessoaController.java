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

import com.ProjetoVidaAluno360.Entity.Pessoa;
import com.ProjetoVidaAluno360.Service.PessoaService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/pessoas")
@CrossOrigin("*")
public class PessoaController {

	private final PessoaService service;
	
	@PostMapping
	public Pessoa cadastrar(@RequestBody Pessoa pessoa) {
		return service.cadastrar(pessoa);
	}
	
	@GetMapping 
	public List<Pessoa> listar(){
		return service.listar();
	}
	
	@GetMapping("/{id}")
	public Pessoa buscarPorId(@PathVariable Long id){
		return service.buscarPorId(id);
	}
	@PutMapping("/{id}")
	public Pessoa atualizar(@PathVariable Long id, @RequestBody Pessoa pessoa) {
		return service.atualizar(id, pessoa);
	}
	@DeleteMapping("/{id}")
	public String deletar(@PathVariable Long id) {
		service.deletar(id);
		return"Pessoa deletado com sucesso";
	}
}
