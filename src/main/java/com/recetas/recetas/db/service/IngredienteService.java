package com.recetas.recetas.db.service;

import com.recetas.recetas.db.dao.IngredienteDAO;
import com.recetas.recetas.db.model.Ingrediente;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class IngredienteService {

    @Autowired
    private IngredienteDAO ingredienteDAO;

    // LISTAR TODOS
    public List<Ingrediente> listarTodos() {
        return ingredienteDAO.findAll();
    }

    // BUSCAR POR ID
    public Ingrediente buscarPorId(Integer id) {
        return ingredienteDAO.findById(id).orElse(null);
    }

    // GUARDAR (CREAR O ACTUALIZAR)
    public void guardar(Ingrediente ingrediente) {
        ingredienteDAO.save(ingrediente);
    }

    // BORRAR
    public void borrar(Integer id) {
        ingredienteDAO.deleteById(id);
    }
}

