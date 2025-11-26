package com.recetas.recetas.db.dao;

import com.recetas.recetas.db.model.Ingrediente;
import org.springframework.data.repository.CrudRepository;

public interface IngredienteDAO extends CrudRepository<Ingrediente, Integer> {

}
