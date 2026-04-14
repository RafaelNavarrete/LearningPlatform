package com.duoc.LearningPlatform.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.duoc.LearningPlatform.model.Curso;
import com.duoc.LearningPlatform.services.CursoServices;


/** 
 * Clase controlador que maneja las solicitudes HTTP relacionadas con los cursos.
 * Define un endpoint para listar los cursos activos disponibles en la plataforma
 * de aprendizaje, utilizando el servicio de cursos para obtener y ordenar
 * la información antes de enviarla como respuesta al cliente.
 *
 * @author Valeria Acevedo & Rafael Navarrete
 */

@RestController
@RequestMapping("/cursos")
public class CursoController {

    private final CursoServices cursoServices;

    // Constructor para inyectar el servicio de cursos
    public CursoController(CursoServices cursoServices) {
        this.cursoServices = cursoServices;
    }

    // Endpoint para listar los cursos activos ordenados alfabéticamente
    @GetMapping
    public ResponseEntity<List<Curso>> listarCursos() {
        try {
            List<Curso> activos = cursoServices.mostrarCursosActivos();
            return ResponseEntity.ok(cursoServices.ordenarCursos(activos));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
}