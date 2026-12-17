package es.daw.ligapokemonapi.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

/**
 * Entity solo se comunica con la bd
 * Clase que representa un Entrenador en la aplicación.
 * entidad del lado uno a muchos con la entidad Pokemon.
 */
@Entity
@Table(name = "entrenador") //entrenador-liga etiquetas jpa
//etiquetas de lombok
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Entrenador {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) //autoincrement
    private Long id;

    @Column(nullable = false, unique = true, length = 50)
    private String nombre;

    @Column(nullable = false, length = 50) //(name = "nombre")
    private String ciudad;

    //es LAZY por defecto. (enum)
    @OneToMany(fetch = FetchType.LAZY, mappedBy = "entrenador")
    @Builder.Default // el valor por defecto lo mantenga
    //para cualquier atributo que este incializado
    private List<Pokemon> pokemon = new ArrayList<>();


    // ------------- MÉTODOS HELPER -----------
    // BIDIRECCIONALIDAD.
    // EL ENTRENADOR CONOCE AL POKEMON QUE ENTRENA
    // EL POKEMON SABE QUE ENTRENADOR LE ENTRENA
    // En Entrenador bidireccional, para que se mantenga la consistencia de la relación, hay que actualizar ambos lados de la relación.
    public void addPokemon(Pokemon pokemon) {
        pokemon.setEntrenador(this);    // lado propietario: esto es lo que se guarda
        this.pokemon.add(pokemon);      // lado inverso: para que Java esté sincronizado
    }

    public void removePokemon(Pokemon pokemon) {
        this.pokemon.remove(pokemon);
        pokemon.setEntrenador(null);
    }
}
