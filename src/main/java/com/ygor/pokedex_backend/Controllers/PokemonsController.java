package com.ygor.pokedex_backend.Controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.List;

import com.ygor.pokedex_backend.Services.PokemonsService;

import jakarta.transaction.Transactional;
import jakarta.validation.Valid;

import com.ygor.pokedex_backend.Dto.DadosCadastroPokemons;
import com.ygor.pokedex_backend.Dto.DadosDetalhamentoPokemons;
import com.ygor.pokedex_backend.Entity.*;

@RestController
@RequestMapping("/Pokemons")
@CrossOrigin(origins = "http://localhost:4200")
public class PokemonsController {
	
	@Autowired
	private PokemonsService pokemonsService;
	
	@GetMapping
	public List<Pokemons> listar() {
		return pokemonsService.listar();
	}
	
	@GetMapping("/{id}")
	public Pokemons buscarPorId(@PathVariable Long id) {
		return pokemonsService.buscarPorId(id);
	}
	
	@PostMapping
	@Transactional
	public ResponseEntity<DadosDetalhamentoPokemons> cadastrar (@RequestBody @Valid DadosCadastroPokemons dados, UriComponentsBuilder uriBuilder ){
		var pokemons = pokemonsService.cadastrar(dados);
		var uri = uriBuilder.path("/Pokemons/{id}").buildAndExpand(pokemons.getId()).toUri();
		
		return ResponseEntity.created(uri).body(new DadosDetalhamentoPokemons(pokemons));
	}

}
