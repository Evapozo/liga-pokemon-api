package es.daw.ligapokemonapi.repository;

import es.daw.ligapokemonapi.entity.Entrenador;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repositorio para la entidad Entrenador.
 * Proporciona métodos CRUD y consultas personalizadas para la entidad Entrenador.
 * Ya trae findAll(), findById(), save(), deleteById(), existsById(), count()...
 */
@Repository // no es necesario
public interface EntrenadorRepository extends JpaRepository<Entrenador, Long> {

}
