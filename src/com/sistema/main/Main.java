package com.sistema.main;

import com.sistema.logica.ControlEscolar;
import com.sistema.modelo.Estudiante;

import java.util.Scanner;

/**
 * Clase ejecutable con menú interactivo por consola para el
 * Sistema de Gestión Académica y Control Escolar.
 */
public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ControlEscolar control = new ControlEscolar();

        int opcion;
        do {
            mostrarMenu(control);
            opcion = leerEntero(scanner, "Seleccione una opción: ");
            System.out.println();

            switch (opcion) {
                case 1:
                    ejecutarRegistroPadron(scanner, control);
                    break;
                case 2:
                    control.imprimirActaInorden();
                    break;
                case 3:
                    ejecutarBusquedaPadron(scanner, control);
                    break;
                case 4:
                    ejecutarSolicitudInscripcion(scanner, control);
                    break;
                case 5:
                    ejecutarBajaMateria(scanner, control);
                    break;
                case 6:
                    ejecutarConsultaTurnoEspera(scanner, control);
                    break;
                case 7:
                    control.mostrarEstadoMateria();
                    break;
                case 8:
                    control.cargarDatosDePrueba();
                    break;
                case 0:
                    System.out.println("Cerrando el Sistema de Gestión Académica. ¡Hasta pronto!");
                    break;
                default:
                    System.out.println("[AVISO] Opción no válida. Ingrese un número del 0 al 8.");
                    break;
            }
            System.out.println();
        } while (opcion != 0);

        scanner.close();
    }

    private static void mostrarMenu(ControlEscolar control) {
        System.out.println("==================================================================");
        System.out.println("   SISTEMA DE GESTIÓN ACADÉMICA Y CONTROL ESCOLAR");
        System.out.println("   Grupo activo: " + control.getMateria()
                + " | En espera: " + control.getListaEspera().getTamanio());
        System.out.println("==================================================================");
        System.out.println("  1. Registrar estudiante al padrón institucional (RF1)");
        System.out.println("  2. Imprimir acta oficial del padrón (Recorrido Inorden)");
        System.out.println("  3. Buscar estudiante en el padrón por matrícula");
        System.out.println("  4. Solicitar inscripción a materia (RF2 - Validación cruzada)");
        System.out.println("  5. Procesar baja de materia (RF3 - Corrimiento automático)");
        System.out.println("  6. Consultar turno en lista de espera (RF4)");
        System.out.println("  7. Ver inscritos y lista de espera del grupo");
        System.out.println("  8. Cargar datos de prueba al padrón");
        System.out.println("  0. Salir");
        System.out.println("------------------------------------------------------------------");
    }

    private static void ejecutarRegistroPadron(Scanner scanner, ControlEscolar control) {
        System.out.println("--- REGISTRO DE ESTUDIANTE AL PADRÓN INSTITUCIONAL ---");
        int matricula = leerMatricula(scanner);
        String nombre = leerTextoNoVacio(scanner, "Nombre completo: ");
        String carrera = leerTextoNoVacio(scanner, "Carrera: ");
        double promedio = leerPromedio(scanner);

        control.registrarEstudiante(matricula, nombre, carrera, promedio);
    }

    private static void ejecutarBusquedaPadron(Scanner scanner, ControlEscolar control) {
        System.out.println("--- BÚSQUEDA EN PADRÓN INSTITUCIONAL (ABB) ---");
        int matricula = leerMatricula(scanner);
        Estudiante encontrado = control.buscarEstudianteEnPadron(matricula);
        if (encontrado != null) {
            System.out.println("[ENCONTRADO] " + encontrado);
        } else {
            System.out.println("[NO ENCONTRADO] No existe ningún estudiante con matrícula " + matricula + ".");
        }
    }

    private static void ejecutarSolicitudInscripcion(Scanner scanner, ControlEscolar control) {
        System.out.println("--- SOLICITUD DE INSCRIPCIÓN A MATERIA ---");
        int matricula = leerMatricula(scanner);
        control.solicitarInscripcion(matricula);
    }

    private static void ejecutarBajaMateria(Scanner scanner, ControlEscolar control) {
        System.out.println("--- BAJA DE MATERIA Y CORRIMIENTO AUTOMÁTICO ---");
        int matricula = leerMatricula(scanner);
        control.procesarBaja(matricula);
    }

    private static void ejecutarConsultaTurnoEspera(Scanner scanner, ControlEscolar control) {
        System.out.println("--- CONSULTA DE TURNO EN LISTA DE ESPERA ---");
        int matricula = leerMatricula(scanner);
        control.consultarTurnoEspera(matricula);
    }

    private static int leerEntero(Scanner scanner, String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String entrada = scanner.nextLine().trim();
            try {
                return Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                System.out.println("[ERROR DE ENTRADA] Debe ingresar un número entero válido.");
            }
        }
    }

    private static int leerMatricula(Scanner scanner) {
        while (true) {
            int matricula = leerEntero(scanner, "Matrícula (7 u 8 dígitos): ");
            if (matricula >= ControlEscolar.MATRICULA_MINIMA
                    && matricula <= ControlEscolar.MATRICULA_MAXIMA) {
                return matricula;
            }
            System.out.println("[ERROR DE VALIDACIÓN] La matrícula debe ser positiva de 7 u 8 dígitos (1000000 - 99999999).");
        }
    }

    private static double leerPromedio(Scanner scanner) {
        while (true) {
            System.out.print("Promedio general (0.0 a 10.0): ");
            String entrada = scanner.nextLine().trim().replace(',', '.');
            try {
                double promedio = Double.parseDouble(entrada);
                if (!Double.isNaN(promedio) && !Double.isInfinite(promedio)
                        && promedio >= 0.0 && promedio <= 10.0) {
                    return promedio;
                }
                System.out.println("[ERROR DE VALIDACIÓN] El promedio debe estar entre 0.0 y 10.0.");
            } catch (NumberFormatException e) {
                System.out.println("[ERROR DE ENTRADA] Debe ingresar un número decimal válido.");
            }
        }
    }

    private static String leerTextoNoVacio(Scanner scanner, String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String texto = scanner.nextLine().trim();
            if (!texto.isEmpty()) {
                return texto;
            }
            System.out.println("[ERROR DE ENTRADA] Este campo no puede quedar vacío.");
        }
    }
}
