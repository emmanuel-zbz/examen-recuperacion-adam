package org.iesbelen.exament4.service;

import lombok.RequiredArgsConstructor;
import org.iesbelen.exament4.dto.AlumnoDTO;
import org.iesbelen.exament4.mapper.AlumnoMapper;
import org.iesbelen.exament4.model.Alumno;
import org.iesbelen.exament4.model.Curso;
import org.iesbelen.exament4.repository.AlumnoRepository;
import org.iesbelen.exament4.repository.CursoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class InscripcionService {

    private final CursoRepository cursoRepository;
    private final AlumnoRepository alumnoRepository;
    private final AlumnoMapper alumnoMapper;

    @Transactional
    public AlumnoDTO inscribirseCurso(Long alumnoId, Long cursoId) {
        Alumno alumno = alumnoRepository.findById(alumnoId)
                .orElseThrow(() -> new RuntimeException("Alumno no encontrado con id: " + alumnoId));
        Curso curso = cursoRepository.findById(cursoId)
                .orElseThrow(() -> new RuntimeException("Curso no encontrado con id: " + cursoId));

        alumno.inscribirEnCurso(curso);
        alumnoRepository.save(alumno);

        AlumnoDTO alumnoDTO = alumnoMapper.toDTO(alumno);
        double totalPrecios = alumno.getCursos().stream()
                .mapToDouble(Curso::getPrecio)
                .sum();
        alumnoDTO.setTotalInversion(BigDecimal.valueOf(totalPrecios));
        return alumnoDTO;
    }
}
