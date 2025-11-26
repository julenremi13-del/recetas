package com.recetas.recetas.controller;

import com.recetas.recetas.db.dao.IngredienteDAO;
import com.recetas.recetas.db.dao.RecetaDAO;
import com.recetas.recetas.db.dao.RecetaIngredienteDAO;
import com.recetas.recetas.db.model.Ingrediente;
import com.recetas.recetas.db.model.Receta;
import com.recetas.recetas.db.model.RecetaIngrediente;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/recetas")
public class RecetasController {

    @Autowired
    private RecetaDAO recetaDAO;

    @Autowired
    private IngredienteDAO ingredienteDAO;

    @Autowired
    private RecetaIngredienteDAO recetaIngredienteDAO;

    // LISTAR RECETAS
    @GetMapping({"", "/"})
    public String recetas(Model model) {
        model.addAttribute("recetas", recetaDAO.findAll());
        return "recetas";
    }

    // FORMULARIO CREAR RECETA
    @GetMapping("/crear")
    public String crearReceta(Model model) {
        model.addAttribute("receta", new Receta());
        model.addAttribute("ingredientesDisponibles", ingredienteDAO.findAll());
        model.addAttribute("botonEnviar", "Crear Receta");
        return "recetas/crearReceta";
    }

    // POST CREAR RECETA
    @PostMapping("/crear")
    public String crearRecetaEnviado(
            @Valid Receta receta,
            BindingResult bindingResult,
            @RequestParam(value = "ingredientesIds", required = false) List<Integer> ingredientesIds,
            @RequestParam(value = "cantidades", required = false) List<String> cantidades,
            Model model) {

        if (bindingResult.hasErrors()) {
            model.addAttribute("ingredientesDisponibles", ingredienteDAO.findAll());
            model.addAttribute("botonEnviar", "Crear Receta");

            // ENVIAR ingredientes ya añadidos por el usuario
            model.addAttribute("ingredientesSeleccionados",
                    construirListaTemporal(ingredientesIds, cantidades));

            return "recetas/crearReceta";
        }


        // VALIDACIÓN: si no hay ingredientes, mostrar error
        if (ingredientesIds == null || ingredientesIds.isEmpty()) {
            model.addAttribute("ingredientesDisponibles", ingredienteDAO.findAll());
            model.addAttribute("botonEnviar", "Crear Receta");
            model.addAttribute("errorIngredientes", "Debes añadir al menos un ingrediente.");
            return "recetas/crearReceta";
        }

        // Construir relaciones RecetaIngrediente
        for (int i = 0; i < ingredientesIds.size(); i++) {

            Integer idIng = ingredientesIds.get(i);
            String cantidad = cantidades.get(i);

            if (idIng == null || idIng == 0 || cantidad.trim().isEmpty()) continue;

            RecetaIngrediente ri = new RecetaIngrediente();
            ri.setReceta(receta);
            ri.setIngrediente(ingredienteDAO.findById(idIng).get());
            ri.setCantidad(cantidad);

            receta.getIngredientes().add(ri);
        }

        recetaDAO.save(receta);

        return "redirect:/recetas";
    }

    // BORRAR RECETA
    @GetMapping("/borrar")
    public String borrarReceta(@RequestParam(name = "IdReceta") Integer id, Model model) {
        recetaDAO.deleteById(id);
        model.addAttribute("recetas", recetaDAO.findAll());
        return "recetas";
    }

    // FORMULARIO ACTUALIZAR RECETA
    @GetMapping("/actualizar")
    public String actualizarReceta(@RequestParam(name = "IdReceta") Integer id, Model model) {

        Optional<Receta> recetaOpt = recetaDAO.findById(id);
        if (recetaOpt.isEmpty()) {
            return "redirect:/recetas";
        }

        Receta receta = recetaOpt.get();

        model.addAttribute("receta", receta);
        model.addAttribute("ingredientesDisponibles", ingredienteDAO.findAll());
        model.addAttribute("botonEnviar", "Actualizar Receta");

        return "recetas/crearReceta";
    }

    // POST ACTUALIZAR RECETA
    @PostMapping("/actualizar")
    public String actualizarRecetaEnviado(
            @Valid Receta recetaForm,
            BindingResult bindingResult,
            @RequestParam("ingredientesIds") List<Integer> ingredientesIds,
            @RequestParam("cantidades") List<String> cantidades,
            Model model) {

        if (bindingResult.hasErrors()) {
            model.addAttribute("ingredientesDisponibles", ingredienteDAO.findAll());
            model.addAttribute("botonEnviar", "Actualizar Receta");
            // Opcional: reconstruir ingredientes seleccionados para que no se pierdan en caso de error
            model.addAttribute("ingredientesSeleccionados",
                    construirListaTemporal(ingredientesIds, cantidades));
            return "recetas/crearReceta";
        }

        // Cargar receta real desde la BD
        Receta recetaBD = recetaDAO.findById(recetaForm.getIdReceta())
                .orElseThrow(() -> new IllegalArgumentException("Receta no encontrada"));

        // Limpiar ingredientes anteriores
        recetaBD.getIngredientes().clear();

        if (cantidades != null) {
            // Crear nuevas relaciones
            for (int i = 0; i < ingredientesIds.size(); i++) {

                Integer idIng = ingredientesIds.get(i);
                String cantidad = cantidades.get(i);

                if (idIng == null || idIng == 0 || cantidad.trim().isEmpty()) continue;

                RecetaIngrediente ri = new RecetaIngrediente();
                ri.setReceta(recetaBD);
                ri.setIngrediente(ingredienteDAO.findById(idIng).get());
                ri.setCantidad(cantidad);

                recetaBD.getIngredientes().add(ri);
            }
        }

        // Actualizar campos básicos
        recetaBD.setTitulo(recetaForm.getTitulo());
        recetaBD.setDescripcion(recetaForm.getDescripcion());
        recetaBD.setPasos(recetaForm.getPasos());
        recetaBD.setTiempoPreparacion(recetaForm.getTiempoPreparacion());
        recetaBD.setCategoria(recetaForm.getCategoria());

        // Guardar cambios
        recetaDAO.save(recetaBD);

        return "redirect:/recetas";
    }

    private List<RecetaIngrediente> construirListaTemporal(
            List<Integer> ingredientesIds, List<String> cantidades) {

        // Crea una lista vacía donde se guardarán los objetos RecetaIngrediente generados
        List<RecetaIngrediente> lista = new ArrayList<>();

        // Si alguna de las dos listas es null (no llegaron ingredientes del formulario),
        // se devuelve la lista vacía para evitar errores.
        if (ingredientesIds == null || cantidades == null)
            return lista;

        // Recorre todos los índices de la lista de IDs de ingredientes
        for (int i = 0; i < ingredientesIds.size(); i++) {

            // Si algún ID es null o la cantidad está vacía → se ignora este elemento
            if (ingredientesIds.get(i) == null || cantidades.get(i).trim().isEmpty())
                continue;

            // Crea un nuevo objeto RecetaIngrediente (relación entre receta e ingrediente)
            RecetaIngrediente ri = new RecetaIngrediente();

            // Busca el ingrediente por ID en la base de datos y lo asigna.
            // Si no existe, pone null (con orElse(null))
            ri.setIngrediente(ingredienteDAO.findById(ingredientesIds.get(i)).orElse(null));

            // Asigna la cantidad correspondiente del mismo índice
            ri.setCantidad(cantidades.get(i));

            // Añade este objeto construido a la lista resultante
            lista.add(ri);
        }

        // Devuelve la lista final, que contiene todos los ingredientes con sus cantidades
        return lista;
    }

}
