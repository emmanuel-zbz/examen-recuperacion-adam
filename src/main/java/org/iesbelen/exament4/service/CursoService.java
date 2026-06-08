package org.iesbelen.exament4.service;

import lombok.RequiredArgsConstructor;
import org.iesbelen.exament4.dto.CursoDTO;
import org.iesbelen.exament4.mapper.CursoMapper;
import org.iesbelen.exament4.model.Curso;
import org.iesbelen.exament4.repository.CursoRepository;
import org.iesbelen.exament4.repository.NivelRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class CursoService {

    private static final List<String> CAMPOS_ORDENACION = List.of("titulo", "resumen", "precio", "horas");

    private final CursoRepository cursoRepository;
    private final NivelRepository nivelRepository;
    private final CursoMapper cursoMapper;

    public List<CursoDTO> getAll() {
        return cursoMapper.toDTOList(cursoRepository.findAll());
    }

    public Map<String, Object> allBusqueda(String campo, String valor) {
        Pageable pageable = PageRequest.of(0, 10, Sort.by("titulo").ascending());
        Page<Curso> page;

        if ("resumen".equals(campo)) {
            page = cursoRepository.findByResumenContainingIgnoreCase(valor, pageable);
        } else {
            page = cursoRepository.findByTituloContainingIgnoreCase(valor, pageable);
        }

        return buildPageResponse(page);
    }

    public Map<String, Object> allPagina(Integer pagina, Integer tamano) {
        Pageable pageable = PageRequest.of(pagina, tamano, Sort.by("titulo").ascending());
        Page<Curso> page = cursoRepository.findAll(pageable);
        return buildPageResponse(page);
    }

    public Map<String, Object> allOrdenacion(String campo, String sentido) {
        String campoFinal = CAMPOS_ORDENACION.contains(campo) ? campo : "precio";
        Sort sort = "desc".equalsIgnoreCase(sentido)
                ? Sort.by(campoFinal).descending()
                : Sort.by(campoFinal).ascending();

        Pageable pageable = PageRequest.of(0, 10, sort);
        Page<Curso> page = cursoRepository.findAll(pageable);
        return buildPageResponse(page);
    }

    public CursoDTO getOne(Long id) {
        Curso curso = cursoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Curso no encontrado con id: " + id));
        return cursoMapper.toDTO(curso);
    }

    public CursoDTO save(CursoDTO cursoDTO) {
        Curso curso = cursoMapper.toCurso(cursoDTO);
        curso.setNivel(nivelRepository.findAll().stream().findFirst().orElse(null));
        return cursoMapper.toDTO(cursoRepository.save(curso));
    }

    public CursoDTO update(Long id, CursoDTO cursoDTO) {
        Curso curso = cursoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Curso no encontrado con id: " + id));
        cursoMapper.updateCurso(cursoDTO, curso);
        return cursoMapper.toDTO(cursoRepository.save(curso));
    }

    public void deleteById(Long id) {
        cursoRepository.deleteById(id);
    }

    private Map<String, Object> buildPageResponse(Page<Curso> page) {
        Map<String, Object> result = new HashMap<>();
        result.put("list", cursoMapper.toDTOList(page.getContent()));
        result.put("currentPage", page.getNumber());
        result.put("total", page.getTotalElements());
        result.put("totalPages", page.getTotalPages());
        return result;
    }
}
