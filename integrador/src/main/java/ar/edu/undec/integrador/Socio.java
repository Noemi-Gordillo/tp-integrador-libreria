package ar.edu.undec.integrador;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
public class Socio {
    private Long id;
    @NotBlank(message = "El nombre es obligatorio")
    private String nombre;
    @NotBlank(message = "El apellido es obligatorio")
    private String apellido;
    @Email(message = "Debe ser un formato de correo electrónico válido")
    @NotBlank(message = "El email es obligatorio")
    private String email;
    private boolean tieneMultaSinPagar;

    public Socio() {
    }

    public Socio(Long id, String nombre, String apellido, String email) {
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
        this.email = email;
        this.tieneMultaSinPagar = false;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public boolean tieneMultaSinPagar() {
        return tieneMultaSinPagar;
    }

    public void setTieneMultaSinPagar(boolean tieneMultaSinPagar) {
        this.tieneMultaSinPagar = tieneMultaSinPagar;
    }
        public String getApellido() {
            return apellido;
    }
        public void setApellido(String apellido) {
            this.apellido = apellido;
}
}