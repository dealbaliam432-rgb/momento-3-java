package com.momento3.java.model;

import com.momento3.java.repository.ProductoRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/productos")
public class ProductoController {

    // Llamamos al repositorio que sabe hablar con SQL Server
    private final ProductoRepository productoRepository;

    // El constructor para que Spring Boot una las piezas
    public ProductoController(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    // Esta puerta recibe el JSON de Postman y lo GUARDA en la base de datos real
    @PostMapping
    public Producto guardarProducto(@RequestBody Producto producto) {
        // .save() toma el producto y lo inserta como una fila en tu tabla de SQL
        return productoRepository.save(producto);
    }

    // Esta puerta opcional sirve para traer todo lo que esté guardado en SQL
    @GetMapping
    public List<Producto> listarProductos() {
        return productoRepository.findAll();
    }
}