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


import com.ProjetoVidaAluno360.Entity.CadastroEvento;
import com.ProjetoVidaAluno360.Service.CadastroEventoService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/cadastroEvento")
@CrossOrigin("*")
public class CadastroEventoController {
private final CadastroEventoService service;
	
	@PostMapping
	public CadastroEvento cadastrar(@RequestBody CadastroEvento cadastroEvento) {
		return service.cadastrar(cadastroEvento);
	}
	@GetMapping()
	public List<CadastroEvento> listar(){
		return service.listar();
	}
	@GetMapping ("/{id}")
	public List<CadastroEvento> buscarPorId(@PathVariable Long id){
	    return service.listar();
	}
		@PutMapping("/{id}")
	public CadastroEvento atualizar(@PathVariable Long id, @RequestBody CadastroEvento cadastroEvento) {
		return service.atualizar(id, cadastroEvento);
	}
	@DeleteMapping("/{id}")
	public String deletar(@PathVariable Long id) {
		service.deletar(id);
		return"Evento deletado com sucesso";
	}
}
