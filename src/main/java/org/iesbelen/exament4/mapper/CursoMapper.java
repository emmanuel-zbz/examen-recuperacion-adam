package org.iesbelen.exament4.mapper;

import org.iesbelen.exament4.dto.CursoDTO;
import org.iesbelen.exament4.model.Curso;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CursoMapper {

    CursoDTO toDTO(Curso curso);

    List<CursoDTO> toDTOList(List<Curso> cursos);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "nivel", ignore = true)
    @Mapping(target = "alumnos", ignore = true)
    Curso toCurso(CursoDTO cursoDTO);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "nivel", ignore = true)
    @Mapping(target = "alumnos", ignore = true)
    void updateCurso(CursoDTO cursoDTO, @MappingTarget Curso curso);
}
