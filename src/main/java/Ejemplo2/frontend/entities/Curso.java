package Ejemplo2.frontend.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.ArrayList;
import java.util.List;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Curso {
  int idCurso;

  String nombre;

  String descripcion;

  String codigo;

  private List<CursoEstudiante> estudianteCursos = new ArrayList<>();

}
