package org.iesbelen.exament4.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.iesbelen.exament4.dto.CursoDTO;
import org.iesbelen.exament4.service.CursoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@Slf4j
@RestController
@CrossOrigin(origins = "http://localhost:4200")
@RequestMapping("/examen/cursos")
@RequiredArgsConstructor
public class CursoController {

    private final CursoService cursoService;

    @GetMapping(value = {"", "/"}, params = {"!busqueda", "!pagina", "!ordenacion"})
    public ResponseEntity<List<CursoDTO>> getAll() {
        return ResponseEntity.ok(cursoService.getAll());
    }

    @GetMapping(value = {"", "/"}, params = {"busqueda"})
    public ResponseEntity<Map<String, Object>> busqueda(
            @RequestParam(value = "busqueda") String busqueda) {
        String[] partes = busqueda.split(",", 2);
        String campo = partes.length == 2 ? partes[0].trim() : "titulo";
        String valor = partes.length == 2 ? partes[1].trim() : partes[0].trim();
        return ResponseEntity.ok(cursoService.allBusqueda(campo, valor));
    }

    @GetMapping(value = {"", "/"}, params = {"pagina"})
    public ResponseEntity<Map<String, Object>> allConPagina(
            @RequestParam(value = "pagina") Integer pagina,
            @RequestParam(value = "tamano") Integer tamano) {
        return ResponseEntity.ok(cursoService.allPagina(pagina, tamano));
    }

    @GetMapping(value = {"", "/"}, params = {"ordenacion"})
    public ResponseEntity<Map<String, Object>> allConOrdenacion(
            @RequestParam(value = "ordenacion") String ordenacion) {
        String[] partes = ordenacion.split(",", 2);
        String campo = partes.length == 2 ? partes[0].trim() : "precio";
        String sentido = partes.length == 2 ? partes[1].trim() : "asc";
        return ResponseEntity.ok(cursoService.allOrdenacion(campo, sentido));
    }

    @PostMapping
    public ResponseEntity<CursoDTO> create(@RequestBody CursoDTO cursoDTO) {
        return new ResponseEntity<>(cursoService.save(cursoDTO), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CursoDTO> one(@PathVariable Long id) {
        return ResponseEntity.ok(cursoService.getOne(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CursoDTO> replace(@PathVariable Long id, @RequestBody CursoDTO cursoDTO) {
        return ResponseEntity.ok(cursoService.update(id, cursoDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable Long id) {
        cursoService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
