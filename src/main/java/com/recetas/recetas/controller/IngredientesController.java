package com.recetas.recetas.controller;

import com.recetas.recetas.db.model.Ingrediente;
import com.recetas.recetas.db.service.IngredienteService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/ingredientes")
public class IngredientesController {

    @Autowired
    private IngredienteService ingredienteService;

    // LISTAR
    @GetMapping({"", "/"})
    public String ingredientes(Model model) {
        model.addAttribute("ingredientes", ingredienteService.listarTodos());
        return "ingredientes";
    }

    // FORMULARIO CREAR
    @GetMapping("/crear")
    public String crearIngrediente(Model model) {
        model.addAttribute("ingrediente", new Ingrediente());
        model.addAttribute("botonEnviar", "Crear Ingrediente");
        return "ingredientes/crearIngrediente";
    }

    // POST CREAR
    @PostMapping("/crear")
    public String crearIngredienteEnviado(
            @Valid Ingrediente ingrediente,
            BindingResult bindingResult,
            Model model) {

        if (bindingResult.hasErrors()) {
            model.addAttribute("botonEnviar", "Crear Ingrediente");
            return "ingredientes/crearIngrediente";
        }

        ingredienteService.guardar(ingrediente);
        return "redirect:/ingredientes";
    }

    // FORMULARIO ACTUALIZAR
    @GetMapping("/actualizar")
    public String actualizarIngrediente(@RequestParam("IdIngrediente") Integer id, Model model) {

        Ingrediente ing = ingredienteService.buscarPorId(id);
        if (ing == null) return "redirect:/ingredientes";

        model.addAttribute("ingrediente", ing);
        model.addAttribute("botonEnviar", "Actualizar Ingrediente");
        return "ingredientes/crearIngrediente";
    }

    // POST ACTUALIZAR
    @PostMapping("/actualizar")
    public String actualizarIngredienteEnviado(
            @Valid Ingrediente ingrediente,
            BindingResult bindingResult,
            Model model) {

        if (bindingResult.hasErrors()) {
            model.addAttribute("botonEnviar", "Actualizar Ingrediente");
            return "ingredientes/crearIngrediente";
        }

        ingredienteService.guardar(ingrediente);
        return "redirect:/ingredientes";
    }

    // BORRAR
    @GetMapping("/borrar")
    public String borrarIngrediente(@RequestParam("IdIngrediente") Integer id) {
        ingredienteService.borrar(id);
        return "redirect:/ingredientes";
    }
}
