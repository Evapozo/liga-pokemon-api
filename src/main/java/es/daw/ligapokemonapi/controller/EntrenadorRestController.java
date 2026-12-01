package es.daw.ligapokemonapi.controller;

import es.daw.ligapokemonapi.dto.EntrenadorResponse;
import es.daw.ligapokemonapi.entity.Entrenador;
import es.daw.ligapokemonapi.mapper.EntrenadorMapper;
import es.daw.ligapokemonapi.service.EntrenadorService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/v1/entrenadores")
@RequiredArgsConstructor
public class EntrenadorRestController {

    private final EntrenadorService entrenadorService;
    private final EntrenadorMapper entrenadorMapper;

    @GetMapping
    public ResponseEntity<List<EntrenadorResponse>> listar() {

        //FORMA 1 Imperativo
        List<EntrenadorResponse> respuesta = new ArrayList<>();
        for (Entrenador entrenador : entrenadorService.listar()) {
            respuesta.add(entrenadorMapper.toDto(entrenador));
        }
        //No devolver directamente la entidad, sino un DTO. No se devuelve la entidad porque puede tener
        // //relaciones con otras entidades y se puede generar un bucle infinito.
        return ResponseEntity.ok(respuesta);
    }
//    //FORMA 2 Declarativo, esto da error porque no se puede mapear un stream a un ResponseEntity.
//    Se puede mapear a una lista y luego devolverla.
//    @RestController
//    @RequestMapping("/api/v1/entrenadores")
//    @RequiredArgsConstructor
//    public class EntrenadorRestController {
//
//        private final EntrenadorService entrenadorService;
//
//        @GetMapping
//        public ResponseEntity<List<Entrenador>> listar() {     // ← devolvemos la entidad
//            return ResponseEntity.ok(entrenadorService.listar());
//        }
//    }
}
