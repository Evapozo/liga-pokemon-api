package es.daw.ligapokemonapi.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND) //no rest controller advice: en lugar devolver 500 devuelve NOTFOUND 404
public class RecursoNoEncontradoException extends RuntimeException {


    public RecursoNoEncontradoException (String mensaje) {

        super(mensaje);
    }
}
