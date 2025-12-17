package com.ygor.pokedex_backend.Services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ygor.pokedex_backend.Dto.DadosCadastroPokemons;
import com.ygor.pokedex_backend.Entity.Pokemons;
import com.ygor.pokedex_backend.Repository.PokemonsRepository;

@Service
public class PokemonsService {
	
	@Autowired PokemonsRepository repository;
	
	public List<Pokemons> listar() {
	    List<Pokemons> pokemons = repository.findAll();
	    pokemons.sort((p1, p2) -> p1.getNome().compareToIgnoreCase(p2.getNome()));
	    return pokemons;
	}

	
	public Pokemons buscarPorId(Long id) {
	    return repository.findById(id)
	        .orElseThrow(() -> new RuntimeException("Pokémon não encontrado com id: " + id));
	}

	public Pokemons cadastrar(DadosCadastroPokemons dados) {
		var pokemon = new Pokemons(dados);
		repository.save(pokemon);
		return pokemon;
	}
	
}


