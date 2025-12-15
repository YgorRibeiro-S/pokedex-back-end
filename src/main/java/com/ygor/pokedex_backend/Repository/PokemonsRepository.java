package com.ygor.pokedex_backend.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ygor.pokedex_backend.Entity.Pokemons;

public interface PokemonsRepository extends JpaRepository<Pokemons, Long> {

}
