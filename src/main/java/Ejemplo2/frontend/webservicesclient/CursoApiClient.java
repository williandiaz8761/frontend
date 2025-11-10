package Ejemplo2.frontend.webservicesclient;

import Ejemplo2.frontend.DTOs.CursoDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@FeignClient(name="curso-api-client", url="${api.estudiantes.base-url:http://localhost:8090/ejemplo}")
public interface CursoApiClient {

    @GetMapping("/cursos")
    List<CursoDTO> getCursos();
}
