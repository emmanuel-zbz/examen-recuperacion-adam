package org.iesbelen.exament4.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.iesbelen.exament4.model.Curso;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AlumnoDTO {

    private String username;
    private String email;
    private Set<Curso> cursos = new HashSet<>();
    @JsonProperty("total_inversion")
    private BigDecimal totalInversion;
}
