package com.sistema.estructuras;

import com.sistema.modelo.Estudiante;

/**
 * Lista Enlazada Simple con comportamiento FIFO (cola) implementada manualmente
 * para gestionar la lista de espera de inscripción respetando el orden de llegada.
 */
public class ListaEsperaSimple {

    private NodoSimple cabeza;
    private NodoSimple fin;
    private int tamanio;

    /**
     * Inicializa una lista de espera vacía.
     */
    public ListaEsperaSimple() {
        this.cabeza = null;
        this.fin = null;
        this.tamanio = 0;
    }

    /**
     * Indica si la lista de espera no contiene elementos.
     *
     * @return true si está vacía; false en caso contrario.
     */
    public boolean estaVacia() {
        return cabeza == null;
    }

    /**
     * Devuelve la cantidad actual de estudiantes en espera.
     *
     * @return Número de estudiantes formados.
     */
    public int getTamanio() {
        return tamanio;
    }

    /**
     * Inserta un estudiante al final de la lista en tiempo O(1),
     * respetando estrictamente el orden de llegada.
     *
     * @param e Estudiante a formar en la lista de espera.
     */
    public void encolarEspera(Estudiante e) {
        if (e == null) {
            return;
        }
        NodoSimple nuevoNodo = new NodoSimple(e);
        if (estaVacia()) {
            cabeza = nuevoNodo;
            fin = nuevoNodo;
        } else {
            fin.setSiguiente(nuevoNodo);
            fin = nuevoNodo;
        }
        tamanio++;
    }

    /**
     * Extrae y retorna al primer estudiante ubicado en la cabeza de la lista,
     * actualizando cabeza, fin (si queda vacía) y tamanio.
     *
     * @return El siguiente estudiante en turno, o null si la lista está vacía.
     */
    public Estudiante desencolarSiguiente() {
        if (estaVacia()) {
            return null;
        }
        Estudiante siguiente = cabeza.getEstudiante();
        cabeza = cabeza.getSiguiente();
        if (cabeza == null) {
            fin = null;
        }
        tamanio--;
        return siguiente;
    }

    /**
     * Recorre secuencialmente la lista para determinar el turno de un estudiante.
     *
     * @param matricula Matrícula del estudiante a consultar.
     * @return El número de turno (1, 2, 3...) o -1 si no se encuentra en espera.
     */
    public int obtenerPosicion(int matricula) {
        NodoSimple actual = cabeza;
        int turno = 1;
        while (actual != null) {
            if (actual.getEstudiante().getMatricula() == matricula) {
                return turno;
            }
            actual = actual.getSiguiente();
            turno++;
        }
        return -1;
    }

    /**
     * Verifica si un estudiante ya se encuentra formado en la lista de espera
     * para evitar registros duplicados en la cola.
     *
     * @param matricula Matrícula del estudiante.
     * @return true si ya está en espera; false en caso contrario.
     */
    public boolean estaEnEspera(int matricula) {
        return obtenerPosicion(matricula) != -1;
    }

    /**
     * Imprime en consola el listado completo de estudiantes en espera con su turno.
     */
    public void imprimirListaEspera() {
        if (estaVacia()) {
            System.out.println("  (Sin estudiantes en lista de espera)");
            return;
        }
        NodoSimple actual = cabeza;
        int turno = 1;
        while (actual != null) {
            System.out.println("  Turno #" + turno + " -> " + actual.getEstudiante());
            actual = actual.getSiguiente();
            turno++;
        }
    }

    /**
     * Devuelve un arreglo con los estudiantes en lista de espera en estricto
     * orden FIFO (sin usar java.util).
     *
     * @return Arreglo de estudiantes formados en espera.
     */
    public Estudiante[] obtenerEstudiantesEnEspera() {
        Estudiante[] resultado = new Estudiante[tamanio];
        NodoSimple actual = cabeza;
        int i = 0;
        while (actual != null && i < tamanio) {
            resultado[i] = actual.getEstudiante();
            actual = actual.getSiguiente();
            i++;
        }
        return resultado;
    }
}
