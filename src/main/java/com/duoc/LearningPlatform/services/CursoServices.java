package com.duoc.LearningPlatform.services;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import org.springframework.stereotype.Service;

import com.duoc.LearningPlatform.model.Curso;
import com.duoc.LearningPlatform.repository.CursoRepository;

/**
 * Clase de servicio que contiene la lógica de negocio relacionada con los cursos.
 * Se encarga de filtrar los cursos activos disponibles para los estudiantes
 * y de ordenarlos alfabéticamente por nombre para su correcta presentación.
 * Actúa como intermediario entre el repositorio y el controlador.
 *
 * @author Valeria Acevedo & Rafael Navarrete
 */

@Service
public class CursoServices {

    
    private final CursoRepository cursoRepository;

    // Inyección de dependencias a través del constructor
    public CursoServices(CursoRepository cursoRepository) {
        this.cursoRepository = cursoRepository;
    }

    //Método para listar los cursos activos  
    public List<Curso> mostrarCursosActivos() {
        List<Curso> todos = cursoRepository.findAll();
        List<Curso> activos = new ArrayList<>();

        for (Curso curso : todos) {
            if (curso.isActivo()) {
                activos.add(curso);
            }    
        }

        if (activos.isEmpty()) {
            throw new RuntimeException("No hay cursos activos disponibles");
        }

        return activos;    
    }   

    //Método para ordenar los cursos por nombre
    public List<Curso> ordenarCursos(List<Curso> cursos) {
        cursos.sort(Comparator.comparing(Curso::getNombre));    
        return cursos;
    }
        
}
