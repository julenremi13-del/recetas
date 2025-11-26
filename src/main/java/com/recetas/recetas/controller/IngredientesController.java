package com.recetas.recetas.controller;


import com.recetas.recetas.db.dao.IngredienteDAO;
import com.recetas.recetas.db.model.Ingrediente;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/ingredientes")
public class IngredientesController {

    @Autowired
    private IngredienteDAO ingredienteDAO;

    @GetMapping({"", "/"})
    public String ingredientes(Model model) {
        model.addAttribute("ingredientes", ingredienteDAO.findAll());
        return "ingredientes";
    }

    @GetMapping("/crear")
    public String crearIngrediente(Model model) {
        model.addAttribute("ingrediente", new Ingrediente());
        model.addAttribute("botonEnviar", "Crear Ingrediente");
        return "ingredientes/crearIngrediente";
    }

    @PostMapping("/crear")
    public String crearIngredienteEnviado(@Valid Ingrediente ingrediente, BindingResult bindingResult, Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("botonEnviar", "Crear Ingrediente");
            return "ingredientes/crearIngrediente";
        }
        try {
            ingredienteDAO.save(ingrediente);
        } catch (DataIntegrityViolationException e) {
            model.addAttribute("error", "El nombre ya existe");
            return "ingredientes/crearIngrediente";
        }
        return "redirect:/ingredientes";
    }

    @GetMapping("/borrar")
    public String borrarIngrediente(@RequestParam (name = "IdIngrediente") Integer id, Model model) {
        ingredienteDAO.deleteById(id);
        model.addAttribute("ingredientes", ingredienteDAO.findAll());
        return "ingredientes";
    }

    @GetMapping("/actualizar")
    public String actualizarIngrediente(@RequestParam(name = "IdIngrediente") Integer id, Model model) {
        Optional<Ingrediente> ingredienteOpt = ingredienteDAO.findById(id);
        if (ingredienteOpt.isEmpty()){
            return "redirect:/ingredientes";
        }
        model.addAttribute("botonEnviar", "Actualizar Ingrediente");
        model.addAttribute("ingrediente", ingredienteOpt.get());
        return "ingredientes/crearIngrediente";
    }

    @PostMapping("/actualizar")
    public String actualizarIngredienteEnviado(@Valid Ingrediente ingrediente,
                                               BindingResult bindingResult,
                                               Model model) {

        if (bindingResult.hasErrors()) {
            model.addAttribute("botonEnviar", "Actualizar Ingrediente");
            return "ingredientes/crearIngrediente";
        }

        ingredienteDAO.save(ingrediente);
        return "redirect:/ingredientes";
    }
}
