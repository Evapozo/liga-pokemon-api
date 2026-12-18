package es.daw.ligapokemonapi.service;

import es.daw.ligapokemonapi.dto.EntrenadorRequest;
import es.daw.ligapokemonapi.entity.Entrenador;
import es.daw.ligapokemonapi.exception.ConflictoException;
import es.daw.ligapokemonapi.exception.RecursoNoEncontradoException;
import es.daw.ligapokemonapi.repository.EntrenadorRepository;
import es.daw.ligapokemonapi.repository.PokemonRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class EntrenadorService {

    private final EntrenadorRepository entrenadorRepository;
    private final PokemonRepository pokemonRepository;

    public List<Entrenador> listar() {
        return entrenadorRepository.findAll();
    }

//    public Optional<Entrenador> buscarPorId(Long id) {
//        return Optional.of(entrenadorRepository.findById(id)
//                .orElseThrow(() -> new RecursoNoEncontradoException("No existe el entrenador con id "+id)
//                ));
//
//    }

    public Entrenador buscarPorId(Long id) {

         //----------- TRASTEANDO CON OPTIONAL -------------------
//        Optional<Entrenador> entrenadorOpt = entrenadorRepository.findById(id);
//        Entrenador entrenador = entrenadorOpt.get();
//        String cadena = entrenadorOpt.map(Entrenador::toString).get();
//        if (entrenadorOpt.isPresent()) {
//
//        }
//        if (entrenadorOpt.isEmpty()){}
        // ------------------------------------------


        return entrenadorRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("No existe el entrenador con id "+id)
                );
    }

    //RETO 1 paso 4
    public Entrenador crear(Entrenador entrenador) {

        return entrenadorRepository.save(entrenador);
    }

    //RETO 3 paso 4 -> mirar pq usa aqui request
    public Entrenador actualizar(Long id, EntrenadorRequest request) {
        Entrenador entrenador = buscarPorId(id);
        entrenador.setNombre(request.nombre().trim());
        entrenador.setCiudad(request.ciudad().trim());
        return entrenadorRepository.save(entrenador);
    }
    //RETO 4 paso 4
    public void eliminar(Long id) {
        Entrenador entrenador = buscarPorId(id);

        //Regla de negocio si el entrenador tiene pokemon capturados,propagar ConflictoException
        if (pokemonRepository.existsByEntrenadorId(id)) {
            throw new ConflictoException("No se puede eliminar el entrenador " + entrenador.getNombre() + " porque tiene pokemon capturados");
        }
        entrenadorRepository.delete(entrenador);
    }

}