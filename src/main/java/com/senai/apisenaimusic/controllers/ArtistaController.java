package com.senai.apisenaimusic.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.senai.apisenaimusic.entities.Artista;
import com.senai.apisenaimusic.service.ArtistaServices;



@RestController
@RequestMapping("/artistas")
public class ArtistaController {
	
	@Autowired
	private ArtistaServices service;
	
	@PostMapping
	public Artista cadastrar(@RequestBody Artista artista) {
		return service.cadastrarArtista(artista);
	}
	
	@GetMapping
	public List<Artista> listar(){
		return service.listarArtistas();
	}
	
	@GetMapping("/{id}")
	public Artista buscarId(@PathVariable Long id) {
		return service.buscarPorId(id);
	}
	@PutMapping("/{id}")
    public Artista atualizar (@PathVariable Long id, @RequestBody Artista artista) {
        return service.atualizar(id, artista);
    }
	
	@DeleteMapping("/{id}")
	public void deletar(@PathVariable Long id) {
		 service.deletarArtista(id);
	}

}
