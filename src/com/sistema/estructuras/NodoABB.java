package com.sistema.estructuras;

import com.sistema.modelo.Estudiante;

/**
 * Nodo manual para el Árbol Binario de Búsqueda (ABB) del padrón de estudiantes.
 */
public class NodoABB {

    private Estudiante estudiante;
    private NodoABB izquierdo;
    private NodoABB derecho;

    /**
     * Crea un nodo hoja para almacenar un estudiante en el ABB.
     *
     * @param estudiante Estudiante asociado al nodo.
     */
    public NodoABB(Estudiante estudiante) {
        this.estudiante = estudiante;
        this.izquierdo = null;
        this.derecho = null;
    }

    public Estudiante getEstudiante() {
        return estudiante;
    }

    public void setEstudiante(Estudiante estudiante) {
        this.estudiante = estudiante;
    }

    public NodoABB getIzquierdo() {
        return izquierdo;
    }

    public void setIzquierdo(NodoABB izquierdo) {
        this.izquierdo = izquierdo;
    }

    public NodoABB getDerecho() {
        return derecho;
    }

    public void setDerecho(NodoABB derecho) {
        this.derecho = derecho;
    }
}
