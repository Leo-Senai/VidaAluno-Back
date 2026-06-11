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


import com.ProjetoVidaAluno360.Entity.CadastroMetas;
import com.ProjetoVidaAluno360.Service.CadastroMetasService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/cadastroMetas")
@CrossOrigin("*")
public class CadastroMetasController {
private final CadastroMetasService service;
	
	@PostMapping
	public CadastroMetas cadastrar(@RequestBody CadastroMetas cadastroMetas) {
		return service.cadastrar(cadastroMetas);
	}
	@GetMapping()
	public List<CadastroMetas> listar(){
		return service.listar();
	}
	@GetMapping ("/{id}")
	public List<CadastroMetas> buscarPorId(@PathVariable Long id){
	    return service.listar();
	}
	@PutMapping("/{id}")
	public CadastroMetas atualizar(@PathVariable Long id, @RequestBody CadastroMetas cadastroMetas) {
		return service.atualizar(id, cadastroMetas);
	}
	@DeleteMapping("/{id}")
	public String deletar(@PathVariable Long id) {
		service.deletar(id);
		return"Meta deletada com sucesso";
	}
	
}
