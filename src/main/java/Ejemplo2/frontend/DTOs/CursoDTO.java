package Ejemplo2.frontend.DTOs;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CursoDTO {
    int idCurso;

    String nombre;

    String descripcion;

    String codigo;
}
