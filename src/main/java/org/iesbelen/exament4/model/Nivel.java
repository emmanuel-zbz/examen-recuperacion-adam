package org.iesbelen.exament4.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "nivel")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Nivel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_nivel")
    @EqualsAndHashCode.Include
    private Long id;

    private String nombre;
    private String descripcion;

    @OneToMany(mappedBy = "nivel", cascade = CascadeType.PERSIST)
    private List<Curso> cursos =  new ArrayList<>();
}
