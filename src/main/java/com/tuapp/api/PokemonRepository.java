package com.tuapp.api;

import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repository interface for Pokemon entity.
 * Provides built-in CRUD operations via JpaRepository.
 * No implementation needed — Spring generates it automatically.
 */
public interface PokemonRepository extends JpaRepository<Pokemon, Integer> {
}