package es.daw.ligapokemonapi.repository;

import es.daw.ligapokemonapi.entity.Entrenador;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repositorio para la entidad Entrenador.
 * Proporciona métodos CRUD y consultas personalizadas para la entidad Entrenador.
 * Ya trae findAll(), findById(), save(), deleteById(), existsById(), count()...
 */
@Repository // no es necesario
public interface EntrenadorRepository extends JpaRepository<Entrenador, Long> {
    //sin necesidad de montar query, spring data jpa genera la query a partir del nombre del método.
    // List<Entrenador> findByCiudadAndNombre(String ciudad, String nombre);

    //PENDIENTE!! Usar consulta derivada para buscar un entrenador por nombre
    //public abstract TODOS!!!
    //boolean existsByName(String name);
}
