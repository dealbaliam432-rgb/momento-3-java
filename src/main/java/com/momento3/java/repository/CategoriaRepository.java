package com.momento3.java.repository;

import com.momento3.java.model.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoriaRepository extends JpaRepository<Categoria, Long> {
    // Al heredar de JpaRepository, automáticamente ganas funciones para guardar,
    // buscar y borrar categorías.
}
