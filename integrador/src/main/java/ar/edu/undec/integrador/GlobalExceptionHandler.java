package ar.edu.undec.integrador;
import java.util.HashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

@RestControllerAdvice 
public class GlobalExceptionHandler {
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ProblemDetail> handleValidationExceptions(MethodArgumentNotValidException ex) {
        Map<String, String> errores = new HashMap<>();
        ex.getBindingResult().getAllErrors().forEach((error) -> {
                String nombreCampo = ((FieldError) error).getField();
                String mensaje = error.getDefaultMessage();
                errores.put(nombreCampo, mensaje);
            });
            ProblemDetail pd =  ProblemDetail.forStatusAndDetail(
                HttpStatus.BAD_REQUEST,
                "La petición tiene errores"
            );
            pd.setTitle("Datos inválidos");
            // Map<String, Object> props = pd.getProperties();
            // props.put("errores, errores");
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(pd);
        }
            @ExceptionHandler(MethodArgumentTypeMismatchException.class)
            public ResponseEntity<ProblemDetail> handleTypeMismatch(MethodArgumentTypeMismatchException ex) {
                ProblemDetail pd = ProblemDetail.forStatusAndDetail(
                    HttpStatus.BAD_REQUEST,
                    "El parámtro " + ex.getName() + " tiene un formato inválido"
                );
                pd.setTitle("Parámtro inválido");
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(pd);
            }
            @ExceptionHandler(HttpMessageNotReadableException.class)
                public ResponseEntity<ProblemDetail>handleNotReadable(HttpMessageNotReadableException ex) {
                    ProblemDetail pd = ProblemDetail.forStatusAndDetail(
                        HttpStatus.BAD_REQUEST,
                        "El cuerpo de la peticion no es un JSON válido"
                    );
                    pd.setTitle("JSON mal formado");
                    return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(pd);
                }
            @ExceptionHandler(NoSuchElementException.class)
            public ResponseEntity<ProblemDetail> handleNotFound(NoSuchElementException ex) {
                String detalle = ex.getMessage() != null ? ex.getMessage() : "Recurso no encontrado";
                ProblemDetail pd = ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, detalle);
                pd.setTitle("No encontrado");
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(pd);
            }
            @ExceptionHandler(IllegalStateException.class)
            public ResponseEntity<ProblemDetail> handleConflict(IllegalStateException ex) {
                String detalle = ex.getMessage() != null ? ex.getMessage() : "Conflicto con la regla de negocio";
                ProblemDetail pd =  ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, detalle);
                pd.setTitle("Conflicto");
                return ResponseEntity.status(HttpStatus.CONFLICT).body(pd);
            }
            }
