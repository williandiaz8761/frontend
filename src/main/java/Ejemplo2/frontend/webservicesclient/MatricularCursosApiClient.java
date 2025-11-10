package Ejemplo2.frontend.webservicesclient;

import Ejemplo2.frontend.entities.CursoEstudiante;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name="matricular-api-client", url="${api.estudiantes.base-url:http://localhost:8090/ejemplo}")
public interface MatricularCursosApiClient {

    @PostMapping("/cursos/matricular")
    CursoEstudiante matricularCurso(@RequestParam int idEstudiante, @RequestParam int idCurso);
}
