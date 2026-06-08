package org.iesbelen.exament4.repository;

import org.iesbelen.exament4.model.Alumno;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AlumnoRepository extends JpaRepository<Alumno,Long> {

    Optional<Alumno> findByUsername(String username);
}
