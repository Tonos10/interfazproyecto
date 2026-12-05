package com.sistema.ui;

import com.sistema.logica.ControlEscolar;
import com.sistema.modelo.Estudiante;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSplitPane;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

/**
 * Interfaz gráfica de usuario (Swing) para el Sistema de Gestión Académica
 * y Control Escolar. Diseñada sin utilizar colecciones de java.util.
 */
public class VentanaPrincipal extends JFrame {

    private static final Color COLOR_PRIMARIO = new Color(25, 78, 132);
    private static final Color COLOR_EXITO = new Color(33, 128, 72);
    private static final Color COLOR_ALERTA = new Color(186, 56, 48);
    private static final Color COLOR_INFO = new Color(41, 108, 168);
    private static final Color COLOR_FONDO = new Color(245, 247, 250);
    private static final Color COLOR_TARJETA = Color.WHITE;

    private static final Font FUENTE_TITULO = new Font("Segoe UI", Font.BOLD, 18);
    private static final Font FUENTE_SUBTITULO = new Font("Segoe UI", Font.PLAIN, 13);
    private static final Font FUENTE_NORMAL = new Font("Segoe UI", Font.PLAIN, 13);
    private static final Font FUENTE_NEGRITA = new Font("Segoe UI", Font.BOLD, 13);

    private final ControlEscolar control;

    // Indicadores del encabezado
    private JLabel lblMateriaInfo;
    private JLabel lblCupoInfo;
    private JLabel lblEsperaInfo;
    private JLabel lblPadronInfo;

    // Pestañas
    private JTabbedPane pestanas;

    // Controles Pestaña 1: Padrón Institucional (ABB)
    private JTextField txtRegMatricula;
    private JTextField txtRegNombre;
    private JComboBox<String> cmbRegCarrera;
    private JTextField txtRegPromedio;
    private JTextField txtBuscarMatricula;
    private DefaultTableModel modeloTablaPadron;
    private JTable tablaPadron;

    // Controles Pestaña 2: Inscripciones, Bajas y Lista de Espera
    private JTextField txtAccionMatricula;
    private DefaultTableModel modeloTablaInscritos;
    private JTable tablaInscritos;
    private DefaultTableModel modeloTablaEspera;
    private JTable tablaEspera;

    // Bitácora inferior
    private JTextArea txtBitacora;

    /**
     * Construye e inicializa la ventana principal del sistema.
     */
    public VentanaPrincipal() {
        this.control = new ControlEscolar();
        configurarVentana();
        inicializarComponentes();
        actualizarVistas();
        agregarLog("Sistema iniciado. Grupo activo: " + control.getMateria());
    }

    private void configurarVentana() {
        setTitle("Sistema de Gestión Académica y Control Escolar");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1060, 740);
        setMinimumSize(new Dimension(900, 620));
        setLocationRelativeTo(null);
        getContentPane().setBackground(COLOR_FONDO);
        setLayout(new BorderLayout(10, 10));
    }

    private void inicializarComponentes() {
        add(crearPanelEncabezado(), BorderLayout.NORTH);

        pestanas = new JTabbedPane();
        pestanas.setFont(FUENTE_NEGRITA);
        pestanas.addTab("1. Padrón Institucional (ABB)", crearPanelPadron());
        pestanas.addTab("2. Inscripciones, Bajas y Lista de Espera", crearPanelControlGrupo());

        JPanel panelCentral = new JPanel(new BorderLayout(8, 8));
        panelCentral.setBackground(COLOR_FONDO);
        panelCentral.setBorder(new EmptyBorder(0, 12, 12, 12));
        panelCentral.add(pestanas, BorderLayout.CENTER);
        panelCentral.add(crearPanelBitacora(), BorderLayout.SOUTH);

        add(panelCentral, BorderLayout.CENTER);
    }

    private JPanel crearPanelEncabezado() {
        JPanel encabezado = new JPanel(new BorderLayout(12, 8));
        encabezado.setBackground(COLOR_PRIMARIO);
        encabezado.setBorder(new EmptyBorder(14, 18, 14, 18));

        JPanel panelTitulos = new JPanel();
        panelTitulos.setOpaque(false);
        panelTitulos.setLayout(new BoxLayout(panelTitulos, BoxLayout.Y_AXIS));

        JLabel lblTitulo = new JLabel("Sistema de Gestión Académica y Control Escolar");
        lblTitulo.setFont(FUENTE_TITULO);
        lblTitulo.setForeground(Color.WHITE);

        lblMateriaInfo = new JLabel();
        lblMateriaInfo.setFont(FUENTE_SUBTITULO);
        lblMateriaInfo.setForeground(new Color(215, 230, 248));

        panelTitulos.add(lblTitulo);
        panelTitulos.add(Box.createVerticalStrut(3));
        panelTitulos.add(lblMateriaInfo);

        JPanel panelDerecho = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 4));
        panelDerecho.setOpaque(false);

        lblPadronInfo = crearEtiquetaEstado(new Color(45, 105, 165));
        lblCupoInfo = crearEtiquetaEstado(COLOR_EXITO);
        lblEsperaInfo = crearEtiquetaEstado(new Color(180, 115, 20));

        JButton btnDatosPrueba = crearBoton("Cargar datos de prueba", new Color(240, 244, 248), COLOR_PRIMARIO);
        btnDatosPrueba.addActionListener(e -> accionCargarDatosPrueba());

        panelDerecho.add(lblPadronInfo);
        panelDerecho.add(lblCupoInfo);
        panelDerecho.add(lblEsperaInfo);
        panelDerecho.add(btnDatosPrueba);

        encabezado.add(panelTitulos, BorderLayout.WEST);
        encabezado.add(panelDerecho, BorderLayout.EAST);

        return encabezado;
    }

    private JLabel crearEtiquetaEstado(Color fondo) {
        JLabel lbl = new JLabel(" ", SwingConstants.CENTER);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 12));
        lbl.setForeground(Color.WHITE);
        lbl.setBackground(fondo);
        lbl.setOpaque(true);
        lbl.setBorder(new EmptyBorder(6, 10, 6, 10));
        return lbl;
    }

    private JPanel crearPanelPadron() {
        JPanel contenedor = new JPanel(new BorderLayout(12, 12));
        contenedor.setBackground(COLOR_FONDO);
        contenedor.setBorder(new EmptyBorder(10, 10, 10, 10));

        // Panel izquierdo: Formulario de registro (RF1)
        JPanel panelFormulario = new JPanel(new GridBagLayout());
        panelFormulario.setBackground(COLOR_TARJETA);
        panelFormulario.setBorder(crearBordeTitulado("Registrar Estudiante en Padrón (RF1)"));
        panelFormulario.setPreferredSize(new Dimension(340, 0));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 8, 6, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        gbc.gridx = 0;

        txtRegMatricula = new JTextField();
        txtRegMatricula.setFont(FUENTE_NORMAL);
        txtRegMatricula.setToolTipText("Número entero de 7 u 8 dígitos (ej. 20240015)");

        txtRegNombre = new JTextField();
        txtRegNombre.setFont(FUENTE_NORMAL);

        String[] carrerasSugeridas = {
                "Ingeniería en Sistemas",
                "Ingeniería en Software",
                "Ciencias de la Computación",
                "Tecnologías de la Información"
        };
        cmbRegCarrera = new JComboBox<>(carrerasSugeridas);
        cmbRegCarrera.setEditable(true);
        cmbRegCarrera.setFont(FUENTE_NORMAL);

        txtRegPromedio = new JTextField();
        txtRegPromedio.setFont(FUENTE_NORMAL);
        txtRegPromedio.setToolTipText("Escala de 0.0 a 10.0");

        int fila = 0;
        fila = agregarCampoFormulario(panelFormulario, gbc, fila, "Matrícula (7 u 8 dígitos):", txtRegMatricula);
        fila = agregarCampoFormulario(panelFormulario, gbc, fila, "Nombre completo:", txtRegNombre);
        fila = agregarCampoFormulario(panelFormulario, gbc, fila, "Carrera:", cmbRegCarrera);
        fila = agregarCampoFormulario(panelFormulario, gbc, fila, "Promedio general (0.0 - 10.0):", txtRegPromedio);

        JPanel panelBotonesRegistro = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
        panelBotonesRegistro.setOpaque(false);

        JButton btnRegistrar = crearBoton("Registrar en Padrón", COLOR_EXITO, Color.WHITE);
        btnRegistrar.addActionListener(e -> accionRegistrarEstudiante());

        JButton btnLimpiar = crearBoton("Limpiar", new Color(226, 230, 235), Color.DARK_GRAY);
        btnLimpiar.addActionListener(e -> limpiarFormularioRegistro());

        panelBotonesRegistro.add(btnRegistrar);
        panelBotonesRegistro.add(btnLimpiar);

        gbc.gridy = fila++;
        gbc.insets = new Insets(12, 6, 6, 6);
        panelFormulario.add(panelBotonesRegistro, gbc);

        JTextArea notaReglas = new JTextArea(
                "Reglas del Padrón (ABB):\n"
                        + "• Matrícula única de 7 u 8 dígitos.\n"
                        + "• Promedio válido en [0.0, 10.0].\n"
                        + "• Ordenamiento automático ascendente.\n"
                        + "• Promedio mínimo >= 7.0 para inscribir."
        );
        notaReglas.setEditable(false);
        notaReglas.setOpaque(false);
        notaReglas.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        notaReglas.setForeground(new Color(90, 98, 110));
        notaReglas.setLineWrap(true);
        notaReglas.setWrapStyleWord(true);

        gbc.gridy = fila;
        gbc.weighty = 1.0;
        gbc.anchor = GridBagConstraints.NORTH;
        panelFormulario.add(notaReglas, gbc);

        // Panel derecho: Búsqueda y Tabla Inorden
        JPanel panelTabla = new JPanel(new BorderLayout(8, 8));
        panelTabla.setBackground(COLOR_TARJETA);
        panelTabla.setBorder(crearBordeTitulado("Acta Oficial del Padrón (Recorrido Inorden)"));

        JPanel barraBusqueda = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
        barraBusqueda.setOpaque(false);

        JLabel lblBuscar = new JLabel("Buscar matrícula:");
        lblBuscar.setFont(FUENTE_NORMAL);
        txtBuscarMatricula = new JTextField(12);
        txtBuscarMatricula.setFont(FUENTE_NORMAL);

        JButton btnBuscar = crearBoton("Buscar (ABB)", COLOR_INFO, Color.WHITE);
        btnBuscar.addActionListener(e -> accionBuscarEnPadron());

        JButton btnVerTodos = crearBoton("Mostrar todos", new Color(226, 230, 235), Color.DARK_GRAY);
        btnVerTodos.addActionListener(e -> actualizarTablaPadron(null));

        barraBusqueda.add(lblBuscar);
        barraBusqueda.add(txtBuscarMatricula);
        barraBusqueda.add(btnBuscar);
        barraBusqueda.add(btnVerTodos);

        String[] columnasPadron = {"Matrícula", "Nombre Completo", "Carrera", "Promedio"};
        modeloTablaPadron = crearModeloSoloLectura(columnasPadron);
        tablaPadron = configurarTabla(modeloTablaPadron);

        // Al seleccionar una fila, copiar su matrícula al panel de inscripciones
        tablaPadron.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && tablaPadron.getSelectedRow() != -1) {
                Object val = tablaPadron.getValueAt(tablaPadron.getSelectedRow(), 0);
                if (val != null) {
                    txtAccionMatricula.setText(val.toString());
                }
            }
        });

        JPanel barraInferiorPadron = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 4));
        barraInferiorPadron.setOpaque(false);
        JButton btnIrInscribir = crearBoton("Usar seleccionado para Inscribir →", COLOR_PRIMARIO, Color.WHITE);
        btnIrInscribir.addActionListener(e -> {
            int filaSel = tablaPadron.getSelectedRow();
            if (filaSel == -1) {
                mostrarAviso("Seleccione primero un estudiante de la tabla.");
                return;
            }
            txtAccionMatricula.setText(tablaPadron.getValueAt(filaSel, 0).toString());
            pestanas.setSelectedIndex(1);
        });
        barraInferiorPadron.add(btnIrInscribir);

        panelTabla.add(barraBusqueda, BorderLayout.NORTH);
        panelTabla.add(new JScrollPane(tablaPadron), BorderLayout.CENTER);
        panelTabla.add(barraInferiorPadron, BorderLayout.SOUTH);

        contenedor.add(panelFormulario, BorderLayout.WEST);
        contenedor.add(panelTabla, BorderLayout.CENTER);

        return contenedor;
    }

    private JPanel crearPanelControlGrupo() {
        JPanel contenedor = new JPanel(new BorderLayout(12, 12));
        contenedor.setBackground(COLOR_FONDO);
        contenedor.setBorder(new EmptyBorder(10, 10, 10, 10));

        // Barra superior de acciones rápidas (RF2, RF3, RF4)
        JPanel panelAcciones = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 8));
        panelAcciones.setBackground(COLOR_TARJETA);
        panelAcciones.setBorder(crearBordeTitulado("Operaciones de Grupo (RF2, RF3, RF4)"));

        JLabel lblMat = new JLabel("Matrícula del estudiante:");
        lblMat.setFont(FUENTE_NEGRITA);
        txtAccionMatricula = new JTextField(12);
        txtAccionMatricula.setFont(FUENTE_NORMAL);

        JButton btnInscribir = crearBoton("Solicitar Inscripción (RF2)", COLOR_EXITO, Color.WHITE);
        btnInscribir.addActionListener(e -> accionSolicitarInscripcion());

        JButton btnBaja = crearBoton("Procesar Baja (RF3)", COLOR_ALERTA, Color.WHITE);
        btnBaja.addActionListener(e -> accionProcesarBaja());

        JButton btnConsultarTurno = crearBoton("Consultar Turno (RF4)", COLOR_INFO, Color.WHITE);
        btnConsultarTurno.addActionListener(e -> accionConsultarTurno());

        panelAcciones.add(lblMat);
        panelAcciones.add(txtAccionMatricula);
        panelAcciones.add(btnInscribir);
        panelAcciones.add(btnBaja);
        panelAcciones.add(btnConsultarTurno);

        // Panel izquierdo: Alumnos inscritos
        JPanel panelInscritos = new JPanel(new BorderLayout(6, 6));
        panelInscritos.setBackground(COLOR_TARJETA);
        panelInscritos.setBorder(crearBordeTitulado("Alumnos Inscritos (Máximo " + control.getMateria().getCupoMaximo() + ")"));

        String[] colInscritos = {"#", "Matrícula", "Nombre Completo", "Carrera", "Promedio"};
        modeloTablaInscritos = crearModeloSoloLectura(colInscritos);
        tablaInscritos = configurarTabla(modeloTablaInscritos);
        tablaInscritos.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && tablaInscritos.getSelectedRow() != -1) {
                txtAccionMatricula.setText(tablaInscritos.getValueAt(tablaInscritos.getSelectedRow(), 1).toString());
            }
        });

        JPanel pieInscritos = new JPanel(new FlowLayout(FlowLayout.RIGHT, 6, 2));
        pieInscritos.setOpaque(false);
        JButton btnBajaSeleccionado = crearBoton("Dar de baja al seleccionado", COLOR_ALERTA, Color.WHITE);
        btnBajaSeleccionado.addActionListener(e -> {
            int filaSel = tablaInscritos.getSelectedRow();
            if (filaSel == -1) {
                mostrarAviso("Seleccione un alumno inscrito de la tabla para darlo de baja.");
                return;
            }
            txtAccionMatricula.setText(tablaInscritos.getValueAt(filaSel, 1).toString());
            accionProcesarBaja();
        });
        pieInscritos.add(btnBajaSeleccionado);

        panelInscritos.add(new JScrollPane(tablaInscritos), BorderLayout.CENTER);
        panelInscritos.add(pieInscritos, BorderLayout.SOUTH);

        // Panel derecho: Lista de espera (FIFO)
        JPanel panelEspera = new JPanel(new BorderLayout(6, 6));
        panelEspera.setBackground(COLOR_TARJETA);
        panelEspera.setBorder(crearBordeTitulado("Lista de Espera (Lista Enlazada Simple FIFO)"));

        String[] colEspera = {"Turno #", "Matrícula", "Nombre Completo", "Promedio"};
        modeloTablaEspera = crearModeloSoloLectura(colEspera);
        tablaEspera = configurarTabla(modeloTablaEspera);
        tablaEspera.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && tablaEspera.getSelectedRow() != -1) {
                txtAccionMatricula.setText(tablaEspera.getValueAt(tablaEspera.getSelectedRow(), 1).toString());
            }
        });

        JPanel pieEspera = new JPanel(new FlowLayout(FlowLayout.RIGHT, 6, 2));
        pieEspera.setOpaque(false);
        JButton btnTurnoSeleccionado = crearBoton("Consultar turno del seleccionado", COLOR_INFO, Color.WHITE);
        btnTurnoSeleccionado.addActionListener(e -> {
            int filaSel = tablaEspera.getSelectedRow();
            if (filaSel == -1) {
                mostrarAviso("Seleccione un alumno de la lista de espera.");
                return;
            }
            txtAccionMatricula.setText(tablaEspera.getValueAt(filaSel, 1).toString());
            accionConsultarTurno();
        });
        pieEspera.add(btnTurnoSeleccionado);

        panelEspera.add(new JScrollPane(tablaEspera), BorderLayout.CENTER);
        panelEspera.add(pieEspera, BorderLayout.SOUTH);

        JSplitPane divisor = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, panelInscritos, panelEspera);
        divisor.setResizeWeight(0.55);
        divisor.setDividerLocation(520);
        divisor.setBorder(null);

        contenedor.add(panelAcciones, BorderLayout.NORTH);
        contenedor.add(divisor, BorderLayout.CENTER);

        return contenedor;
    }

    private JPanel crearPanelBitacora() {
        JPanel panel = new JPanel(new BorderLayout(6, 6));
        panel.setBackground(COLOR_TARJETA);
        panel.setBorder(crearBordeTitulado("Bitácora del Sistema"));
        panel.setPreferredSize(new Dimension(0, 145));

        txtBitacora = new JTextArea();
        txtBitacora.setEditable(false);
        txtBitacora.setFont(new Font("Consolas", Font.PLAIN, 12));
        txtBitacora.setBackground(new Color(250, 251, 252));
        txtBitacora.setLineWrap(true);
        txtBitacora.setWrapStyleWord(true);

        JButton btnLimpiarBitacora = crearBoton("Limpiar bitácora", new Color(226, 230, 235), Color.DARK_GRAY);
        btnLimpiarBitacora.addActionListener(e -> txtBitacora.setText(""));

        JPanel barra = new JPanel(new FlowLayout(FlowLayout.RIGHT, 4, 0));
        barra.setOpaque(false);
        barra.add(btnLimpiarBitacora);

        panel.add(new JScrollPane(txtBitacora), BorderLayout.CENTER);
        panel.add(barra, BorderLayout.SOUTH);

        return panel;
    }

    private int agregarCampoFormulario(JPanel panel, GridBagConstraints gbc, int fila, String etiqueta, Component campo) {
        JLabel lbl = new JLabel(etiqueta);
        lbl.setFont(FUENTE_NEGRITA);
        gbc.gridy = fila++;
        gbc.insets = new Insets(6, 8, 2, 8);
        panel.add(lbl, gbc);

        gbc.gridy = fila++;
        gbc.insets = new Insets(0, 8, 6, 8);
        panel.add(campo, gbc);
        return fila;
    }

    private TitledBorder crearBordeTitulado(String titulo) {
        TitledBorder borde = BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(210, 216, 224)),
                titulo
        );
        borde.setTitleFont(FUENTE_NEGRITA);
        borde.setTitleColor(COLOR_PRIMARIO);
        return borde;
    }

    private JButton crearBoton(String texto, Color fondo, Color textoColor) {
        JButton btn = new JButton(texto);
        btn.setFont(FUENTE_NEGRITA);
        btn.setBackground(fondo);
        btn.setForeground(textoColor);
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setOpaque(true);
        btn.setBorder(new EmptyBorder(7, 13, 7, 13));
        return btn;
    }

    private DefaultTableModel crearModeloSoloLectura(String[] columnas) {
        return new DefaultTableModel(new Object[0][0], columnas) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
    }

    private JTable configurarTabla(DefaultTableModel modelo) {
        JTable tabla = new JTable(modelo);
        tabla.setFont(FUENTE_NORMAL);
        tabla.setRowHeight(25);
        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabla.getTableHeader().setFont(FUENTE_NEGRITA);
        tabla.getTableHeader().setReorderingAllowed(false);
        return tabla;
    }

    // ==================== ACCIONES ====================

    private void accionRegistrarEstudiante() {
        Integer matricula = parsearMatricula(txtRegMatricula.getText());
        if (matricula == null) {
            return;
        }

        String nombre = txtRegNombre.getText().trim();
        Object carreraObj = cmbRegCarrera.getEditor().getItem();
        String carrera = carreraObj != null ? carreraObj.toString().trim() : "";

        String promTexto = txtRegPromedio.getText().trim().replace(',', '.');
        double promedio;
        try {
            promedio = Double.parseDouble(promTexto);
        } catch (NumberFormatException ex) {
            mostrarError("El promedio debe ser un número decimal válido entre 0.0 y 10.0.");
            return;
        }

        boolean ok = control.registrarEstudiante(matricula, nombre, carrera, promedio);
        String mensaje = control.getUltimoMensaje();
        agregarLog(mensaje);
        actualizarVistas();

        if (ok) {
            txtAccionMatricula.setText(String.valueOf(matricula));
            limpiarFormularioRegistro();
            mostrarInfo(mensaje);
        } else {
            mostrarError(mensaje);
        }
    }

    private void accionBuscarEnPadron() {
        Integer matricula = parsearMatricula(txtBuscarMatricula.getText());
        if (matricula == null) {
            return;
        }
        Estudiante encontrado = control.buscarEstudianteEnPadron(matricula);
        if (encontrado == null) {
            String msg = "[NO ENCONTRADO] No existe estudiante con matrícula " + matricula + " en el padrón.";
            agregarLog(msg);
            mostrarAviso(msg);
            return;
        }
        actualizarTablaPadron(encontrado);
        txtAccionMatricula.setText(String.valueOf(matricula));
        String msg = "[ENCONTRADO EN ABB] " + encontrado;
        agregarLog(msg);
        mostrarInfo(msg);
    }

    private void accionSolicitarInscripcion() {
        Integer matricula = parsearMatricula(txtAccionMatricula.getText());
        if (matricula == null) {
            return;
        }
        boolean ok = control.solicitarInscripcion(matricula);
        String mensaje = control.getUltimoMensaje();
        agregarLog(mensaje);
        actualizarVistas();

        if (ok) {
            mostrarInfo(mensaje);
        } else {
            mostrarError(mensaje);
        }
    }

    private void accionProcesarBaja() {
        Integer matricula = parsearMatricula(txtAccionMatricula.getText());
        if (matricula == null) {
            return;
        }
        boolean ok = control.procesarBaja(matricula);
        String mensaje = control.getUltimoMensaje();
        agregarLog(mensaje);
        actualizarVistas();

        if (ok) {
            mostrarInfo(mensaje);
        } else {
            mostrarError(mensaje);
        }
    }

    private void accionConsultarTurno() {
        Integer matricula = parsearMatricula(txtAccionMatricula.getText());
        if (matricula == null) {
            return;
        }
        control.consultarTurnoEspera(matricula);
        String mensaje = control.getUltimoMensaje();
        agregarLog(mensaje);
        mostrarInfo(mensaje);
    }

    private void accionCargarDatosPrueba() {
        int agregados = control.cargarDatosDePrueba();
        String mensaje = control.getUltimoMensaje();
        agregarLog(mensaje);
        actualizarVistas();
        if (agregados > 0) {
            mostrarInfo(mensaje + "\nYa puede seleccionarlos de la tabla o probar inscripciones.");
        } else {
            mostrarAviso("Los estudiantes de prueba ya estaban registrados en el padrón.");
        }
    }

    private Integer parsearMatricula(String texto) {
        String limpio = texto == null ? "" : texto.trim();
        if (limpio.isEmpty()) {
            mostrarError("Ingrese una matrícula de 7 u 8 dígitos.");
            return null;
        }
        try {
            int matricula = Integer.parseInt(limpio);
            if (!control.esMatriculaValida(matricula)) {
                mostrarError("La matrícula debe ser un número entero positivo de 7 u 8 dígitos (1000000 - 99999999).");
                return null;
            }
            return matricula;
        } catch (NumberFormatException ex) {
            mostrarError("La matrícula debe contener únicamente dígitos numéricos.");
            return null;
        }
    }

    private void limpiarFormularioRegistro() {
        txtRegMatricula.setText("");
        txtRegNombre.setText("");
        txtRegPromedio.setText("");
        txtRegMatricula.requestFocusInWindow();
    }

    private void actualizarVistas() {
        actualizarEncabezado();
        actualizarTablaPadron(null);
        actualizarTablaInscritos();
        actualizarTablaEspera();
    }

    private void actualizarEncabezado() {
        int inscritos = control.getMateria().getInscritosActuales();
        int cupo = control.getMateria().getCupoMaximo();
        int espera = control.getListaEspera().getTamanio();
        int totalPadron = control.getPadron().contarEstudiantes();

        lblMateriaInfo.setText("Materia activa: [" + control.getMateria().getClaveMateria()
                + "] " + control.getMateria().getNombreMateria());
        lblPadronInfo.setText("Padrón: " + totalPadron);
        lblCupoInfo.setText("Inscritos: " + inscritos + "/" + cupo);
        lblCupoInfo.setBackground(inscritos >= cupo ? COLOR_ALERTA : COLOR_EXITO);
        lblEsperaInfo.setText("En espera: " + espera);
    }

    private void actualizarTablaPadron(Estudiante filtroUnico) {
        modeloTablaPadron.setRowCount(0);
        if (filtroUnico != null) {
            modeloTablaPadron.addRow(new Object[]{
                    filtroUnico.getMatricula(),
                    filtroUnico.getNombreCompleto(),
                    filtroUnico.getCarrera(),
                    String.format("%.2f", filtroUnico.getPromedioGeneral())
            });
            return;
        }

        Estudiante[] lista = control.obtenerPadronOrdenado();
        for (int i = 0; i < lista.length; i++) {
            Estudiante e = lista[i];
            modeloTablaPadron.addRow(new Object[]{
                    e.getMatricula(),
                    e.getNombreCompleto(),
                    e.getCarrera(),
                    String.format("%.2f", e.getPromedioGeneral())
            });
        }
    }

    private void actualizarTablaInscritos() {
        modeloTablaInscritos.setRowCount(0);
        Estudiante[] inscritos = control.obtenerAlumnosInscritos();
        for (int i = 0; i < inscritos.length; i++) {
            Estudiante e = inscritos[i];
            modeloTablaInscritos.addRow(new Object[]{
                    i + 1,
                    e.getMatricula(),
                    e.getNombreCompleto(),
                    e.getCarrera(),
                    String.format("%.2f", e.getPromedioGeneral())
            });
        }
    }

    private void actualizarTablaEspera() {
        modeloTablaEspera.setRowCount(0);
        Estudiante[] espera = control.obtenerAlumnosEnEspera();
        for (int i = 0; i < espera.length; i++) {
            Estudiante e = espera[i];
            modeloTablaEspera.addRow(new Object[]{
                    i + 1,
                    e.getMatricula(),
                    e.getNombreCompleto(),
                    String.format("%.2f", e.getPromedioGeneral())
            });
        }
    }

    private void agregarLog(String mensaje) {
        if (mensaje == null || mensaje.isEmpty()) {
            return;
        }
        txtBitacora.append(mensaje + "\n");
        txtBitacora.setCaretPosition(txtBitacora.getDocument().getLength());
    }

    private void mostrarInfo(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Control Escolar", JOptionPane.INFORMATION_MESSAGE);
    }

    private void mostrarAviso(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Aviso", JOptionPane.WARNING_MESSAGE);
    }

    private void mostrarError(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Validación", JOptionPane.ERROR_MESSAGE);
    }
}
