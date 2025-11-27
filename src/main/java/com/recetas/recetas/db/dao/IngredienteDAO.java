package com.recetas.recetas.db.dao;

import com.recetas.recetas.db.model.Ingrediente;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

public interface IngredienteDAO extends JpaRepository<Ingrediente, Integer> {
    @Transactional
    @Modifying
    @Query("DELETE FROM RecetaIngrediente ri WHERE ri.receta.id = :idReceta")
    void deleteByRecetaId(@Param("idReceta") Integer idReceta);
}
