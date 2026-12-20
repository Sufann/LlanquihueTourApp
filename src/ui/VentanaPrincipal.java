package ui;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.util.ArrayList;

import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

import data.GestorEntidades;
import model.Cliente;
import model.Direccion;
import model.GuiaTuristico;
import model.PaqueteTuristico;
import model.Reserva;
import model.Rut;
import model.Vehiculo;
import util.RutInvalidoException;

// Ventana principal para registrar y ver entidades de la agencia
public class VentanaPrincipal extends JFrame {

    private final GestorEntidades gestor;
    private final JTextArea areaTexto;

    public VentanaPrincipal(GestorEntidades gestor) {
        this.gestor = gestor;

        setTitle("Llanquihue Tour - Gestion de Entidades");
        setSize(860, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Panel superior con botones de accion
        JPanel panelBotones = new JPanel(new FlowLayout());

        JButton btnNuevoGuia = new JButton("Agregar Guia");
        JButton btnNuevoVehiculo = new JButton("Agregar Vehiculo");
        JButton btnNuevaReserva = new JButton("Nueva Reserva");
        JButton btnBuscar = new JButton("Buscar / Filtrar");
        JButton btnVerResumen = new JButton("Ver Resumen");
        JButton btnVerInstanceof = new JButton("Analisis instanceof");

        panelBotones.add(btnNuevoGuia);
        panelBotones.add(btnNuevoVehiculo);
        panelBotones.add(btnNuevaReserva);
        panelBotones.add(btnBuscar);
        panelBotones.add(btnVerResumen);
        panelBotones.add(btnVerInstanceof);

        // Area central para mostrar los registros
        areaTexto = new JTextArea();
        areaTexto.setEditable(false);
        JScrollPane scroll = new JScrollPane(areaTexto);

        add(panelBotones, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);

        // Eventos de los botones
        btnNuevoGuia.addActionListener(e -> abrirFormularioGuia());
        btnNuevoVehiculo.addActionListener(e -> abrirFormularioVehiculo());
        btnNuevaReserva.addActionListener(e -> abrirFormularioReserva());
        btnBuscar.addActionListener(e -> abrirBusquedaOFiltro());
        btnVerResumen.addActionListener(e -> mostrarResumen());
        btnVerInstanceof.addActionListener(e -> mostrarAnalisisInstanceof());

        // Muestra el listado inicial al abrir la ventana
        mostrarResumen();
    }

    private void abrirFormularioGuia() {
        JTextField txtRut = new JTextField();
        JTextField txtNombre = new JTextField();
        JTextField txtComuna = new JTextField("Puerto Varas");
        JTextField txtIdiomas = new JTextField("Espanol, Ingles");
        JTextField txtCertificacion = new JTextField("SERNATUR");

        JPanel formulario = new JPanel(new GridLayout(0, 2, 5, 5));
        formulario.add(new JLabel("RUT (ej. 18456789-3):"));
        formulario.add(txtRut);
        formulario.add(new JLabel("Nombre:"));
        formulario.add(txtNombre);
        formulario.add(new JLabel("Comuna:"));
        formulario.add(txtComuna);
        formulario.add(new JLabel("Idiomas:"));
        formulario.add(txtIdiomas);
        formulario.add(new JLabel("Certificacion:"));
        formulario.add(txtCertificacion);

        int opcion = JOptionPane.showConfirmDialog(
                this, formulario, "Registrar Guia Turistico", JOptionPane.OK_CANCEL_OPTION
        );

        if (opcion == JOptionPane.OK_OPTION) {
            try {
                String nombre = txtNombre.getText().trim();
                String idiomas = txtIdiomas.getText().trim();
                String certificacion = txtCertificacion.getText().trim();

                if (nombre.isEmpty() || idiomas.isEmpty() || certificacion.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Completa todos los campos obligatorios.");
                    return;
                }

                Rut rut = new Rut(txtRut.getText().trim());
                Direccion direccion = new Direccion("Sin calle", "S/N", txtComuna.getText().trim(), "Los Lagos");
                GuiaTuristico guia = new GuiaTuristico(
                        rut, nombre, direccion, "guia@llanquihuetour.cl", "+56900000000",
                        "Guia Turistico", 1100000, 2026, idiomas, certificacion
                );

                gestor.agregarEntidad(guia);
                System.out.println("Nuevo guia agregado: " + guia.mostrarResumen());
                mostrarResumen();
                JOptionPane.showMessageDialog(this, "Guia registrado:\n" + guia.mostrarResumen());
            } catch (RutInvalidoException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void abrirFormularioVehiculo() {
        JTextField txtPatente = new JTextField();
        JTextField txtMarca = new JTextField();
        JTextField txtModelo = new JTextField();
        JTextField txtCapacidad = new JTextField("12");
        JCheckBox chkDisponible = new JCheckBox("Disponible", true);

        JPanel formulario = new JPanel(new GridLayout(0, 2, 5, 5));
        formulario.add(new JLabel("Patente (ej. ABCD-12):"));
        formulario.add(txtPatente);
        formulario.add(new JLabel("Marca:"));
        formulario.add(txtMarca);
        formulario.add(new JLabel("Modelo:"));
        formulario.add(txtModelo);
        formulario.add(new JLabel("Capacidad pasajeros:"));
        formulario.add(txtCapacidad);
        formulario.add(new JLabel("Estado:"));
        formulario.add(chkDisponible);

        int opcion = JOptionPane.showConfirmDialog(
                this, formulario, "Registrar Vehiculo", JOptionPane.OK_CANCEL_OPTION
        );

        if (opcion == JOptionPane.OK_OPTION) {
            try {
                String patente = txtPatente.getText().trim();
                String marca = txtMarca.getText().trim();
                String modelo = txtModelo.getText().trim();
                int capacidad = Integer.parseInt(txtCapacidad.getText().trim());

                if (patente.isEmpty() || marca.isEmpty() || modelo.isEmpty() || capacidad <= 0) {
                    JOptionPane.showMessageDialog(this, "Completa todos los campos con valores validos.");
                    return;
                }

                Vehiculo vehiculo = new Vehiculo(patente, marca, modelo, capacidad, chkDisponible.isSelected());

                gestor.agregarEntidad(vehiculo);
                System.out.println("Nuevo vehiculo agregado: " + vehiculo.mostrarResumen());
                mostrarResumen();
                JOptionPane.showMessageDialog(this, "Vehiculo registrado:\n" + vehiculo.mostrarResumen());
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "La capacidad debe ser un numero entero.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void abrirFormularioReserva() {
        ArrayList<Cliente> clientes = gestor.obtenerClientes();
        ArrayList<PaqueteTuristico> paquetes = gestor.obtenerPaquetes();

        if (clientes.isEmpty() || paquetes.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Se necesita al menos un cliente y un paquete cargado.");
            return;
        }

        String[] nombresClientes = new String[clientes.size()];
        for (int i = 0; i < clientes.size(); i++) {
            nombresClientes[i] = clientes.get(i).getNombre() + " (" + clientes.get(i).getRut() + ")";
        }

        JComboBox<String> comboClientes = new JComboBox<>(nombresClientes);
        JComboBox<PaqueteTuristico> comboPaquetes = new JComboBox<>(paquetes.toArray(new PaqueteTuristico[0]));
        JTextField txtFecha = new JTextField("2026-12-28");
        JTextField txtPersonas = new JTextField("2");

        JPanel formulario = new JPanel(new GridLayout(0, 2, 5, 5));
        formulario.add(new JLabel("Cliente:"));
        formulario.add(comboClientes);
        formulario.add(new JLabel("Paquete turistico:"));
        formulario.add(comboPaquetes);
        formulario.add(new JLabel("Fecha (AAAA-MM-DD):"));
        formulario.add(txtFecha);
        formulario.add(new JLabel("Cantidad personas:"));
        formulario.add(txtPersonas);

        int opcion = JOptionPane.showConfirmDialog(
                this, formulario, "Nueva Reserva", JOptionPane.OK_CANCEL_OPTION
        );

        if (opcion == JOptionPane.OK_OPTION) {
            try {
                int cantidad = Integer.parseInt(txtPersonas.getText().trim());
                String fecha = txtFecha.getText().trim();

                if (fecha.isEmpty() || cantidad <= 0) {
                    JOptionPane.showMessageDialog(this, "Ingresa una fecha y cantidad valida.");
                    return;
                }

                Cliente cliente = clientes.get(comboClientes.getSelectedIndex());
                PaqueteTuristico paquete = (PaqueteTuristico) comboPaquetes.getSelectedItem();
                String codigo = gestor.generarCodigoReserva();

                Reserva reserva = new Reserva(codigo, cliente, paquete, fecha, cantidad);
                if (gestor.agregarReserva(reserva)) {
                    System.out.println("Nueva reserva creada: " + reserva.mostrarResumen());
                    mostrarResumen();
                    JOptionPane.showMessageDialog(this, "Reserva registrada:\n" + reserva.mostrarResumen());
                } else {
                    JOptionPane.showMessageDialog(this, "No se pudo registrar la reserva.");
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "La cantidad de personas debe ser un numero entero.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void abrirBusquedaOFiltro() {
        String[] opciones = {
                "Buscar por texto o codigo",
                "Guia Turistico",
                "Vehiculo",
                "Colaborador Externo",
                "Cliente",
                "Paquete Turistico",
                "Reserva"
        };

        JComboBox<String> comboTipo = new JComboBox<>(opciones);
        JTextField txtConsulta = new JTextField();

        JPanel panel = new JPanel(new GridLayout(0, 2, 5, 5));
        panel.add(new JLabel("Modo / Tipo:"));
        panel.add(comboTipo);
        panel.add(new JLabel("Texto o codigo (ej. RES-01):"));
        panel.add(txtConsulta);

        int opcion = JOptionPane.showConfirmDialog(
                this, panel, "Buscar o Filtrar", JOptionPane.OK_CANCEL_OPTION
        );

        if (opcion == JOptionPane.OK_OPTION) {
            String seleccionado = (String) comboTipo.getSelectedItem();
            if ("Buscar por texto o codigo".equals(seleccionado)) {
                String texto = txtConsulta.getText().trim();
                if (texto.isEmpty()) {
                    mostrarResumen();
                    return;
                }
                // Primero intenta busqueda directa en el HashMap de reservas
                Reserva res = gestor.buscarReservaPorCodigo(texto);
                if (res != null) {
                    areaTexto.setText("=== RESERVA ENCONTRADA EN HASHMAP ===\n\n- " + res.mostrarResumen() + "\n");
                } else {
                    areaTexto.setText(gestor.buscarPorTexto(texto));
                }
            } else {
                areaTexto.setText(gestor.filtrarPorTipo(seleccionado));
            }
        }
    }

    private void mostrarResumen() {
        areaTexto.setText(gestor.obtenerResumenes());
    }

    private void mostrarAnalisisInstanceof() {
        String reporte = gestor.generarReportePorTipo();
        areaTexto.setText(reporte);
        System.out.println("\n" + reporte);
    }
}
