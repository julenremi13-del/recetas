package com.recetas.recetas.db.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.recetas.recetas.db.dto.AemetPrediccionDiariaDTO;
import com.recetas.recetas.db.dto.AemetRespuestaInicialDTO;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;

import static com.recetas.recetas.constants.AemetConstants.URL_PREDICCION_MUNICIPIOS;

@Service
public class AemetService {
    private static final Logger logger = LogManager.getLogger(AemetService.class);

    @Autowired
    private RestTemplate restTemplate;

    // Inyectamos el "parseador" de JSON de Spring
    @Autowired
    private ObjectMapper objectMapper;

    // Importados los valores del application.properties
    @Value("${aemet.api.base-url}")
    private String baseUrl;

    @Value("${aemet.api.key}")
    private String apiKey;

    public AemetRespuestaInicialDTO obtenerUrlDeDatos(String codMunicipio) {
        String urlPeticionInicial = baseUrl + URL_PREDICCION_MUNICIPIOS + codMunicipio;

        HttpHeaders headers = new HttpHeaders();
        headers.setAccept(List.of(MediaType.APPLICATION_JSON));
        headers.set("api_key", apiKey);
        HttpEntity<String> entity = new HttpEntity<>("parameters", headers);

        ResponseEntity<AemetRespuestaInicialDTO> respuestaInicial;
        try {
            respuestaInicial = restTemplate.exchange(
                    urlPeticionInicial,
                    HttpMethod.GET,
                    entity,
                    AemetRespuestaInicialDTO.class
            );
        } catch (Exception e) {
            logger.error("Error al hacer la petición inicial a AEMET", e);
            return null;
        }

        return respuestaInicial.getBody();
    }

    public AemetPrediccionDiariaDTO obtenerPrediccion(String url) {
        HttpHeaders headers = new HttpHeaders();
        headers.setAccept(List.of(MediaType.APPLICATION_JSON));
        headers.set("api_key", apiKey);
        HttpEntity<String> entity = new HttpEntity<>("parameters", headers);

        ResponseEntity<String> respuestaFinal;
        try {
            respuestaFinal = restTemplate.exchange(
                    url,
                    HttpMethod.GET,
                    entity,
                    String.class
            );
        } catch (Exception e) {
            logger.error("Error al hacer la petición de datos a AEMET");
            throw new RuntimeException(e);
        }

        if (respuestaFinal.getBody() == null) return null;

        String jsonRespuesta = respuestaFinal.getBody();

        /*
        System.out.println("--- Respuesta CRUDA de AEMET ---");
        System.out.println(jsonRespuesta);
        System.out.println("----------------------------------");
        */

        // PARSEO MANUAL (usando la librería Jackson incluída por defecto en Spring)
        // Ahora le decimos a nuestro "parser" (ObjectMapper) que convierta
        // ese String en nuestra clase DTO.
        AemetPrediccionDiariaDTO[] predicciones;
        try {
            predicciones = objectMapper.readValue(
                    jsonRespuesta, // El String que acabamos de recibir
                    AemetPrediccionDiariaDTO[].class // La clase a la que queremos convertirlo
                    // CUIDADO: devuelve un array y de ahí las llaves de array
            );
        } catch (JsonProcessingException e) {
            logger.error("JSON de AEMET mal formado");
            throw new RuntimeException(e);
        }

        if (predicciones == null || predicciones.length == 0) {
            logger.warn("Respuesta de AEMET vacía");
            return null;
        }

        // Devolvemos el primer elemento (es el único en esta petición)
        return predicciones[0];
    }
}
