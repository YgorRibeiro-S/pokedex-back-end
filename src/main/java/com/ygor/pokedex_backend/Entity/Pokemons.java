package com.ygor.pokedex_backend.Entity;

import com.ygor.pokedex_backend.Dto.DadosCadastroPokemons;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity(name = "Pokemons")
@Table(name = "pokemons")
@EqualsAndHashCode(of = "id")
public class Pokemons {
	
	public Pokemons(DadosCadastroPokemons dados) {
		this.nome = dados.nome();
	    this.tipo = dados.tipo();
	    this.imagem = dados.imagem();
	}
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String nome;
	private String tipo;
	private String imagem;
	
    public Pokemons() {
    }
	
	
	public Pokemons(Long id, String nome, String tipo, String imagem) {
	    this.id = id;
	    this.nome = nome;
	    this.tipo = tipo;
	    this.imagem = imagem;
	}

	
	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}
	
	public String getNome() {
		return nome; 
	}
	
	public void setNome(String nome) {
		this.nome = nome;
	}
	
	public String getTipo() {
		return tipo;
	}
	
	public void setTipo(String tipo) {
		this.tipo = tipo;
	}
	
	public String getImagem() {
		return imagem;
	}
	
	public void setImagem(String imagem) {
		this.imagem = imagem;
	}
	

}
