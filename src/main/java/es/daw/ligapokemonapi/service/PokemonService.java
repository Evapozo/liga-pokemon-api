package es.daw.ligapokemonapi.service;

import es.daw.ligapokemonapi.entity.Entrenador;
import es.daw.ligapokemonapi.entity.Pokemon;
import es.daw.ligapokemonapi.exception.RecursoNoEncontradoException;
import es.daw.ligapokemonapi.repository.EntrenadorRepository;
import es.daw.ligapokemonapi.repository.PokemonRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.jpa.repository.support.SimpleJpaRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
//un controlador no usa el repositorio directamente  
@Service
@RequiredArgsConstructor
public class PokemonService {

    private final PokemonRepository pokemonRepository;
    private final EntrenadorRepository entrenadorRepository;

    public List<Pokemon> listar() {
        return pokemonRepository.findAll();
    }

    public Pokemon buscarPorId(Long id) {
        return pokemonRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("No existe el Pokémon con id " + id));
    }
    //RETO 2.
    public List<Pokemon> listarPorEntrenadorId(Long entrenadorId) {
        //1. Compobar que el id del entrenador existe, el metodo lo proporciona jpa
        if(!entrenadorRepository.existsById(entrenadorId)) {
            throw new RecursoNoEncontradoException("No existe el entrenador con id " + entrenadorId);
        }
        //2. Obtener del repositorio los datos, la lista de pokemon filtrado por id de entrenador.
        return pokemonRepository.findByEntrenadorId(entrenadorId);
    }

    public Pokemon capturar(Pokemon pokemon, Long entrenadorId) {
        Entrenador entrenador = entrenadorRepository.findById(entrenadorId)
                .orElseThrow(() -> new RecursoNoEncontradoException("No existe el entrenador con id " + entrenadorId));

        pokemon.setFechaCaptura(LocalDate.now());
        entrenador.addPokemon(pokemon);              // helper del paso 2.5
        return pokemonRepository.save(pokemon);
    }


}


