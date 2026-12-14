package ui;

import data.GestorEntidades;

// Clase principal de LlanquihueTourApp
public class Main {

    public static void main(String[] args) {
        GestorEntidades gestor = new GestorEntidades();
        gestor.cargarDatosIniciales();

        // Muestra el reporte inicial en consola
        System.out.println(gestor.generarReportePorTipo());

        // Abre la interfaz gráfica
        VentanaPrincipal ventana = new VentanaPrincipal(gestor);
        ventana.setVisible(true);
    }
}
