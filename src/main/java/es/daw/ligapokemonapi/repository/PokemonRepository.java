package es.daw.ligapokemonapi.repository;

import es.daw.ligapokemonapi.entity.Pokemon;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PokemonRepository extends JpaRepository<Pokemon, Long> {
    //PENDIENTE métodos específicos
    //RETO 2.
    public List<Pokemon> findByEntrenadorId(Long entrenadorId);

    //CONSULTAS DERIVADAS
    boolean  existsByEntrenadorId(Long entrenadorId);
}
