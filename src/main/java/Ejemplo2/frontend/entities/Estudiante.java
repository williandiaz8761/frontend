package Ejemplo2.frontend.entities;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import lombok.*;


@Data // Genera getters, setters, equals, hashCode y toString
@AllArgsConstructor
@NoArgsConstructor
public class Estudiante {

    Integer idEstudiante;

    private String nombres;

    private String apellidos;

    private String programa;

    private String identificacion;

    private String email;

    private String celular;

    private String direccion;

    private Date fechaIngreso;

    private Date fechaNacimiento;

    private List<CursoEstudiante> estudianteCursos = new ArrayList<>();

}
