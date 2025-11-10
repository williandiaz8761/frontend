package Ejemplo2.frontend.controller;

import Ejemplo2.frontend.DTOs.CursoDTO;
import Ejemplo2.frontend.DTOs.EstudianteDTO;
import Ejemplo2.frontend.entities.CursoEstudiante;
import Ejemplo2.frontend.webservicesclient.CursoApiClient;
import Ejemplo2.frontend.webservicesclient.EstudianteApiClient;
import Ejemplo2.frontend.webservicesclient.MatricularCursosApiClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class PruebaClient {
    @Autowired
    private EstudianteApiClient estudianteApiClient;

    @Autowired
    private CursoApiClient cursoApiClient;

    @Autowired
    private MatricularCursosApiClient matricularCursoApiClient;


    @GetMapping("/estudiantes")
    public List<EstudianteDTO> getEstudiantes(){
        List<EstudianteDTO> estudiantes = estudianteApiClient.getEstudiantes();
        for(EstudianteDTO e : estudiantes) {
            System.out.println(e);
        }
        return estudiantes;
    }

    @GetMapping("/cursos")
    public List<CursoDTO> getCursos(){
        return  cursoApiClient.getCursos();
    }

    @GetMapping("/matricular")
    public CursoEstudiante matricular(@RequestParam int idEstudiante, @RequestParam int idCurso){
        return  matricularCursoApiClient.matricularCurso(idEstudiante, idCurso);
    }

}
