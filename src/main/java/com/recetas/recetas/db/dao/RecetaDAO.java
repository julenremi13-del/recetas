package com.recetas.recetas.db.dao;

import com.recetas.recetas.db.model.Receta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;

public interface RecetaDAO extends JpaRepository<Receta, Integer> {

}
