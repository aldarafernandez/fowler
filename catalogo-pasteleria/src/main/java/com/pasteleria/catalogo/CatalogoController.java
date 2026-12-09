package com.pasteleria.catalogo;

import java.io.IOException;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class CatalogoController {

    private final ProductoService servicio;

    public CatalogoController(ProductoService servicio) {
        this.servicio = servicio;
    }

    @GetMapping("/")
    public String mostrarCatalogo(Model model) {

        try {
            model.addAttribute("productos", servicio.obtenerProductos());
        } catch (IOException e) {
        }

        return "catalogo";
    }
}