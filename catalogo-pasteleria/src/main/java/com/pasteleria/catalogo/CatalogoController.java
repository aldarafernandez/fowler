package com.pasteleria.catalogo;

import java.io.IOException;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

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

    @GetMapping("/productos/{id}")
    public String detalleProducto(@PathVariable Long id, Model model)
            throws IOException {

        Producto producto = servicio.detalleProducto(id);

        if (producto == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }

        model.addAttribute("producto", producto);

        return "detalle-producto";
    }
}