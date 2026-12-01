package es.daw.ligapokemonapi.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "rol")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@EqualsAndHashCode(onlyExplicitlyIncluded = true)//con la clave natural, nombre que es unica.
// si no pones el parentesis, se genera un hashcode con todos los atributos de la clase, y si cambias el nombre del rol, cambia el hashcode y no lo encuentra en la base de datos.
// no se utiliza el autoincrement para esto. coge aquellos donde este Include
public class Rol {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 20)
    @EqualsAndHashCode.Include
    private String nombre;
}
