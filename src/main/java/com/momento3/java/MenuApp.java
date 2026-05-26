package com.momento3.java;

import com.momento3.java.model.Producto;
import com.momento3.java.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.util.Scanner;

@Component
public class MenuApp implements CommandLineRunner {

    @Autowired
    private ProductoRepository productoRepository;

    @Override
    public void run(String... args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        int opcion = 0;

        while (opcion != 5) { // Cambiado a 5
            System.out.println("\n--- MENÚ DE PRODUCTOS ---");
            System.out.println("1. Guardar Producto");
            System.out.println("2. Listar Productos");
            System.out.println("3. Borrar Producto por ID");
            System.out.println("4. Actualizar Producto");
            System.out.println("5. Salir");
            System.out.print("Elige una opción: ");

            opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
                case 1:
                    System.out.print("Nombre: ");
                    String nombre = scanner.nextLine();
                    System.out.print("Desc: ");
                    String desc = scanner.nextLine();
                    System.out.print("Precio: ");
                    Double precio = scanner.nextDouble();
                    System.out.print("Stock: ");
                    int stock = scanner.nextInt();
                    productoRepository.save(new Producto(nombre, desc, precio, stock, null));
                    System.out.println("¡Guardado!");
                    break;
                case 2:
                    productoRepository.findAll().forEach(p -> System.out
                            .println("ID: " + p.getId() + " | " + p.getNombre() + " | $" + p.getPrecio()));
                    break;
                case 3:
                    System.out.print("ID a borrar: ");
                    productoRepository.deleteById(scanner.nextLong());
                    break;
                case 4:
                    System.out.print("ID a actualizar: ");
                    Long id = scanner.nextLong();
                    scanner.nextLine();
                    if (productoRepository.existsById(id)) {
                        System.out.print("Nuevo nombre: ");
                        String nNombre = scanner.nextLine();
                        Producto p = new Producto(nNombre, "desc", 0.0, 0, null);
                        p.setId(id);
                        productoRepository.save(p);
                        System.out.println("¡Actualizado!");
                    }
                    break;
                case 5:
                    System.out.println("Adiós.");
                    break;
            }
        }
    }
}