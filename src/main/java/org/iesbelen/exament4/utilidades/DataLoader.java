package org.iesbelen.exament4.utilidades;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.iesbelen.exament4.model.Alumno;
import org.iesbelen.exament4.model.Curso;
import org.iesbelen.exament4.model.Nivel;
import org.iesbelen.exament4.repository.AlumnoRepository;
import org.iesbelen.exament4.repository.CursoRepository;
import org.iesbelen.exament4.repository.NivelRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.Set;

@Slf4j
@Component
@RequiredArgsConstructor
public class DataLoader implements CommandLineRunner {

    private final AlumnoRepository alumnoRepository;
    private final CursoRepository cursoRepository;
    private final NivelRepository nivelRepository;

    @Override
    @Transactional
    public void run(String... args) throws Exception {
        log.info("Cargando datos de prueba...");

        Nivel facil = nivelRepository.findByNombre("Facil")
                        .orElseGet(() -> nivelRepository.save(Nivel.builder().nombre("Facil").descripcion("Nivel Facil").build()));
        Nivel medio = nivelRepository.findByNombre("Medio")
                .orElseGet(() -> nivelRepository.save(Nivel.builder().nombre("Medio").descripcion("Nivel Medio").build()));
        Nivel dificil = nivelRepository.findByNombre("Dificil")
                .orElseGet(() -> nivelRepository.save(Nivel.builder().nombre("Dificil").descripcion("Nivel Dificil").build()));

        Curso daw = cursoRepository.findByTitulo("DAW")
                        .orElseGet(() -> cursoRepository.save(Curso.builder().titulo("DAW")
                                        .resumen("Desarrollo de Aplicaciones Web")
                                        .precio(499.0)
                                        .horas(400)
                                        .nivel(dificil)
                                        .build()));
        Curso dam = cursoRepository.findByTitulo("DAM")
                .orElseGet(() -> cursoRepository.save(Curso.builder().titulo("DAM")
                        .resumen("Desarrollo de Aplicaciones Multiplataforma")
                        .precio(699.0)
                        .horas(400)
                        .nivel(dificil)
                        .build()));
        Curso asir = cursoRepository.findByTitulo("ASIR")
                .orElseGet(() -> cursoRepository.save(Curso.builder().titulo("ASIR")
                        .resumen("Administracion de Sistemas")
                        .precio(399.0)
                        .horas(330)
                        .nivel(medio)
                        .build()));
        Curso smr = cursoRepository.findByTitulo("SMR")
                .orElseGet(() -> cursoRepository.save(Curso.builder().titulo("SMR")
                        .resumen("Sistemas Microinformaticos y Redes")
                        .precio(299.0)
                        .horas(300)
                        .nivel(facil)
                        .build()));
        Curso ade = cursoRepository.findByTitulo("ADE")
                .orElseGet(() -> cursoRepository.save(Curso.builder().titulo("ADE")
                        .resumen("Administracion de Empresas")
                        .precio(899.0)
                        .horas(600)
                        .nivel(medio)
                        .build()));

        try {
            crearAlumnoSiNoExiste("Raul", "raul@gmail.com", "1234567", new java.util.HashSet<>(Set.of(smr, daw)));
            crearAlumnoSiNoExiste("Ramon", "ramon@gmail.com", "12345679", new java.util.HashSet<>(Set.of(ade, dam)));
            crearAlumnoSiNoExiste("Adam", "adam@gmail.com", "12345678", new java.util.HashSet<>(Set.of(ade)));
            crearAlumnoSiNoExiste("Adri", "adri@gmail.com", "12345677", new java.util.HashSet<>(Set.of(asir, daw)));
            crearAlumnoSiNoExiste("Martin", "martin@gmail.com", "12345667", new java.util.HashSet<>(Set.of(smr, asir)));
        } catch (Exception e) {
            log.error("Error al cargar alumnos: {}", e.getMessage());
        }
    }

    private void crearAlumnoSiNoExiste(String username, String email, String password, Set<Curso> cursos) {
        if (alumnoRepository.findByUsername(username).isEmpty()) {
            Alumno a = Alumno.builder()
                    .username(username)
                    .email(email)
                    .password(password)
                    .cursos(cursos)
                    .build();
            alumnoRepository.save(a);
        }
    }
}
