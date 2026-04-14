package com.duoc.LearningPlatform.repository;

import com.duoc.LearningPlatform.model.Curso;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Repository;

/**
 * Clase repositorio que gestiona el acceso a los datos de los cursos.
 * Simula una fuente de datos mediante una estructura ArrayList en memoria,
 * almacenando los cursos disponibles en la plataforma de aprendizaje.
 * Proporciona métodos para recuperar la lista completa de cursos.
 *
 * @author Valeria Acevedo & Rafael Navarrete
 */

@Repository
public class CursoRepository {

    // Lista de cursos simulada en memoria
    private List<Curso> cursos = new ArrayList<>();

    // Constructor que inicializa la lista de cursos con datos de ejemplo
    public CursoRepository() {
        cursos.add(new Curso(1, "Fundamentos de Programación", "Introducción a la lógica de programación", true));
        cursos.add(new Curso(2, "Programación Orientada a Objetos", "Diseño y desarrollo mediante clases, objetos y herencia", true));
        cursos.add(new Curso(3, "Modelamiento de Bases de Datos", "Diseño de modelos relacionales y diagramas entidad-relación", true));
        cursos.add(new Curso(4, "Consultas de Bases de Datos", "Lenguaje SQL para consultas y manipulación de datos", false));
        cursos.add(new Curso(5, "Arquitectura de Software", "Diseño de sistemas escalables y patrones arquitectónicos", true));
        cursos.add(new Curso(6, "Desarrollo Backend", "Desarrollo de aplicaciones web con Spring Boot y microservicios", true));
        cursos.add(new Curso(7, "Desarrollo Frontend", "Desarrollo de interfaces de usuario con React y componentes web", false));
        cursos.add(new Curso(8, "Seguridad y calidad en el Desarrollo", "Implementación de buenas prácticas de seguridad y calidad en el desarrollo de software", true));
        cursos.add(new Curso(9, "Gestión de Requisitos", "Gestión de proyectos con Scrum y Kanban", true));
        cursos.add(new Curso(10, "Desarrollo de Aplicaciones Móviles", "Desarrollo de aplicaciones móviles con Kotlin y Java", true));}

    // Método para obtener todos los cursos    
    public List<Curso> findAll() {
        return cursos;
    }
}