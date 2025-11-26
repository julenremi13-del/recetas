package com.recetas.recetas.controller;

import com.recetas.recetas.db.dto.AemetPrediccionDiariaDTO;
import com.recetas.recetas.db.dto.AemetRespuestaInicialDTO;
import com.recetas.recetas.db.service.AemetService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class TiempoController {

    @Autowired
    private AemetService aemetService;

    @GetMapping("/tiempo")
    public String tiempo(Model model) {

        // Código del municipio (Madrid como ejemplo es el 28079. El de Pamplona es el 31190)
        String codMunicipio = "31190";

        // Primera petición: obtener URL de datos
        AemetRespuestaInicialDTO respuestaInicial =
                aemetService.obtenerUrlDeDatos(codMunicipio);

        if (respuestaInicial == null || respuestaInicial.getDatos() == null) {
            model.addAttribute("error", "No se pudo obtener datos de AEMET.");
            return "tiempo";
        }

        // Segunda petición: obtener datos reales
        AemetPrediccionDiariaDTO prediccion =
                aemetService.obtenerPrediccion(respuestaInicial.getDatos());

        if (prediccion == null || prediccion.getPrediccion() == null) {
            model.addAttribute("error", "Respuesta inválida de AEMET.");
            return "tiempo";
        }

        try {
            // Acceso al JSON usando JsonNode
            var nodoPrediccion = prediccion.getPrediccion();
            var dia0 = nodoPrediccion.get("dia").get(0);

            // Extraer temperaturas
            String tempMax = dia0.get("temperatura").get("maxima").asText();
            String tempMin = dia0.get("temperatura").get("minima").asText();

            // Añadir al modelo para Thymeleaf
            model.addAttribute("temp_max", tempMax);
            model.addAttribute("temp_min", tempMin);

        } catch (Exception e) {
            model.addAttribute("error", "No se pudo interpretar la predicción de AEMET.");
        }

        return "tiempo";
    }
}
