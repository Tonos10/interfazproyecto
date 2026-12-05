package com.sistema.logica;

import com.sistema.estructuras.ListaEsperaSimple;
import com.sistema.estructuras.PadronEstudiantesABB;
import com.sistema.modelo.Estudiante;
import com.sistema.modelo.Materia;

/**
 * Capa de lógica de negocio del Sistema de Gestión Académica y Control Escolar.
 * Coordina las validaciones cruzadas entre el padrón institucional (ABB),
 * el control de grupo de la materia y la lista de espera (Lista Enlazada Simple).
 */
public class ControlEscolar {

    public static final double PROMEDIO_MINIMO_INSCRIPCION = 7.0;
    public static final int MATRICULA_MINIMA = 1_000_000;
    public static final int MATRICULA_MAXIMA = 99_999_999;

    private final PadronEstudiantesABB padron;
    private final Materia materia;
    private final ListaEsperaSimple listaEspera;
    private String ultimoMensaje = "";

    /**
     * Inicializa el sistema con una materia predeterminada de cupo máximo 3.
     */
    public ControlEscolar() {
        this(new Materia("ISC-301", "Estructuras de Datos", 3));
    }

    /**
     * Inicializa el sistema con la materia especificada.
     *
     * @param materia Materia administrada por el control escolar.
     */
    public ControlEscolar(Materia materia) {
        this.padron = new PadronEstudiantesABB();
        this.materia = materia != null ? materia : new Materia("ISC-301", "Estructuras de Datos", 3);
        this.listaEspera = new ListaEsperaSimple();
    }

    public PadronEstudiantesABB getPadron() {
        return padron;
    }

    public Materia getMateria() {
        return materia;
    }

    public ListaEsperaSimple getListaEspera() {
        return listaEspera;
    }

    /**
     * Devuelve el mensaje descriptivo generado por la última operación ejecutada.
     *
     * @return Texto del último resultado o notificación del sistema.
     */
    public String getUltimoMensaje() {
        return ultimoMensaje;
    }

    private void registrarMensaje(String mensaje) {
        this.ultimoMensaje = mensaje;
        System.out.println(mensaje);
    }

    private void anexarMensaje(String linea) {
        if (this.ultimoMensaje == null || this.ultimoMensaje.isEmpty()) {
            this.ultimoMensaje = linea;
        } else {
            this.ultimoMensaje = this.ultimoMensaje + "\n" + linea;
        }
        System.out.println(linea);
    }

    /**
     * Valida que la matrícula tenga exactamente 7 u 8 dígitos numéricos positivos.
     *
     * @param matricula Matrícula a validar.
     * @return true si está en el rango [1000000, 99999999].
     */
    public boolean esMatriculaValida(int matricula) {
        return matricula >= MATRICULA_MINIMA && matricula <= MATRICULA_MAXIMA;
    }

    /**
     * Valida que el promedio general se encuentre en la escala [0.0, 10.0].
     *
     * @param promedio Promedio a validar.
     * @return true si es un valor finito entre 0.0 y 10.0 inclusive.
     */
    public boolean esPromedioValido(double promedio) {
        return !Double.isNaN(promedio) && !Double.isInfinite(promedio)
                && promedio >= 0.0 && promedio <= 10.0;
    }

    /**
     * RF1 - Registro al Padrón Institucional.
     * Valida matrícula de 7 u 8 dígitos, no duplicada, datos completos y promedio en [0.0, 10.0].
     *
     * @param matricula       Matrícula única del alumno.
     * @param nombreCompleto  Nombre completo del alumno.
     * @param carrera         Programa académico.
     * @param promedioGeneral Promedio acumulado.
     * @return true si el registro fue exitoso; false si falló alguna validación o existe duplicado.
     */
    public boolean registrarEstudiante(int matricula, String nombreCompleto, String carrera, double promedioGeneral) {
        if (!esMatriculaValida(matricula)) {
            registrarMensaje("[RECHAZADO] La matrícula debe ser un número entero positivo de 7 u 8 dígitos.");
            return false;
        }
        if (nombreCompleto == null || nombreCompleto.trim().isEmpty()) {
            registrarMensaje("[RECHAZADO] El nombre completo no puede estar vacío.");
            return false;
        }
        if (carrera == null || carrera.trim().isEmpty()) {
            registrarMensaje("[RECHAZADO] La carrera no puede estar vacía.");
            return false;
        }
        if (!esPromedioValido(promedioGeneral)) {
            registrarMensaje("[RECHAZADO] El promedio general debe estar en el rango [0.0, 10.0].");
            return false;
        }

        Estudiante nuevo = new Estudiante(
                matricula,
                nombreCompleto.trim(),
                carrera.trim(),
                promedioGeneral
        );

        boolean registrado = padron.registrarAlumno(nuevo);
        if (!registrado) {
            registrarMensaje("[RECHAZADO] Ya existe un estudiante registrado con la matrícula " + matricula + ".");
            return false;
        }

        registrarMensaje("[ÉXITO] Estudiante registrado en el padrón institucional: " + nuevo);
        return true;
    }

    /**
     * RF2 - Solicitud de Inscripción con Validación Cruzada.
     * 1. Busca en PadronEstudiantesABB (rechaza si no existe).
     * 2. Valida promedioGeneral >= 7.0.
     * 3. Si hay cupo en la materia, inscribe e incrementa inscritosActuales;
     *    si el grupo está lleno, verifica que no esté ya en lista de espera y lo encola.
     *
     * @param matricula Matrícula del estudiante solicitante.
     * @return true si quedó inscrito o agregado a la lista de espera; false si fue rechazado.
     */
    public boolean solicitarInscripcion(int matricula) {
        if (!esMatriculaValida(matricula)) {
            registrarMensaje("[RECHAZADO] Matrícula inválida. Debe tener 7 u 8 dígitos.");
            return false;
        }

        // 1. Buscar en el ABB institucional
        Estudiante estudiante = padron.buscarPorMatricula(matricula);
        if (estudiante == null) {
            registrarMensaje("[RECHAZADO] La matrícula " + matricula
                    + " no existe en el padrón institucional. Regístrelo primero.");
            return false;
        }

        // 2. Validar requisito académico de promedio >= 7.0
        if (estudiante.getPromedioGeneral() < PROMEDIO_MINIMO_INSCRIPCION) {
            registrarMensaje(String.format(
                    "[RECHAZADO] %s no cumple el promedio mínimo requerido (%.2f < %.2f).",
                    estudiante.getNombreCompleto(),
                    estudiante.getPromedioGeneral(),
                    PROMEDIO_MINIMO_INSCRIPCION
            ));
            return false;
        }

        // Evitar doble inscripción en el mismo grupo
        if (materia.estaInscrito(matricula)) {
            registrarMensaje("[AVISO] El estudiante " + estudiante.getNombreCompleto()
                    + " (" + matricula + ") ya se encuentra inscrito en " + materia.getClaveMateria() + ".");
            return false;
        }

        // 3. Verificar disponibilidad de cupo en la materia
        if (materia.getInscritosActuales() < materia.getCupoMaximo()) {
            materia.inscribirEstudiante(estudiante);
            registrarMensaje("[INSCRITO] " + estudiante.getNombreCompleto()
                    + " (" + matricula + ") quedó inscrito en " + materia.getClaveMateria()
                    + " - " + materia.getNombreMateria()
                    + ". Cupo actual: " + materia.getInscritosActuales() + "/" + materia.getCupoMaximo() + ".");
            return true;
        }

        // Grupo lleno: validar que no se forme dos veces en la lista de espera
        if (listaEspera.estaEnEspera(matricula)) {
            int turnoActual = listaEspera.obtenerPosicion(matricula);
            registrarMensaje("[RECHAZADO] El estudiante " + estudiante.getNombreCompleto()
                    + " ya está formado en la lista de espera (Turno #" + turnoActual + ").");
            return false;
        }

        listaEspera.encolarEspera(estudiante);
        int turnoAsignado = listaEspera.obtenerPosicion(matricula);
        registrarMensaje("[LISTA DE ESPERA] Grupo lleno (" + materia.getInscritosActuales() + "/"
                + materia.getCupoMaximo() + "). " + estudiante.getNombreCompleto()
                + " fue agregado a la lista de espera con el turno #" + turnoAsignado + ".");
        return true;
    }

    /**
     * RF3 - Baja de Materia y Corrimiento Automático.
     * Da de baja a un alumno inscrito decrementando inscritosActuales en 1.
     * Si la lista de espera no está vacía, desencola al primer alumno y lo inscribe automáticamente.
     *
     * @param matricula Matrícula del alumno que solicita la baja.
     * @return true si la baja se procesó correctamente; false si el alumno no estaba inscrito.
     */
    public boolean procesarBaja(int matricula) {
        if (!esMatriculaValida(matricula)) {
            registrarMensaje("[RECHAZADO] Matrícula inválida. Debe tener 7 u 8 dígitos.");
            return false;
        }

        Estudiante estudianteBaja = materia.darDeBajaEstudiante(matricula);
        if (estudianteBaja == null) {
            registrarMensaje("[NO ENCONTRADO] La matrícula " + matricula
                    + " no se encuentra inscrita en " + materia.getClaveMateria() + ".");
            return false;
        }

        registrarMensaje("[BAJA PROCESADA] Se dio de baja a " + estudianteBaja.getNombreCompleto()
                + " (" + estudianteBaja.getMatricula() + "). Lugares ocupados: "
                + materia.getInscritosActuales() + "/" + materia.getCupoMaximo() + ".");

        // Corrimiento automático si hay alumnos en la lista de espera
        if (!listaEspera.estaVacia()) {
            Estudiante promovido = listaEspera.desencolarSiguiente();
            if (promovido != null && materia.inscribirEstudiante(promovido)) {
                anexarMensaje("------------------------------------------------------------------");
                anexarMensaje("[NOTIFICACIÓN DE CORRIMIENTO AUTOMÁTICO]");
                anexarMensaje("  La vacante liberada fue asignada automáticamente al siguiente turno:");
                anexarMensaje("  -> " + promovido);
                anexarMensaje("  Cupo actualizado: " + materia.getInscritosActuales()
                        + "/" + materia.getCupoMaximo()
                        + " | Restantes en espera: " + listaEspera.getTamanio());
                anexarMensaje("------------------------------------------------------------------");
            }
        }

        return true;
    }

    /**
     * RF4 - Consulta de Turno en Lista de Espera.
     * Utiliza obtenerPosicion(matricula) para informar el lugar del estudiante en la cola.
     *
     * @param matricula Matrícula del estudiante a consultar.
     * @return Número de turno (1, 2, 3...) o -1 si no está en espera.
     */
    public int consultarTurnoEspera(int matricula) {
        if (!esMatriculaValida(matricula)) {
            registrarMensaje("[RECHAZADO] Matrícula inválida. Debe tener 7 u 8 dígitos.");
            return -1;
        }

        int turno = listaEspera.obtenerPosicion(matricula);
        if (turno != -1) {
            Estudiante e = padron.buscarPorMatricula(matricula);
            String nombre = e != null ? e.getNombreCompleto() : "Estudiante";
            registrarMensaje("[TURNO EN ESPERA] " + nombre + " (" + matricula
                    + ") ocupa el lugar #" + turno + " de " + listaEspera.getTamanio()
                    + " en la lista de espera.");
        } else {
            if (materia.estaInscrito(matricula)) {
                registrarMensaje("[INFO] La matrícula " + matricula
                        + " no está en lista de espera porque ya se encuentra INSCRITA en la materia.");
            } else if (padron.buscarPorMatricula(matricula) == null) {
                registrarMensaje("[INFO] La matrícula " + matricula
                        + " no está en lista de espera (tampoco está registrada en el padrón).");
            } else {
                registrarMensaje("[INFO] La matrícula " + matricula
                        + " no se encuentra formada en la lista de espera.");
            }
        }
        return turno;
    }

    /**
     * Busca un estudiante en el ABB institucional por matrícula.
     *
     * @param matricula Matrícula a localizar.
     * @return Estudiante encontrado o null si no existe.
     */
    public Estudiante buscarEstudianteEnPadron(int matricula) {
        return padron.buscarPorMatricula(matricula);
    }

    /**
     * Imprime el acta oficial ordenada ascendentemente por matrícula.
     */
    public void imprimirActaInorden() {
        padron.imprimirActaInorden();
    }

    /**
     * Muestra el estado completo del grupo: datos de la materia, inscritos y lista de espera.
     */
    public void mostrarEstadoMateria() {
        System.out.println("=== ESTADO ACTUAL DE LA MATERIA ===");
        System.out.println("Materia: " + materia);
        System.out.println("Alumnos inscritos:");
        materia.imprimirInscritos();
        System.out.println("Lista de espera (" + listaEspera.getTamanio() + " en cola):");
        listaEspera.imprimirListaEspera();
    }

    /**
     * Obtiene el listado completo del padrón institucional ordenado ascendentemente.
     *
     * @return Arreglo de estudiantes del ABB en recorrido Inorden.
     */
    public Estudiante[] obtenerPadronOrdenado() {
        return padron.obtenerEstudiantesInorden();
    }

    /**
     * Obtiene los alumnos actualmente inscritos en la materia.
     *
     * @return Arreglo de estudiantes inscritos.
     */
    public Estudiante[] obtenerAlumnosInscritos() {
        return materia.obtenerInscritos();
    }

    /**
     * Obtiene los alumnos en la lista de espera en orden FIFO.
     *
     * @return Arreglo de estudiantes en espera.
     */
    public Estudiante[] obtenerAlumnosEnEspera() {
        return listaEspera.obtenerEstudiantesEnEspera();
    }

    /**
     * Carga un conjunto inicial de estudiantes de ejemplo al padrón para agilizar pruebas.
     *
     * @return Número de estudiantes nuevos agregados en esta llamada.
     */
    public int cargarDatosDePrueba() {
        System.out.println("=== CARGANDO ESTUDIANTES DE PRUEBA EN EL PADRÓN ===");
        int agregados = 0;
        if (registrarEstudiante(20240015, "Ana Sofía Ramírez López", "Ingeniería en Sistemas", 9.3)) agregados++;
        if (registrarEstudiante(20240008, "Carlos Eduardo Méndez Cruz", "Ingeniería en Sistemas", 8.5)) agregados++;
        if (registrarEstudiante(20240022, "Lucía Fernanda Torres Díaz", "Ingeniería en Software", 7.8)) agregados++;
        if (registrarEstudiante(20240031, "Diego Alejandro Morales Vega", "Ciencias de la Computación", 8.9)) agregados++;
        if (registrarEstudiante(20240004, "Valeria Guadalupe Soto Ruiz", "Ingeniería en Sistemas", 6.4)) agregados++;
        if (registrarEstudiante(20240040, "Jorge Luis Herrera Navarro", "Tecnologías de la Información", 7.2)) agregados++;
        registrarMensaje("[DATOS DE PRUEBA] Se agregaron " + agregados + " estudiantes al padrón institucional.");
        return agregados;
    }
}
