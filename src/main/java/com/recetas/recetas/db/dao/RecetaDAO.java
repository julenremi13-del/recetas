package com.recetas.recetas.db.dao;

import com.recetas.recetas.db.model.Receta;
import org.springframework.data.repository.CrudRepository;

public interface RecetaDAO extends CrudRepository<Receta, Integer> {

}
