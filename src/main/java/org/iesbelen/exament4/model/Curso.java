package org.iesbelen.exament4.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "curso")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Curso {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_curso")
    @EqualsAndHashCode.Include
    private Long id;

    private String titulo;
    private String resumen;
    private Double precio;
    private Integer horas;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "nivel_id")
    @JsonIgnore
    private Nivel nivel;

    @ManyToMany(mappedBy = "cursos")
    @JsonIgnore
    private Set<Alumno> alumnos = new HashSet<>();
}
