package es.daw.ligapokemonapi.mapper;

import es.daw.ligapokemonapi.dto.EntrenadorRequest;
import es.daw.ligapokemonapi.dto.EntrenadorResponse;
import es.daw.ligapokemonapi.entity.Entrenador;
import org.springframework.stereotype.Component;

@Component
public class EntrenadorMapper {

    public EntrenadorResponse toDto(Entrenador entrenador) {
        return new EntrenadorResponse(
                entrenador.getId(),
                entrenador.getNombre(),
                entrenador.getCiudad(),
                entrenador.getPokemon().size()); //"numPokemon"
    }

    public Entrenador toEntity(EntrenadorRequest request) {
        return Entrenador.builder() //si usas builder no se usa new
                .nombre(request.nombre().trim())
                .ciudad(request.ciudad().trim())
                .build();
    }
}
