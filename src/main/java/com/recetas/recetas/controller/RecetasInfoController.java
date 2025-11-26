package com.recetas.recetas.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/recetas_info")
public class RecetasInfoController {

    @GetMapping("/receta1")
    public String receta1() {
        return "recetas_info/receta1";
    }

    @GetMapping("/receta2")
    public String receta2() {
        return "recetas_info/receta2";
    }

    @GetMapping("/receta3")
    public String receta3() {
        return "recetas_info/receta3";
    }

    @GetMapping("/receta4")
    public String receta4() {
        return "recetas_info/receta4";
    }

    @GetMapping("/receta5")
    public String receta5() {
        return "recetas_info/receta5";
    }

    @GetMapping("/receta6")
    public String receta6() {
        return "recetas_info/receta6";
    }
}

