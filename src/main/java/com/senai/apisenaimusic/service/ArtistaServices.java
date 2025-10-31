package com.senai.apisenaimusic.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.senai.apisenaimusic.entities.Artista;
import com.senai.apisenaimusic.repositories.ArtistaRepository;

@Service
public class ArtistaServices {

	@Autowired
	private ArtistaRepository repository;

	public Artista cadastrarArtista(Artista artista) {
		return repository.save(artista);
	}

	public List<Artista> listarArtistas() {
		return repository.findAll();
	}

	public Artista buscarPorId(Long id) {
		return repository.findById(id).orElse(null);
	}

	public Artista atualizar(Long id, Artista artNovo) {
		Artista artVelho = repository.findById(id).get();
		artVelho.setNome(artVelho.getNome());
		artVelho.setGeneroMusical(artVelho.getGeneroMusical());
		artVelho.setNacionalidade(artVelho.getNacionalidade());
		artVelho.setAnoEstreia(artVelho.getAnoEstreia());
		return repository.save(artVelho);
	}
	
	public void deletarArtista(Long id) {
		repository.deleteById(id);
	}

}
