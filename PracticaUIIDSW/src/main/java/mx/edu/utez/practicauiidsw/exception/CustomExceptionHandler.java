package mx.edu.utez.practicauiidsw.exception;

import org.apache.coyote.Response;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Map;

@RestControllerAdvice
public class CustomExceptionHandler {

//    @ExceptionHandler(MethodArgumentNotValidException.class)
//    public ResponseEntity<Map<String,String>> recursoNoEncontrado(MethodArgumentNotValidException RecursoNoEncontradoException){
//        return ResponseEntity.status(HttpStatusCode.)
//
//    }


}
