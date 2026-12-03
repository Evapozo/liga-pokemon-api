package es.daw.ligapokemonapi.service;

import es.daw.ligapokemonapi.entity.Entrenador;
import es.daw.ligapokemonapi.repository.EntrenadorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class EntrenadorService {

    private final EntrenadorRepository entrenadorRepository;

    public List<Entrenador> listar() {

        return entrenadorRepository.findAll();
    }
    public  Optional<Entrenador> buscarPorId(Long id) {
        return Optional.of(entrenadorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Entrenador no encontrado con id: " + id))
        );
    }
}
