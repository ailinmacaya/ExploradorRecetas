package com.example.exploradorderecetas.controladores;

import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class ControladorRecetas {

    private static String[] listaRecetas = {
            "Pizza",
            "Espagueti",
            "Lasana"
    };

    private static HashMap<String, String[]> recetasConIngredientes = new HashMap<String, String[]>();

    public ControladorRecetas() {

        String[] pizza = {"Pan", "Salsa de tomate","Queso","Pepperoni"
        };

        recetasConIngredientes.put("Pizza", pizza);

        String[] espagueti = {"Pasta","Salsa de tomate","Carne molida","Queso"
        };

        recetasConIngredientes.put("Espagueti", espagueti);

        String[] lasana = {"Pasta","Salsa de tomate","Queso","Albahaca","Espinaca","Champinones"
        };

        recetasConIngredientes.put("Lasana", lasana);
    }

    @GetMapping("/recetas")
    public String obtenerTodasLasRecetas(Model modelo) {

        modelo.addAttribute("listaRecetas", listaRecetas);

        return "recetas";
    }

    @GetMapping("/recetas/{nombre}")
    public String obtenerRecetaPorNombre(
            @PathVariable String nombre,
            Model modelo) {

        String nombreRecetaEncontrada = null;
        String[] ingredientesEncontrados = null;

        for (Map.Entry<String, String[]> receta : recetasConIngredientes.entrySet()) {

            if (receta.getKey().equalsIgnoreCase(nombre)) {
                nombreRecetaEncontrada = receta.getKey();
                ingredientesEncontrados = receta.getValue();
                break;
            }
        }

        if (nombreRecetaEncontrada == null) {
            modelo.addAttribute(
                    "mensajeError",
                    "La receta no se encuentra en nuestra lista.");
        } else {
            modelo.addAttribute("nombreReceta", nombreRecetaEncontrada);
            modelo.addAttribute("ingredientes", ingredientesEncontrados);
        }

        return "detalleReceta";
    }
}