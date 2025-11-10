package Ejemplo2.frontend.webservicesclient;

import Ejemplo2.frontend.DTOs.EstudianteDTO;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Service
public class EstudianteApiClient {
    private final RestTemplate restTemplate;

    @Value("${api.estudiantes.base-url:http://localhost:8090/ejemplo}")
    private String baseUrl;

    public EstudianteApiClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public List<EstudianteDTO> getEstudiantes(){
        String url = baseUrl + "/estudiantes";
        EstudianteDTO[] estudiantesArray = restTemplate.getForObject(url, EstudianteDTO[].class);
        return List.of(estudiantesArray);
    }

}
