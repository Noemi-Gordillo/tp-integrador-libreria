package ar.edu.undec.integrador;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.NoSuchElementException;
import jakarta.validation.Valid;
@RestController
@RequestMapping("/api/libros")
public class LibroControlador {
    private final LibroRepositoryImp libroRepository;
    public LibroControlador(LibroRepositoryImp libroRepository) 
{
    this.libroRepository = libroRepository;
}
@GetMapping
public ResponseEntity<List<Libro>> listarLibros(@RequestParam(required = false) Boolean disponible) {
    if (disponible != null && disponible) {
        List<Libro>librosDisponibles=
            libroRepository.listarDisponible();
            return ResponseEntity.ok(librosDisponibles);
    }
    return ResponseEntity.ok(libroRepository.listarTodos());
}
@GetMapping("/{id}")
public ResponseEntity<Libro> buscarLibroPorId(@PathVariable Long id)
{
    Libro libroEncontrado = libroRepository.buscarPorId(id);
    if (libroEncontrado == null)
{
    throw new NoSuchElementException("Libro inexistente");
}
    return new ResponseEntity<>(libroEncontrado,HttpStatus.OK);
}
@PostMapping
public ResponseEntity<Object> crearLibro(@Valid @RequestBody Libro libro)
{
    Libro libroConMismoIsbn = libroRepository.buscarPorIsbn(libro.getIsbn());
    if (libroConMismoIsbn != null) {
        throw new IllegalStateException("El ISBN ya está registrado");
    }
    libroRepository.guardar(libro);
        return new ResponseEntity<>(libro,HttpStatus.CREATED); 
    }
    @PutMapping("/{id}")
    public ResponseEntity<Libro> modificarLibro(@PathVariable Long id, @Valid @RequestBody Libro libro)
    {
        Libro libroExistente = libroRepository.buscarPorId(id);
        if (libroExistente == null)
        {
            throw new NoSuchElementException("Libro inexistente");
        }
        libroRepository.guardar(libro);
        return new ResponseEntity<>(libro, HttpStatus.OK);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> borrarLibro(@PathVariable Long id)
    {
        Libro libroExistente = libroRepository.buscarPorId(id);
        if (libroExistente == null)
        {
            throw new NoSuchElementException("Libro inexistente");
        }
        libroRepository.borrar(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
} 