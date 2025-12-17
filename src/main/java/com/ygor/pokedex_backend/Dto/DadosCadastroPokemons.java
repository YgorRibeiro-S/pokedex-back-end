package com.ygor.pokedex_backend.Dto;

import jakarta.validation.constraints.NotBlank;

public record DadosCadastroPokemons(
		
	@NotBlank(message = "Preencha os campos obrigatórios")
	String nome,
	String tipo,
	String imagem
		
		) {

}
