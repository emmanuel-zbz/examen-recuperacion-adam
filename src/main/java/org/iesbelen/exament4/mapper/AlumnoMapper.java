package org.iesbelen.exament4.mapper;

import org.iesbelen.exament4.dto.AlumnoDTO;
import org.iesbelen.exament4.model.Alumno;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface AlumnoMapper {

    AlumnoDTO toDTO(Alumno alumno);
}
