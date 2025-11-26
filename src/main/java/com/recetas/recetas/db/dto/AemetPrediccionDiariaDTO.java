package com.recetas.recetas.db.dto;

import com.fasterxml.jackson.databind.JsonNode;

public class AemetPrediccionDiariaDTO {
// Campos directos contenidos en el objeto inicial

    // origen no lo guardo
    private String elaborado;
    private String nombre;
    private String provincia;

    // --- Campo complejo que NO se mapea ---
    // Jackson (librería JSON de Spring) meterá aquí el objeto JSON "prediccion" completo
    private JsonNode prediccion;

    // id no lo guardo
    // version no lo guardo

    public String getElaborado() {
        return elaborado;
    }

    public void setElaborado(String elaborado) {
        this.elaborado = elaborado;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getProvincia() {
        return provincia;
    }

    public void setProvincia(String provincia) {
        this.provincia = provincia;
    }

    public JsonNode getPrediccion() {
        return prediccion;
    }

    public void setPrediccion(JsonNode prediccion) {
        this.prediccion = prediccion;
    }
}
