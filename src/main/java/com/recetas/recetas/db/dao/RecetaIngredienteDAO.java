package com.recetas.recetas.db.dao;

import com.recetas.recetas.db.model.RecetaIngrediente;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

public interface RecetaIngredienteDAO extends CrudRepository<RecetaIngrediente, Integer> {
    @Transactional
    @Modifying
    @Query("DELETE FROM RecetaIngrediente ri WHERE ri.receta.id = :idReceta")
    void deleteByRecetaId(@Param("idReceta")Integer idReceta);
}
