package com.sistema.modelo;

/**
 * Entidad que representa una materia/grupo académico con cupo limitado
 * y control manual de alumnos inscritos sin utilizar colecciones de java.util.
 */
public class Materia {

    private String claveMateria;
    private String nombreMateria;
    private int cupoMaximo = 3;
    private int inscritosActuales;
    private Estudiante[] alumnosInscritos;

    /**
     * Construye una materia con el cupo máximo predeterminado de 3 alumnos.
     *
     * @param claveMateria  Clave identificadora de la asignatura.
     * @param nombreMateria Nombre oficial de la asignatura.
     */
    public Materia(String claveMateria, String nombreMateria) {
        this(claveMateria, nombreMateria, 3);
    }

    /**
     * Construye una materia especificando el cupo máximo permitido.
     *
     * @param claveMateria  Clave identificadora de la asignatura.
     * @param nombreMateria Nombre oficial de la asignatura.
     * @param cupoMaximo    Capacidad máxima de alumnos inscritos.
     */
    public Materia(String claveMateria, String nombreMateria, int cupoMaximo) {
        this.claveMateria = claveMateria;
        this.nombreMateria = nombreMateria;
        this.cupoMaximo = cupoMaximo > 0 ? cupoMaximo : 3;
        this.inscritosActuales = 0;
        this.alumnosInscritos = new Estudiante[this.cupoMaximo];
    }

    public String getClaveMateria() {
        return claveMateria;
    }

    public void setClaveMateria(String claveMateria) {
        this.claveMateria = claveMateria;
    }

    public String getNombreMateria() {
        return nombreMateria;
    }

    public void setNombreMateria(String nombreMateria) {
        this.nombreMateria = nombreMateria;
    }

    public int getCupoMaximo() {
        return cupoMaximo;
    }

    /**
     * Actualiza el cupo máximo si es mayor o igual al número actual de inscritos,
     * redimensionando manualmente el arreglo interno sin usar java.util.
     *
     * @param nuevoCupo Nuevo límite de capacidad.
     * @return true si se pudo actualizar el cupo; false en caso contrario.
     */
    public boolean setCupoMaximo(int nuevoCupo) {
        if (nuevoCupo <= 0 || nuevoCupo < inscritosActuales) {
            return false;
        }
        Estudiante[] nuevoArreglo = new Estudiante[nuevoCupo];
        for (int i = 0; i < inscritosActuales; i++) {
            nuevoArreglo[i] = alumnosInscritos[i];
        }
        this.alumnosInscritos = nuevoArreglo;
        this.cupoMaximo = nuevoCupo;
        return true;
    }

    public int getInscritosActuales() {
        return inscritosActuales;
    }

    /**
     * Verifica si aún existen lugares disponibles en el grupo.
     *
     * @return true si inscritosActuales es menor que cupoMaximo.
     */
    public boolean tieneCupoDisponible() {
        return inscritosActuales < cupoMaximo;
    }

    /**
     * Comprueba si un estudiante ya se encuentra inscrito en la materia.
     *
     * @param matricula Matrícula del estudiante a verificar.
     * @return true si el estudiante está inscrito; false en caso contrario.
     */
    public boolean estaInscrito(int matricula) {
        for (int i = 0; i < inscritosActuales; i++) {
            if (alumnosInscritos[i].getMatricula() == matricula) {
                return true;
            }
        }
        return false;
    }

    /**
     * Inscribe a un estudiante en el arreglo interno de la materia e incrementa
     * el contador de inscritos actuales.
     *
     * @param estudiante Estudiante a inscribir.
     * @return true si la inscripción fue exitosa; false si el grupo está lleno,
     *         el estudiante es nulo o ya estaba inscrito.
     */
    public boolean inscribirEstudiante(Estudiante estudiante) {
        if (estudiante == null || !tieneCupoDisponible() || estaInscrito(estudiante.getMatricula())) {
            return false;
        }
        alumnosInscritos[inscritosActuales] = estudiante;
        inscritosActuales++;
        return true;
    }

    /**
     * Da de baja a un estudiante inscrito por su matrícula, compactando el arreglo
     * interno mediante corrimiento a la izquierda y decrementando inscritosActuales en 1.
     *
     * @param matricula Matrícula del estudiante a dar de baja.
     * @return El objeto Estudiante dado de baja, o null si no estaba inscrito.
     */
    public Estudiante darDeBajaEstudiante(int matricula) {
        int indiceEncontrado = -1;
        for (int i = 0; i < inscritosActuales; i++) {
            if (alumnosInscritos[i].getMatricula() == matricula) {
                indiceEncontrado = i;
                break;
            }
        }

        if (indiceEncontrado == -1) {
            return null;
        }

        Estudiante estudianteBaja = alumnosInscritos[indiceEncontrado];

        // Corrimiento hacia la izquierda para mantener contiguos los elementos activos
        for (int j = indiceEncontrado; j < inscritosActuales - 1; j++) {
            alumnosInscritos[j] = alumnosInscritos[j + 1];
        }
        alumnosInscritos[inscritosActuales - 1] = null;
        inscritosActuales--;

        return estudianteBaja;
    }

    /**
     * Devuelve una copia manual del arreglo de alumnos actualmente inscritos.
     *
     * @return Arreglo con los estudiantes inscritos actualmente.
     */
    public Estudiante[] obtenerInscritos() {
        Estudiante[] copia = new Estudiante[inscritosActuales];
        for (int i = 0; i < inscritosActuales; i++) {
            copia[i] = alumnosInscritos[i];
        }
        return copia;
    }

    /**
     * Imprime en consola la lista de estudiantes inscritos en la materia.
     */
    public void imprimirInscritos() {
        if (inscritosActuales == 0) {
            System.out.println("  (Sin alumnos inscritos actualmente)");
            return;
        }
        for (int i = 0; i < inscritosActuales; i++) {
            System.out.println("  " + (i + 1) + ". " + alumnosInscritos[i]);
        }
    }

    @Override
    public String toString() {
        return String.format(
                "[%s] %s | Inscritos: %d/%d",
                claveMateria,
                nombreMateria,
                inscritosActuales,
                cupoMaximo
        );
    }
}
