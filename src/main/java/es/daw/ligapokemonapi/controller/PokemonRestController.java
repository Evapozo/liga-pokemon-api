package es.daw.ligapokemonapi.controller;

import es.daw.ligapokemonapi.dto.PokemonRequest;
import es.daw.ligapokemonapi.dto.PokemonResponse;
import es.daw.ligapokemonapi.entity.Pokemon;
import es.daw.ligapokemonapi.mapper.PokemonMapper;
import es.daw.ligapokemonapi.service.PokemonService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/v1/pokemon")
@RequiredArgsConstructor
public class PokemonRestController {

    private final PokemonService pokemonService;
    private final PokemonMapper pokemonMapper;

    @GetMapping
    public ResponseEntity<List<PokemonResponse>> listar() {
        List<PokemonResponse> respuesta = new ArrayList<>();
//        for (Pokemon pokemon : pokemonService.listar()) {
//            respuesta.add(pokemonMapper.toDto(pokemon));
//        }
        pokemonService.listar().forEach(pokemon -> {
                respuesta.add(pokemonMapper.toDto(pokemon));
        });

        return ResponseEntity.ok(respuesta);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PokemonResponse> buscar(@PathVariable Long id) {
        return ResponseEntity.ok(pokemonMapper.toDto(pokemonService.buscarPorId(id)));
    }

    @PostMapping
    public ResponseEntity<PokemonResponse> capturar(@Valid @RequestBody PokemonRequest pokemonRequest) {
        //1. Convertir el dto PokemonRequest en Entity Pokemon
        Pokemon pokemon = pokemonMapper.toEntity(pokemonRequest);

        //2. Capturar y me devuelve el objeto capturado
        Pokemon capturado = pokemonService.capturar(pokemon, pokemonRequest.entrenadorId());
        //es un record no se accede por getters
        return ResponseEntity.status(HttpStatus.CREATED).body(pokemonMapper.toDto(capturado));
    }

}