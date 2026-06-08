package org.iesbelen.exament4.repository;

import org.iesbelen.exament4.model.Curso;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CursoRepository extends JpaRepository<Curso, Long> {

    Optional<Curso> findByTitulo(String titulo);

    Page<Curso> findByTituloContainingIgnoreCase(String titulo, Pageable pageable);

    Page<Curso> findByResumenContainingIgnoreCase(String resumen, Pageable pageable);


}
