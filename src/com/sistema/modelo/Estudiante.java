package com.sistema.modelo;

/**
 * Entidad que representa a un estudiante registrado en el padrón institucional.
 */
public class Estudiante {

    private int matricula;
    private String nombreCompleto;
    private String carrera;
    private double promedioGeneral;

    /**
     * Construye un nuevo objeto Estudiante con todos sus datos académicos.
     *
     * @param matricula       Clave numérica única de 7 u 8 dígitos.
     * @param nombreCompleto  Nombre completo del estudiante.
     * @param carrera         Programa académico al que pertenece.
     * @param promedioGeneral Promedio acumulado en escala de 0.0 a 10.0.
     */
    public Estudiante(int matricula, String nombreCompleto, String carrera, double promedioGeneral) {
        this.matricula = matricula;
        this.nombreCompleto = nombreCompleto;
        this.carrera = carrera;
        this.promedioGeneral = promedioGeneral;
    }

    public int getMatricula() {
        return matricula;
    }

    public void setMatricula(int matricula) {
        this.matricula = matricula;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    public String getCarrera() {
        return carrera;
    }

    public void setCarrera(String carrera) {
        this.carrera = carrera;
    }

    public double getPromedioGeneral() {
        return promedioGeneral;
    }

    public void setPromedioGeneral(double promedioGeneral) {
        this.promedioGeneral = promedioGeneral;
    }

    @Override
    public String toString() {
        return String.format(
                "Matrícula: %d | Nombre: %s | Carrera: %s | Promedio: %.2f",
                matricula,
                nombreCompleto,
                carrera,
                promedioGeneral
        );
    }
}
