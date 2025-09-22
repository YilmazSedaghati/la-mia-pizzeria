package org.java.la_mia_pizzeria.controller;

import org.java.la_mia_pizzeria.repository.PizzaRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;


@Controller
public class PizzaController {

    private PizzaRepository pizzaRep;

    public PizzaController(PizzaRepository pizzaRep) {
        this.pizzaRep = pizzaRep;
    }

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("pizze", pizzaRep.findAll());
        return "pizze/index";
    }
    
    

}
