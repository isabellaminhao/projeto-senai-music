package com.senai.apisenaimusic.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "tb_album")
public class Album {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@NotBlank(message = "O titulo é obrigatório.")
	@Size(min = 3, max = 100, message = "O titulo deve conter entre 3 e 100 caracteres")
	@Column(name = "titulo_album")
	private String titulo;
	
	@NotBlank(message = "O gênero do álbum é obrigatório.")
	@Size(min = 3, max = 100, message = "O gênero deve conter entre 3 e 100 caracteres")
	@Column(name = "genero_album")
	private String genero;
	
	//@NotBlank(message = "A quantidade de musicas é obrigatório.")
	@Positive(message = "A quantidade de musicas deve ser maior que 0.")
	@Column(name = "quantidade_musica")
	private int qtdMusicas;
	

	//@NotBlank(message = "O ano de lançamento é obrigatório.")
	@Min(value = 1900, message = "O álbum deve ser possivel de se ecutar")
	@Max(value = 2026, message = "O álbum deve ter sido lançado" )
	@Column(name = "ano_lancamento")
	private int anoLancamento;
	
	public Album() {
		
	}
	
	public Album(String titulo, String genero, int qtdMusicas, int anoLancamento) {
		this.titulo = titulo;
		this.genero = genero;
		this.qtdMusicas = qtdMusicas;
		this.anoLancamento = anoLancamento;
		
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public String getGenero() {
		return genero;
	}

	public void setGenero(String genero) {
		this.genero = genero;
	}

	public int getQtdMusicas() {
		return qtdMusicas;
	}

	public void setQtdMusicas(int qtdMusicas) {
		this.qtdMusicas = qtdMusicas;
	}

	public int getAnoLancamento() {
		return anoLancamento;
	}

	public void setAnoLancamento(int anoLancamento) {
		this.anoLancamento = anoLancamento;
	}
	
	
	

}
