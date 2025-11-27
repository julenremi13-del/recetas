package com.recetas.recetas.db.service;

import com.recetas.recetas.db.dao.IngredienteDAO;
import com.recetas.recetas.db.dao.RecetaDAO;
import com.recetas.recetas.db.model.Ingrediente;
import com.recetas.recetas.db.model.Receta;
import com.recetas.recetas.db.model.RecetaIngrediente;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RecetaService {

    @Autowired
    private RecetaDAO recetaDAO;

    @Autowired
    private IngredienteDAO ingredienteDAO;

    // LISTAR TODAS
    public List<Receta> listarTodas() {
        return recetaDAO.findAll();
    }

    // BUSCAR POR ID
    public Receta buscarPorId(Integer id) {
        return recetaDAO.findById(id).orElse(null);
    }

    // GUARDAR (CREAR O ACTUALIZAR)
    public void guardar(Receta receta,
                        List<Integer> ingredientesIds,
                        List<String> cantidades) {

        // Limpiamos ingredientes actuales
        receta.getIngredientes().clear();

        // Añadimos los nuevos ingredientes
        for (int i = 0; i < ingredientesIds.size(); i++) {

            Integer idIng = ingredientesIds.get(i);
            String cantidad = cantidades.get(i);

            if (idIng == null || idIng == 0 || cantidad.trim().isEmpty()) continue;

            RecetaIngrediente ri = new RecetaIngrediente();
            ri.setReceta(receta);
            ri.setIngrediente(ingredienteDAO.findById(idIng).orElse(null));
            ri.setCantidad(cantidad);

            receta.getIngredientes().add(ri);
        }

        recetaDAO.save(receta);
    }

    // BORRAR
    public void borrar(Integer id) {
        recetaDAO.deleteById(id);
    }
}

