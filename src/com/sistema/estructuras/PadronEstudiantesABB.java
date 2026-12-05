package com.sistema.estructuras;

import com.sistema.modelo.Estudiante;

/**
 * Árbol Binario de Búsqueda (ABB) implementado manualmente desde cero
 * para administrar el padrón institucional ordenado ascendentemente por matrícula.
 */
public class PadronEstudiantesABB {

    private NodoABB raiz;

    /**
     * Inicializa un padrón vacío.
     */
    public PadronEstudiantesABB() {
        this.raiz = null;
    }

    /**
     * Inserta un estudiante en el ABB manteniendo el orden estricto de menor a mayor
     * por matrícula y rechazando matrículas duplicadas.
     *
     * @param e Estudiante a registrar.
     * @return true si el estudiante fue registrado; false si es nulo o su matrícula ya existe.
     */
    public boolean registrarAlumno(Estudiante e) {
        if (e == null) {
            return false;
        }
        boolean[] insertado = {false};
        raiz = insertarRecursivo(raiz, e, insertado);
        return insertado[0];
    }

    private NodoABB insertarRecursivo(NodoABB actual, Estudiante e, boolean[] insertado) {
        if (actual == null) {
            insertado[0] = true;
            return new NodoABB(e);
        }

        int matriculaNueva = e.getMatricula();
        int matriculaActual = actual.getEstudiante().getMatricula();

        if (matriculaNueva < matriculaActual) {
            actual.setIzquierdo(insertarRecursivo(actual.getIzquierdo(), e, insertado));
        } else if (matriculaNueva > matriculaActual) {
            actual.setDerecho(insertarRecursivo(actual.getDerecho(), e, insertado));
        } else {
            // Matrícula duplicada: no se inserta en el árbol
            insertado[0] = false;
        }

        return actual;
    }

    /**
     * Realiza una búsqueda binaria recursiva en el ABB por matrícula en O(log n) promedio.
     *
     * @param matricula Matrícula a localizar.
     * @return El objeto Estudiante encontrado, o null si no existe en el padrón.
     */
    public Estudiante buscarPorMatricula(int matricula) {
        return buscarRecursivo(raiz, matricula);
    }

    private Estudiante buscarRecursivo(NodoABB actual, int matricula) {
        if (actual == null) {
            return null;
        }

        int matriculaActual = actual.getEstudiante().getMatricula();
        if (matricula == matriculaActual) {
            return actual.getEstudiante();
        } else if (matricula < matriculaActual) {
            return buscarRecursivo(actual.getIzquierdo(), matricula);
        } else {
            return buscarRecursivo(actual.getDerecho(), matricula);
        }
    }

    /**
     * Imprime el acta oficial de estudiantes ordenada ascendentemente por matrícula
     * mediante recorrido Inorden (izquierdo - raíz - derecho).
     */
    public void imprimirActaInorden() {
        if (raiz == null) {
            System.out.println("El padrón institucional se encuentra vacío.");
            return;
        }
        System.out.println("=== ACTA OFICIAL DEL PADRÓN INSTITUCIONAL (ORDEN INORDEN) ===");
        recorridoInorden(raiz);
        System.out.println("Total de estudiantes registrados: " + contarEstudiantes());
    }

    private void recorridoInorden(NodoABB actual) {
        if (actual == null) {
            return;
        }
        recorridoInorden(actual.getIzquierdo());
        System.out.println("  - " + actual.getEstudiante());
        recorridoInorden(actual.getDerecho());
    }

    /**
     * Verifica si el padrón no contiene estudiantes.
     *
     * @return true si la raíz es nula.
     */
    public boolean estaVacio() {
        return raiz == null;
    }

    /**
     * Cuenta recursivamente el número total de estudiantes registrados en el ABB.
     *
     * @return Cantidad total de nodos en el árbol.
     */
    public int contarEstudiantes() {
        return contarRecursivo(raiz);
    }

    private int contarRecursivo(NodoABB actual) {
        if (actual == null) {
            return 0;
        }
        return 1 + contarRecursivo(actual.getIzquierdo()) + contarRecursivo(actual.getDerecho());
    }

    /**
     * Obtiene un arreglo con todos los estudiantes del padrón ordenados
     * ascendentemente por matrícula mediante recorrido Inorden (sin usar java.util).
     *
     * @return Arreglo de estudiantes ordenado por matrícula.
     */
    public Estudiante[] obtenerEstudiantesInorden() {
        int total = contarEstudiantes();
        Estudiante[] resultado = new Estudiante[total];
        int[] indice = {0};
        llenarInorden(raiz, resultado, indice);
        return resultado;
    }

    private void llenarInorden(NodoABB actual, Estudiante[] resultado, int[] indice) {
        if (actual == null) {
            return;
        }
        llenarInorden(actual.getIzquierdo(), resultado, indice);
        resultado[indice[0]] = actual.getEstudiante();
        indice[0]++;
        llenarInorden(actual.getDerecho(), resultado, indice);
    }
}
