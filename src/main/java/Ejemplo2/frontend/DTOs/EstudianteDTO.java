package Ejemplo2.frontend.DTOs;

import lombok.Builder;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
@Builder
public class EstudianteDTO {

    private Integer idEstudiante;

    private String nombres;

    private String apellidos;

    private String programa;

    private String cedula;

    private String correoElectronico;

    private String telefono;

    private String direccion;

    private Date fechaIngreso;

    private Date fechaNacimiento;

    private List<CursoDTO> cursos;
}
