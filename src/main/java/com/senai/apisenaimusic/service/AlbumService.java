package com.senai.apisenaimusic.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.senai.apisenaimusic.entities.Album;
import com.senai.apisenaimusic.repositories.AlbumRepository;

@Service
public class AlbumService {

	@Autowired
	private AlbumRepository repository;

	public Album cadastrarAlbum(Album album) {
		return repository.save(album);
	}

	public List<Album> listarArtistas() {
		return repository.findAll();
	}

	public Album buscarPorId(Long id) {
		return repository.findById(id).orElse(null);
	}

	public Album atualizar(Long id, Album albumNovo) {
		Album albumVelho = repository.findById(id).get();
		albumVelho.setTitulo(albumVelho.getTitulo());
		albumVelho.setGenero(albumVelho.getGenero());
		albumVelho.setQtdMusicas(albumVelho.getQtdMusicas());
		albumVelho.setAnoLancamento(albumVelho.getAnoLancamento());
		return repository.save(albumVelho);
	}

	public void deletarAlbum(Long id) {
		repository.deleteById(id);
	}

}
