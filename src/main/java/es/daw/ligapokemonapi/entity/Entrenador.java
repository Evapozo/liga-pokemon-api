package es.daw.ligapokemonapi.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

/**
 * Clase que representa un Entrenador en la aplicación.
 * entidad del lado uno a muchos con la entidad Pokemon.
 */
@Entity
@Table(name = "entrenador")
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

    @Column(nullable = false, length = 50)
    private String ciudad;

    @OneToMany(mappedBy = "entrenador")
    @Builder.Default
    private List<Pokemon> pokemon = new ArrayList<>();
}
