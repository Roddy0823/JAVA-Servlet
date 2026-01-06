package com.sena.servlet.model;

/**
 * Representa un estudiante en el sistema de gestión de pensum.
 * Esta clase es un POJO (Plain Old Java Object) que mapea a la tabla de base de
 * datos 'estudiantes'.
 */
public class Estudiante {
    /** Identificador único del estudiante */
    private int id;

    /** Nombre completo del estudiante */
    private String nombre;

    /** Correo electrónico del estudiante */
    private String correo;

    /** Semestre actual que cursa el estudiante */
    private int semestre;

    /**
     * Constructor vacío.
     */
    public Estudiante() {
    }

    /**
     * Constructor con todos los campos.
     * 
     * @param id       Identificador único.
     * @param nombre   Nombre completo.
     * @param correo   Correo electrónico.
     * @param semestre Semestre actual.
     */
    public Estudiante(int id, String nombre, String correo, int semestre) {
        this.id = id;
        this.nombre = nombre;
        this.correo = correo;
        this.semestre = semestre;
    }

    /**
     * Constructor sin ID (para nuevos registros).
     * 
     * @param nombre   Nombre completo.
     * @param correo   Correo electrónico.
     * @param semestre Semestre actual.
     */
    public Estudiante(String nombre, String correo, int semestre) {
        this.nombre = nombre;
        this.correo = correo;
        this.semestre = semestre;
    }

    // Getters y Setters

    /**
     * Obtiene el ID del estudiante.
     * 
     * @return id
     */
    public int getId() {
        return id;
    }

    /**
     * Establece el ID del estudiante.
     * 
     * @param id Identificador único.
     */
    public void setId(int id) {
        this.id = id;
    }

    /**
     * Obtiene el nombre del estudiante.
     * 
     * @return nombre
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Establece el nombre del estudiante.
     * 
     * @param nombre Nombre completo.
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Obtiene el correo electrónico.
     * 
     * @return correo
     */
    public String getCorreo() {
        return correo;
    }

    /**
     * Establece el correo electrónico.
     * 
     * @param correo Correo electrónico.
     */
    public void setCorreo(String correo) {
        this.correo = correo;
    }

    /**
     * Obtiene el semestre actual.
     * 
     * @return semestre
     */
    public int getSemestre() {
        return semestre;
    }

    /**
     * Establece el semestre actual.
     * 
     * @param semestre Número de semestre.
     */
    public void setSemestre(int semestre) {
        this.semestre = semestre;
    }
}
