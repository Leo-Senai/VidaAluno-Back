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


import com.ProjetoVidaAluno360.Entity.CadastroConquista;
import com.ProjetoVidaAluno360.Service.CadastroConquistaService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/cadastrConquista")
@CrossOrigin("*")
public class CadastroConquistaController {
private final CadastroConquistaService service;
	
	@PostMapping
	public CadastroConquista cadastrar(@RequestBody CadastroConquista cadastroConquista) {
		return service.cadastrar(cadastroConquista);
	}
	
	@GetMapping ("/{id}")
	public List<CadastroConquista> buscarPorId(@PathVariable Long id){
	    return service.listar();
	}
	
	@GetMapping()
	public List<CadastroConquista> listar(){
		return service.listar();
	}
	@PutMapping("/{id}")
	public CadastroConquista atualizar(@PathVariable Long id, @RequestBody CadastroConquista cadastroConquista) {
		return service.atualizar(id, cadastroConquista);
	}
	@DeleteMapping("/{id}")
	public String deletar(@PathVariable Long id) {
		service.deletar(id);
		return"Conquista deletada com sucesso";
	}
}
