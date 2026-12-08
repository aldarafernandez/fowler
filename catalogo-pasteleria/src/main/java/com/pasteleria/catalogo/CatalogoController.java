package com.pasteleria.catalogo;

import java.util.Comparator;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class CatalogoController {

    @GetMapping("/")
    public String mostrarCatalogo(Model model) {

        // Categorías
        Categoria bolleria = new Categoria(1, "Bollería");
        Categoria tartas = new Categoria(2, "Tartas");
        Categoria pasteles = new Categoria(3, "Pasteles");
        Categoria galletas = new Categoria(4, "Galletas");
        Categoria panaderia = new Categoria(5, "Panadería");

        // Productos
        List<Producto> productos = List.of(

            // Bollería
            new Producto("Croissant", 1.50, bolleria),
            new Producto("Napolitana de chocolate", 2.00, bolleria),
            new Producto("Palmera de chocolate", 2.50, bolleria),
            new Producto("Donut", 1.80, bolleria),

            // Tartas
            new Producto("Tarta de queso", 18.00, tartas),
            new Producto("Tarta de chocolate", 20.00, tartas),
            new Producto("Tarta de manzana", 16.00, tartas),

            // Pasteles
            new Producto("Milhojas", 3.50, pasteles),
            new Producto("Tiramisú", 4.00, pasteles),
            new Producto("Carolina", 3.00, pasteles),

            // Galletas
            new Producto("Cookie de chocolate", 2.00, galletas),
            new Producto("Galleta de mantequilla", 1.20, galletas),
            new Producto("Macaron", 1.80, galletas),

            // Panadería
            new Producto("Barra de pan", 1.10, panaderia),
            new Producto("Baguette", 1.30, panaderia),
            new Producto("Pan integral", 2.00, panaderia)
        );

        productos = productos.stream()
                .sorted(Comparator.comparing(Producto::getNombre))
                .toList();

        model.addAttribute("productos", productos);

        return "catalogo";
    }
}