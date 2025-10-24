package ni.edu.uam.uam_app.modelo;
import lombok.Getter;
import lombok.Setter;
import org.openxava.annotations.Required;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import java.time.LocalDate;

@Entity
@Getter
@Setter

public class Estudiante {
    @Id
    private String cif;
    @Column(name = "Nombres" , length = 30, nullable = false)
    @Required("Nombre no puede quedar vacio...")
    private String nombre;
    @Column(name = "Apellidos" , length = 30, nullable = false)
    @Required("Apellido no puede quedar vacio...")
    private String apellido;
    LocalDate fechaNac;
}
