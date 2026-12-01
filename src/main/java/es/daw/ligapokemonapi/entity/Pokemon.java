package es.daw.ligapokemonapi.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

/**
 * Clase que representa un Pokémon en la aplicación.
 * entidad del lado mucho a uno con la entidad Entrenador.
 */

@Entity
@Table(name = "pokemon")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Pokemon {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 50)
    private String especie;

    @Column(length = 50)
    private String apodo;

    @Column(nullable = false)
    private Integer nivel;

    @Column(nullable = false)
    private LocalDate fechaCaptura;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "entrenador_id") //FK hacia la entidad Entrenador
    private Entrenador entrenador;
}
