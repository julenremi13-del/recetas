package com.recetas.recetas.db.dao;

import com.recetas.recetas.db.model.RecetaIngrediente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RecetaIngredienteDAO extends JpaRepository<RecetaIngrediente, Integer> {

}

