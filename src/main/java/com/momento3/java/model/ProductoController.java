package com.momento3.java.model;

import com.momento3.java.repository.ProductoRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/productos")
public class ProductoController {

    private final ProductoRepository productoRepository;

    public ProductoController(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    @PostMapping
    public Producto guardarProducto(@RequestBody Producto producto) {

        return productoRepository.save(producto);
    }

    @GetMapping
    public List<Producto> listarProductos() {
        return productoRepository.findAll();
    }
}