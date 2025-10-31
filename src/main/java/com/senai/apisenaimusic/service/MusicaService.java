package com.senai.apisenaimusic.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.senai.apisenaimusic.entities.Musica;
import com.senai.apisenaimusic.repositories.MusicaRepository;

@Service
public class MusicaService {

	@Autowired
	private MusicaRepository repository;

	public Musica cadastrarMusica(Musica musica) {
		return repository.save(musica);
	}

	public List<Musica> listarMusicas() {
		return repository.findAll();
	}

	public Musica buscarPorId(Long id) {
		return repository.findById(id).orElse(null);
	}

	public Musica atualizar(Long id, Musica mscNovo) {
		Musica mscVelho = repository.findById(id).get();
		mscVelho.setTitulo(mscVelho.getTitulo());
		mscVelho.setGenero(mscVelho.getGenero());
		mscVelho.setDuracao(mscVelho.getDuracao());
		mscVelho.setAnoLancamento(mscVelho.getAnoLancamento());
		return repository.save(mscVelho);
	}

	public void deletarMusica(Long id) {
		repository.deleteById(id);
	}

}
