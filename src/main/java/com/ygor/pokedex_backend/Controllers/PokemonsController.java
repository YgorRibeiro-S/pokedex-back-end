package com.ygor.pokedex_backend.Controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

import com.ygor.pokedex_backend.Services.PokemonsService;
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

}
