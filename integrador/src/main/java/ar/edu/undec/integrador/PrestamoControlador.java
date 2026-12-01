package ar.edu.undec.integrador;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.util.NoSuchElementException;
import java.util.List;
import java.util.Map;
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/prestamos")
public class PrestamoControlador {
    private final PrestamoServicio prestamoServicio;

    public PrestamoControlador(PrestamoServicio prestamoServicio) {
        this.prestamoServicio = prestamoServicio;
    }

    // GET /api/prestamos  → listar todos
    @GetMapping
    public ResponseEntity<List<Prestamo>> listarPrestamos() {
        return ResponseEntity.ok(prestamoServicio.listarTodos());
    }

    // GET /api/prestamos/{id}  → buscar por id
    @GetMapping("/{id}")
    public ResponseEntity<?> buscarPrestamo(@PathVariable Long id) {
        Prestamo prestamo = prestamoServicio.buscarPorId(id);
        if (prestamo == null) {
            throw new NoSuchElementException("Préstamo no encontrado");
        }
        return ResponseEntity.ok(prestamo);
    }

    // POST /api/prestamos  → crear
    @PostMapping
    public ResponseEntity<?> crear(@Valid @RequestBody Prestamo nuevoPrestamo) {
            Prestamo prestamoCreado = prestamoServicio.crearPrestamo(nuevoPrestamo);
            return new ResponseEntity<>(prestamoCreado, HttpStatus.CREATED);
    }


    // PATCH /api/prestamos/{id}/renovar  → +7 días
    @PatchMapping("/{id}/renovar")
    public ResponseEntity<?> renovarPrestamo(@PathVariable Long id) {
            Prestamo prestamoRenovado = prestamoServicio.renovarPrestamo(id);
            return ResponseEntity.ok(prestamoRenovado);
        }

    // PATCH /api/prestamos/{id}/devolver  → marcar devuelto
    @PatchMapping("/{id}/estado")
    public ResponseEntity<?> cambiarEstadoPrestamo(@PathVariable Long id, @RequestBody Map<String, String>cuerpo) {
            Prestamo prestamoDevuelto = prestamoServicio.devolverPrestamo(id);
            return ResponseEntity.ok(prestamoDevuelto);
        }
    }