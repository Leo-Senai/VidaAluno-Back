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


import com.ProjetoVidaAluno360.Entity.CadastroHobbie;
import com.ProjetoVidaAluno360.Service.CadastroHobbieService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/cadastroHobbies")
@CrossOrigin("*")
public class CadastroHobbieController {
private final CadastroHobbieService service;
	
	@PostMapping
	public CadastroHobbie cadastrar(@RequestBody CadastroHobbie cadastroHobbie) {
		return service.cadastrar(cadastroHobbie);
	}
	@GetMapping()
	public List<CadastroHobbie> listar(){
		return service.listar();
	}
	
	@GetMapping ("/{id}")
	public List<CadastroHobbie> buscarPorId(@PathVariable Long id){
	    return service.listar();
	}
	@PutMapping("/{id}")
	public CadastroHobbie atualizar(@PathVariable Long id, @RequestBody CadastroHobbie cadastroHobbie) {
		return service.atualizar(id, cadastroHobbie);
	}
	@DeleteMapping("/{id}")
	public String deletar(@PathVariable Long id) {
		service.deletar(id);
		return"Hobbie deletado com sucesso";
	}
	
}
