//
 // BEFORE DATABASE IMPLEMENTATION
//

// package com.tuapp.api;

// import org.springframework.web.bind.annotation.DeleteMapping;
// import org.springframework.web.bind.annotation.GetMapping;
// import org.springframework.web.bind.annotation.PathVariable;
// import org.springframework.web.bind.annotation.PostMapping;
// import org.springframework.web.bind.annotation.PutMapping;
// import org.springframework.web.bind.annotation.RequestBody;
// import org.springframework.web.bind.annotation.RestController;

// import java.util.ArrayList;
// import java.util.List;

// /**
//  * REST controller that handles HTTP requests for the Pokemon resource.
//  * Exposes CRUD endpoints under the /pokemons route.
//  * Note: data is hardcoded in memory — no database connection yet.
//  */
// @RestController
// public class PokemonController {

//     /**
//      * Returns a list of all available pokemons.
//      * GET /pokemons
//      */
//     @GetMapping("/pokemons")
//     public List<Pokemon> getPokemons() {
//         List<Pokemon> list = new ArrayList<>();
//         list.add(new Pokemon(1, "Charizard", 15000.00, 13000.00));
//         list.add(new Pokemon(2, "Pikachu", 9000.00, 7000.00));
//         list.add(new Pokemon(3, "Mewtwo", 18000.00, 16000.00));
//         return list;
//     }

//     /**
//      * Returns a single pokemon by its ID.
//      * Returns null if no pokemon is found with the given ID.
//      * GET /pokemons/{id}
//      */
//     @GetMapping("/pokemons/{id}")
//     public Pokemon getPokemonById(@PathVariable int id) {
//         List<Pokemon> list = new ArrayList<>();
//         list.add(new Pokemon(1, "Charizard", 15000.00, 13000.00));
//         list.add(new Pokemon(2, "Pikachu", 9000.00, 7000.00));
//         list.add(new Pokemon(3, "Mewtwo", 18000.00, 16000.00));

//         // Iterate through the list and return the pokemon that matches the given ID
//         for (Pokemon p : list) {
//             if (p.getId() == id) {
//                 return p;
//             }
//         }
//         return null;
//     }

//     /**
//      * Receives a pokemon object from the request body and returns it.
//      * In a real scenario, this would persist the pokemon to the database.
//      * POST /pokemons
//      */
//     @PostMapping("/pokemons")
//     public Pokemon createPokemon(@RequestBody Pokemon pokemon) {
//         return pokemon;
//     }

//     /**
//      * Receives an updated pokemon object and returns it.
//      * In a real scenario, this would update the existing record in the database.
//      * PUT /pokemons/{id}
//      */
//     @PutMapping("/pokemons/{id}")
//     public Pokemon updatePokemon(@PathVariable int id, @RequestBody Pokemon pokemon) {
//         return pokemon;
//     }

//     /**
//      * Deletes a pokemon by its ID.
//      * In a real scenario, this would remove the record from the database.
//      * DELETE /pokemons/{id}
//      */
//     @DeleteMapping("/pokemons/{id}")
//     public String deletePokemon(@PathVariable int id) {
//         return "Pokemon with id " + id + " deleted";
//     }

// }


package com.tuapp.api;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * REST controller that handles HTTP requests for the Pokemon resource.
 * Uses PokemonRepository to persist data in PostgreSQL.
 */
@RestController
public class PokemonController {

    private final PokemonRepository repository;

    // Spring automatically injects the repository here
    public PokemonController(PokemonRepository repository) {
        this.repository = repository;
    }

    /**
     * Returns a list of all pokemons from the database.
     * GET /pokemons
     */
    @GetMapping("/pokemons")
    public List<Pokemon> getPokemons() {
        return repository.findAll();
    }

    /**
     * Returns a single pokemon by its ID.
     * Returns null if not found.
     * GET /pokemons/{id}
     */
    @GetMapping("/pokemons/{id}")
    public Pokemon getPokemonById(@PathVariable int id) {
        return repository.findById(id).orElse(null);
    }

    /**
     * Saves a new pokemon to the database.
     * POST /pokemons
     */
    @PostMapping("/pokemons")
    public Pokemon createPokemon(@RequestBody Pokemon pokemon) {
        return repository.save(pokemon);
    }

    /**
     * Updates an existing pokemon in the database.
     * PUT /pokemons/{id}
     */
    @PutMapping("/pokemons/{id}")
    public Pokemon updatePokemon(@PathVariable int id, @RequestBody Pokemon pokemon) {
        pokemon.setId(id);
        return repository.save(pokemon);
    }

    /**
     * Deletes a pokemon from the database by its ID.
     * DELETE /pokemons/{id}
     */
    @DeleteMapping("/pokemons/{id}")
    public String deletePokemon(@PathVariable int id) {
        repository.deleteById(id);
        return "Pokemon with id " + id + " deleted";
    }

}