package com.sistema.estructuras;

import com.sistema.modelo.Estudiante;

/**
 * Nodo manual para la lista enlazada simple utilizada en la lista de espera.
 */
public class NodoSimple {

    private Estudiante estudiante;
    private NodoSimple siguiente;

    /**
     * Crea un nodo simple con referencia siguiente inicializada en null.
     *
     * @param estudiante Estudiante almacenado en este turno.
     */
    public NodoSimple(Estudiante estudiante) {
        this.estudiante = estudiante;
        this.siguiente = null;
    }

    public Estudiante getEstudiante() {
        return estudiante;
    }

    public void setEstudiante(Estudiante estudiante) {
        this.estudiante = estudiante;
    }

    public NodoSimple getSiguiente() {
        return siguiente;
    }

    public void setSiguiente(NodoSimple siguiente) {
        this.siguiente = siguiente;
    }
}
