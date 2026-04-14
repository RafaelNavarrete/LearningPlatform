package com.duoc.LearningPlatform.model;

/**
 * Clase modelo que representa un curso dentro de la plataforma de aprendizaje.
 * Define la estructura de datos de un curso, incluyendo su identificador,
 * nombre, descripción y estado de disponibilidad.
 * Es utilizada por las demás capas de la arquitectura para transportar
 * la información de los cursos.
 *
 * @author Valeria Acevedo & Rafael Navarrete
 */

public class Curso {
    
    // Atributos del curso
    private int id;
    private String nombre;
    private String descripcion;
    private boolean activo;

    // Constructor para inicializar un curso con sus atributos
    public Curso(int id, String nombre, String descripcion, boolean activo) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.activo = activo;
    }

    // Métodos getters para acceder a los atributos del curso
    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public String getDescripcion() { return descripcion; }
    public boolean isActivo() { return activo; }
}