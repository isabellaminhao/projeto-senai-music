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
@Table(name = "tb_musica")
public class Musica {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@NotBlank(message = "O titulo é obrigatório.")
	@Size(min = 3, max = 100, message = "O titulo deve conter entre 3 e 100 caracteres")
	@Column(name = "titulo_musica")
	private String titulo;
	
	@NotBlank(message = "O gênero da musica é obrigatório.")
	@Size(min = 3, max = 100, message = "O gênero deve conter entre 3 e 100 caracteres")
	@Column(name = "genero")
	private String genero;
	
	//@NotBlank(message = "A duração da musica é obrigatória.")
	@Positive(message = "A duração  da musica deve ser maior que 0.")
	@Column(name = "duracao_musica")
	private double duracao;
	
	//@NotBlank(message = "O ano de lançamento é obrigatório.")
	@Min(value = 1900, message = "O musica deve ser possivel de se ecutar")
	@Max(value = 2026, message = "A musica deve ter sido lançada" )
	@Column(name = "ano_lancamento")
	private int anoLancamento;
	
	public Musica() {
		
	}
	
	public Musica(String titulo, String genero, double duracao, int anoLancamento) {
		this.titulo = titulo;
		this.genero = genero;
		this.duracao = duracao;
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

	public double getDuracao() {
		return duracao;
	}

	public void setDuracao(double duracao) {
		this.duracao = duracao;
	}

	public int getAnoLancamento() {
		return anoLancamento;
	}

	public void setAnoLancamento(int anoLancamento) {
		this.anoLancamento = anoLancamento;
	}
	
	

}
