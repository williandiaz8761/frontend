package Ejemplo2.frontend.entities;


import java.time.LocalDateTime;
import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class CursoEstudiante {

    private Integer idEstudianteCurso;

    private String semestre;

    private LocalDateTime fechaMatricula;

    private Curso curso;

    private Estudiante estudiante;

    public CursoEstudiante(Curso curso, Estudiante estudiante) {
        this.curso = curso;
        this.estudiante = estudiante;
        this.fechaMatricula = LocalDateTime.now();
    }

}
