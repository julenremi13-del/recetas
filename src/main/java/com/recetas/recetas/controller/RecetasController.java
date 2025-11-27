package com.recetas.recetas.controller;

import com.recetas.recetas.db.model.Receta;
import com.recetas.recetas.db.service.IngredienteService;
import com.recetas.recetas.db.service.RecetaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
@RequestMapping("/recetas")
public class RecetasController {

    @Autowired
    private RecetaService recetaService;

    @Autowired
    private IngredienteService ingredienteService;

    // LISTAR
    @GetMapping({"", "/"})
    public String recetas(Model model) {
        model.addAttribute("recetas", recetaService.listarTodas());
        return "recetas";
    }

    // FORMULARIO CREAR
    @GetMapping("/crear")
    public String crearReceta(Model model) {
        model.addAttribute("receta", new Receta());
        model.addAttribute("ingredientesDisponibles", ingredienteService.listarTodos());
        model.addAttribute("botonEnviar", "Crear Receta");
        return "recetas/crearReceta";
    }

    // POST CREAR
    @PostMapping("/crear")
    public String crearRecetaEnviado(
            @Valid Receta receta,
            BindingResult bindingResult,
            @RequestParam(value = "ingredientesIds", required = false) List<Integer> ingredientesIds,
            @RequestParam(value = "cantidades", required = false) List<String> cantidades,
            Model model) {

        if (bindingResult.hasErrors()) {
            model.addAttribute("ingredientesDisponibles", ingredienteService.listarTodos());
            model.addAttribute("botonEnviar", "Crear Receta");
            return "recetas/crearReceta";
        }

        recetaService.guardar(receta, ingredientesIds, cantidades);
        return "redirect:/recetas";
    }

    // BORRAR
    @GetMapping("/borrar")
    public String borrarReceta(@RequestParam("IdReceta") Integer id) {
        recetaService.borrar(id);
        return "recetas";
    }

    // FORMULARIO ACTUALIZAR
    @GetMapping("/actualizar")
    public String actualizarReceta(@RequestParam("IdReceta") Integer id, Model model) {

        Receta receta = recetaService.buscarPorId(id);
        if (receta == null) return "redirect:/recetas";

        model.addAttribute("receta", receta);
        model.addAttribute("ingredientesDisponibles", ingredienteService.listarTodos());
        model.addAttribute("botonEnviar", "Actualizar Receta");

        return "recetas/crearReceta";
    }

    // POST ACTUALIZAR
    @PostMapping("/actualizar")
    public String actualizarRecetaEnviado(
            @Valid Receta recetaForm,
            BindingResult bindingResult,
            @RequestParam("ingredientesIds") List<Integer> ingredientesIds,
            @RequestParam("cantidades") List<String> cantidades,
            Model model) {

        if (bindingResult.hasErrors()) {
            model.addAttribute("ingredientesDisponibles", ingredienteService.listarTodos());
            model.addAttribute("botonEnviar", "Actualizar Receta");
            return "recetas/crearReceta";
        }

        Receta recetaBD = recetaService.buscarPorId(recetaForm.getIdReceta());

        // Actualizar campos básicos
        recetaBD.setTitulo(recetaForm.getTitulo());
        recetaBD.setDescripcion(recetaForm.getDescripcion());
        recetaBD.setPasos(recetaForm.getPasos());
        recetaBD.setTiempoPreparacion(recetaForm.getTiempoPreparacion());
        recetaBD.setCategoria(recetaForm.getCategoria());

        // Guardar ingredientes y receta
        recetaService.guardar(recetaBD, ingredientesIds, cantidades);

        return "redirect:/recetas";
    }
}
