package es.daw.ligapokemonapi.dto;

import jakarta.validation.constraints.*;
//4.1
    public record PokemonRequest(

            //No tiene id: del id se encarga la base de datos, no es necesario ponerlo en el request

            @NotBlank(message = "La especie es obligatoria")
            @Size(max = 50, message = "La especie no puede superar los 50 caracteres")
            String especie,

            //no es obligatorio.
            @Size(max = 50, message = "El apodo no puede superar los 50 caracteres")
            String apodo,

            @NotNull(message = "El nivel es obligatorio")
            @Min(value = 1, message = "El nivel mínimo es 1")
            @Max(value = 100, message = "El nivel máximo es 100")
            Integer nivel,

            @NotNull(message = "El entrenador es obligatorio")
            Long entrenadorId)
    {
    }

