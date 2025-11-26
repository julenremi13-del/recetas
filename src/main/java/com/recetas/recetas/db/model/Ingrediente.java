package com.recetas.recetas.db.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Ingrediente {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer IdIngrediente;

    @NotBlank(message = "El nombre del ingrediente no puede estar vacío")
    @Size(min = 2, max = 100, message = "El nombre debe tener entre 2 y 100 caracteres")
    private String nombre;

    @OneToMany(mappedBy = "ingrediente", cascade = CascadeType.ALL)
    private List<RecetaIngrediente> recetas = new ArrayList<>();

    public Ingrediente() {}

    public Ingrediente(Integer idIngrediente, String nombre) {
        this.IdIngrediente = idIngrediente;
        this.nombre = nombre;
    }

    public Integer getIdIngrediente() {
        return IdIngrediente;
    }

    public void setIdIngrediente(Integer idIngrediente) {
        IdIngrediente = idIngrediente;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public List<RecetaIngrediente> getRecetas() {
        return recetas;
    }

    public void setRecetas(List<RecetaIngrediente> recetas) {
        this.recetas = recetas;
    }
}
