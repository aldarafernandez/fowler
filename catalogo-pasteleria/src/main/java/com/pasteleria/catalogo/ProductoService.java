package com.pasteleria.catalogo;

import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;

import org.springframework.stereotype.Service;

import tools.jackson.databind.ObjectMapper;

@Service
public class ProductoService {

    private final ObjectMapper mapper = new ObjectMapper();

    public List<Producto> obtenerProductos() throws IOException {

        InputStream is = getClass()
                .getResourceAsStream("/productos.json");

        return Arrays.stream(
                mapper.readValue(is, Producto[].class))
                .sorted(Comparator.comparing(Producto::getNombre))
                .toList();
    }

    public Producto detalleProducto(Long id) throws IOException {

        InputStream is = getClass()
                .getResourceAsStream("/productos.json");

        return Arrays.stream(
            mapper.readValue(is, Producto[].class))
            .filter(p -> id.equals(p.getId()))
            .findFirst()
            .orElse(null);
    }
}
