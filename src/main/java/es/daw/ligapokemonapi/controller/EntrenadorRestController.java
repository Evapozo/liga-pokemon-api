package es.daw.ligapokemonapi.controller;

import es.daw.ligapokemonapi.dto.EntrenadorResponse;
import es.daw.ligapokemonapi.dto.PokemonResponse;
import es.daw.ligapokemonapi.entity.Entrenador;
import es.daw.ligapokemonapi.entity.Pokemon;
import es.daw.ligapokemonapi.mapper.EntrenadorMapper;
import es.daw.ligapokemonapi.mapper.PokemonMapper;
import es.daw.ligapokemonapi.service.EntrenadorService;
import es.daw.ligapokemonapi.service.PokemonService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/v1/entrenadores")
@RequiredArgsConstructor //inyeccion por constructor.
public class EntrenadorRestController {

    private final EntrenadorService entrenadorService;
    private final EntrenadorMapper entrenadorMapper;
    //RETO 2.
    private final PokemonService pokemonService;
    private final PokemonMapper pokemonMapper;

    @GetMapping
    public ResponseEntity<List<EntrenadorResponse>> listar() {

        //FORMA 1 Imperativo
//        List<EntrenadorResponse> respuesta = new ArrayList<>();
//        for (Entrenador entrenador : entrenadorService.listar()) {
//            respuesta.add(entrenadorMapper.toDto(entrenador));
//        }
//        //No devolver directamente la entidad, sino un DTO. No se devuelve la entidad porque puede tener
//        // //relaciones con otras entidades y se puede generar un bucle infinito.
//        return ResponseEntity.ok(respuesta);
//    }
//    //FORMA 2 Imperativo con lambda
//    esto da error porque no se puede mapear un stream a un ResponseEntity.
//    Se puede mapear a una lista y luego devolverla.

        List<EntrenadorResponse> respuesta = new ArrayList<>();
        entrenadorService.listar().forEach(entrenador ->
                respuesta.add(entrenadorMapper.toDto(entrenador))
        );
        return ResponseEntity.ok(respuesta);
    }
    //RETO 1: Añade GET /api/v1/entrenadores/{id}, que devuelva 500 de momento si el entrenador no existe.
    @GetMapping("/{id}")
    public ResponseEntity<EntrenadorResponse> findById(@PathVariable("id") Long id) {
        //lo da jpa no hace falta crear en el repository findById, ya que lo hereda de JpaRepository
        //si ciudad
//       return ResponseEntity.ok(entrenadorMapper.toDto(entrenadorService.findById(id).get()
//        ));
        return entrenadorService.buscarPorId(id)
                .map(entrenador -> ResponseEntity.ok(entrenadorMapper.toDto(entrenador)))
                .orElse(ResponseEntity.notFound().build());
    }

    //RETO 2: Añade GET /api/v1/entrenadores/{id}/pokemon con los Pokémon de un entrenador. Fíjate en la URL: es un subrecurso
    // (regla 3 de API-REST.md). Pista: puedes añadir a PokemonRepository un método List<Pokemon> findByEntrenadorId(Long entrenadorId).
    //api/v1/pokemon/entrenador/{id} no cumple la semantica REST.
    @GetMapping("/{id}/pokemon")
    public ResponseEntity<List<PokemonResponse>> listarPokemonByEntrenadorId(@PathVariable("id") Long idEntrenador) {
        List<PokemonResponse> respuesta = new ArrayList<>();

        pokemonService.listarPorEntrenadorId(idEntrenador).forEach(pokemon -> {
            respuesta.add(pokemonMapper.toDto(pokemon));
        });
        return ResponseEntity.ok(respuesta);

    }

    //RETOS PASO 3 PUNTO 2 Semantica mal pero funciona
    @GetMapping("/{id}")
    public ResponseEntity<List<PokemonResponse>> listarEntrenadorPorId(@PathVariable("id") Long id) {
        List<Pokemon> entidadesPokemon = pokemonService.listarPorEntrenadorId(id);
        List<PokemonResponse> respuesta = new ArrayList<>();

        entidadesPokemon.forEach(pokemon -> {
            respuesta.add(pokemonMapper.toDto(pokemon));
        });
        return ResponseEntity.ok(respuesta);

    }
}
