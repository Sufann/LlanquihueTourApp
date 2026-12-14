package ui;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

import data.GestorEntidades;
import model.Direccion;
import model.GuiaTuristico;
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
        setSize(760, 480);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Panel superior con botones de acción
        JPanel panelBotones = new JPanel(new FlowLayout());

        JButton btnNuevoGuia = new JButton("Agregar Guia");
        JButton btnNuevoVehiculo = new JButton("Agregar Vehiculo");
        JButton btnVerResumen = new JButton("Ver Resumen");
        JButton btnVerInstanceof = new JButton("Analisis instanceof");

        panelBotones.add(btnNuevoGuia);
        panelBotones.add(btnNuevoVehiculo);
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

    private void mostrarResumen() {
        areaTexto.setText(gestor.obtenerResumenes());
    }

    private void mostrarAnalisisInstanceof() {
        String reporte = gestor.generarReportePorTipo();
        areaTexto.setText(reporte);
        System.out.println("\n" + reporte);
    }
}
