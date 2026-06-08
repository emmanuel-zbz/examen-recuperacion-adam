package org.iesbelen.exament4.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.iesbelen.exament4.dto.AlumnoDTO;
import org.iesbelen.exament4.service.InscripcionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@CrossOrigin(origins = "http://localhost:4200")
@RequestMapping("/examen/inscribir")
@RequiredArgsConstructor
public class InscripcionController {

    private final InscripcionService inscripcionService;

    @PostMapping
    public ResponseEntity<AlumnoDTO> inscribirAlumno(
            @RequestParam Long alumno,
            @RequestParam Long curso) {
        AlumnoDTO inscripcion = inscripcionService.inscribirseCurso(alumno, curso);
        return ResponseEntity.ok(inscripcion);
    }
}
