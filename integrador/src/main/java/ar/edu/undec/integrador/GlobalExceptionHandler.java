package ar.edu.undec.integrador;
import java.util.HashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice 
public class GlobalExceptionHandler {
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleValidationExceptions(MethodArgumentNotValidException ex) {
        Map<String, String> errores = new HashMap<>();
        ex.getBindingResult().getAllErrors().forEach((error) -> {
                String nombreCampo = ((FieldError) error).getField();
                String mensaje = error.getDefaultMessage();
                errores.put(nombreCampo, mensaje);
            });
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errores);
            }
            @ExceptionHandler(NoSuchElementException.class)
            public ResponseEntity<Map<String, String>> handleNotFound(NoSuchElementException ex) {
                Map<String, String> body = new HashMap<>();
                body.put("error", ex.getMessage() != null? ex.getMessage(): "Recurso no encontrado");
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(body);
                }
                @ExceptionHandler(IllegalStateException.class)
                public ResponseEntity<Map<String, String>>handleConflict(IllegalStateException ex) {
                    Map<String, String> body = new HashMap<>();
                        body.put("error", ex.getMessage() != null ? ex.getMessage() : "Conflicto con la regla de negocio");
                        return ResponseEntity.status(HttpStatus.CONFLICT). body(body);
                    }
                }