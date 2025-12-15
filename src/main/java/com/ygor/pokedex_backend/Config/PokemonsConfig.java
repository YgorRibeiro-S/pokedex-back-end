package com.ygor.pokedex_backend.Config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.beans.factory.annotation.Autowired;

import com.ygor.pokedex_backend.Entity.Pokemons;
import com.ygor.pokedex_backend.Repository.PokemonsRepository;

@Component
public class PokemonsConfig implements CommandLineRunner {
	
	 @Autowired
	    private PokemonsRepository pokemonsRepository;

	    @Override
	    public void run(String... args) throws Exception {

	        pokemonsRepository.save(new Pokemons(null, "Bulbasaur", "Grass/Poison", "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/1.png"));
	        pokemonsRepository.save(new Pokemons(null, "Charmander", "Fire", "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/4.png"));
	        pokemonsRepository.save(new Pokemons(null, "Squirtle", "Water", "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/7.png"));
	        pokemonsRepository.save(new Pokemons(null, "Pikachu", "Electric", "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/25.png"));
	        pokemonsRepository.save(new Pokemons(null, "Jigglypuff", "Fairy", "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/39.png"));
	        pokemonsRepository.save(new Pokemons(null, "Meowth", "Normal", "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/52.png"));
	        pokemonsRepository.save(new Pokemons(null, "Psyduck", "Water", "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/54.png"));
	        pokemonsRepository.save(new Pokemons(null, "Machop", "Fighting", "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/66.png"));
	        pokemonsRepository.save(new Pokemons(null, "Geodude", "Rock/Ground", "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/74.png"));
	        pokemonsRepository.save(new Pokemons(null, "Eevee", "Normal", "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/133.png"));
	        pokemonsRepository.save(new Pokemons(null, "Vulpix", "Fire", "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/37.png"));
	        pokemonsRepository.save(new Pokemons(null, "Oddish", "Grass/Poison", "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/43.png"));
	        pokemonsRepository.save(new Pokemons(null, "Gengar", "Ghost/Poison", "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/94.png"));
	        pokemonsRepository.save(new Pokemons(null, "Onix", "Rock/Ground", "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/95.png"));
	        pokemonsRepository.save(new Pokemons(null, "Snorlax", "Normal", "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/143.png"));
	        pokemonsRepository.save(new Pokemons(null, "Magikarp", "Water", "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/129.png"));
	        pokemonsRepository.save(new Pokemons(null, "Dratini", "Dragon", "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/147.png"));
	        pokemonsRepository.save(new Pokemons(null, "Mewtwo", "Psychic", "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/150.png"));
	        pokemonsRepository.save(new Pokemons(null, "Articuno", "Ice/Flying", "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/144.png"));
	        pokemonsRepository.save(new Pokemons(null, "Zapdos", "Electric/Flying", "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/145.png"));
	        pokemonsRepository.save(new Pokemons(null, "Moltres", "Fire/Flying", "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/146.png"));
	        pokemonsRepository.save(new Pokemons(null, "Caterpie", "Bug", "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/10.png"));
	        pokemonsRepository.save(new Pokemons(null, "Metapod", "Bug", "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/11.png"));
	        pokemonsRepository.save(new Pokemons(null, "Butterfree", "Bug/Flying", "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/12.png"));
	        pokemonsRepository.save(new Pokemons(null, "Pidgey", "Normal/Flying", "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/16.png"));
	        pokemonsRepository.save(new Pokemons(null, "Rattata", "Normal", "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/19.png"));
	        pokemonsRepository.save(new Pokemons(null, "Fearow", "Normal/Flying", "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/22.png"));
	        pokemonsRepository.save(new Pokemons(null, "Arbok", "Poison", "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/24.png"));
	        pokemonsRepository.save(new Pokemons(null, "Sandshrew", "Ground", "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/27.png"));
	        pokemonsRepository.save(new Pokemons(null, "Nidoran♀", "Poison", "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/29.png"));
	        pokemonsRepository.save(new Pokemons(null, "Nidoran♂", "Poison", "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/32.png"));
	    }
	}


