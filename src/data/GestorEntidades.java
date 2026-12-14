package data;

import java.util.ArrayList;

import model.Cliente;
import model.ColaboradorExterno;
import model.Direccion;
import model.Empleado;
import model.GuiaTuristico;
import model.Registrable;
import model.Rut;
import model.Vehiculo;
import util.RutInvalidoException;

// Clase encargada de administrar la coleccion de entidades de la agencia
public class GestorEntidades {

    private final ArrayList<Registrable> entidades;

    public GestorEntidades() {
        this.entidades = new ArrayList<>();
    }

    public ArrayList<Registrable> getEntidades() {
        return entidades;
    }

    public void agregarEntidad(Registrable entidad) {
        if (entidad != null) {
            entidades.add(entidad);
        }
    }

    // Carga algunos registros iniciales de distintas clases en la misma colección
    public void cargarDatosIniciales() {
        try {
            agregarEntidad(new GuiaTuristico(
                    new Rut("12345678-9"), "Camila Rojas",
                    new Direccion("Av. Vicente Perez Rosales", "1250", "Llanquihue", "Los Lagos"),
                    "camila@llanquihuetour.cl", "+56987654321",
                    "Guia Senior", 1250000, 2018, "Espanol, Ingles", "SERNATUR"
            ));

            agregarEntidad(new Empleado(
                    new Rut("11111111-1"), "Pedro Antillanca",
                    new Direccion("Los Arrayanes", "77", "Frutillar", "Los Lagos"),
                    "pedro@llanquihuetour.cl", "+56955554444",
                    "Operador Logistico", 980000, 2021
            ));

            agregarEntidad(new Cliente(
                    new Rut("9876543-K"), "Matias Fuentes",
                    new Direccion("Calle Serena", "480", "Puerto Varas", "Los Lagos"),
                    "matias@gmail.com", "+56912345678",
                    7, "Frecuente"
            ));

            agregarEntidad(new ColaboradorExterno(
                    new Rut("17654321-5"), "Andrea Velasquez",
                    new Direccion("Av. Gramado", "890", "Puerto Varas", "Los Lagos"),
                    "andrea@fotosur.cl", "+56944556677",
                    "FotoSur Patagonia", "Fotografia de Expedicion", 180000
            ));
        } catch (RutInvalidoException e) {
            System.out.println("Error al cargar datos iniciales: " + e.getMessage());
        }

        agregarEntidad(new Vehiculo("LHTR-45", "Mercedes-Benz", "Sprinter", 15, true));
        agregarEntidad(new Vehiculo("PPLK-82", "Hyundai", "Staria", 9, false));
    }

    // Recorre la colección llamando al método común de la interfaz Registrable
    public String obtenerResumenes() {
        String texto = "=== LISTADO DE ENTIDADES (" + entidades.size() + ") ===\n\n";
        for (Registrable entidad : entidades) {
            texto += "- " + entidad.mostrarResumen() + "\n";
        }
        return texto;
    }

    // Recorre la colección y usa instanceof para aplicar lógica distinta según la clase
    public String generarReportePorTipo() {
        int guias = 0;
        int vehiculos = 0;
        int colaboradores = 0;
        int otros = 0;

        String texto = "=== REPORTE POLIMORFICO (instanceof) ===\n\n";

        for (Registrable entidad : entidades) {
            texto += "- " + entidad.mostrarResumen() + "\n";

            // Se evalúan primero las subclases más específicas antes que las clases padre
            if (entidad instanceof GuiaTuristico) {
                GuiaTuristico g = (GuiaTuristico) entidad;
                guias++;
                String tipoTour = g.esMultilingue() ? "Tour internacional" : "Tour nacional";
                texto += "   -> Guia: " + tipoTour + " | Certificacion: " + g.getCertificacion() + "\n";

            } else if (entidad instanceof ColaboradorExterno) {
                ColaboradorExterno c = (ColaboradorExterno) entidad;
                colaboradores++;
                texto += "   -> Colaborador: " + c.obtenerDetalleConvenio() + "\n";

            } else if (entidad instanceof Empleado) {
                Empleado e = (Empleado) entidad;
                otros++;
                texto += "   -> Empleado interno: " + e.getCargo() + "\n";

            } else if (entidad instanceof Cliente) {
                Cliente cli = (Cliente) entidad;
                otros++;
                String beneficio = cli.getViajesRealizados() >= 5 ? "Tiene descuento frecuente" : "Tarifa normal";
                texto += "   -> Cliente: " + beneficio + "\n";

            } else if (entidad instanceof Vehiculo) {
                Vehiculo v = (Vehiculo) entidad;
                vehiculos++;
                String estado = v.isDisponible() ? "Listo para salir" : "En mantencion";
                texto += "   -> Vehiculo: " + v.clasificarOperacion() + " | " + estado + "\n";
            }
        }

        texto += "\n--- TOTALES ---\n";
        texto += "Guias Turisticos: " + guias + "\n";
        texto += "Vehiculos: " + vehiculos + "\n";
        texto += "Colaboradores Externos: " + colaboradores + "\n";
        texto += "Otras personas (Empleados/Clientes): " + otros + "\n";
        return texto;
    }
}
