package com.ygor.pokedex_backend.Dto;

import com.ygor.pokedex_backend.Entity.Pokemons;

public record DadosDetalhamentoPokemons( long id,
 String nome,
 String tipo,
 String imagem) {

     public DadosDetalhamentoPokemons(Pokemons pokemons) {
    	 this(pokemons.getId(), pokemons.getNome(), pokemons.getTipo(), pokemons.getImagem());
     }


}
