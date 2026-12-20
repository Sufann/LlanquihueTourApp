package data;

import java.util.ArrayList;
import java.util.HashMap;

import model.Cliente;
import model.ColaboradorExterno;
import model.Direccion;
import model.Empleado;
import model.GuiaTuristico;
import model.PaqueteTuristico;
import model.Persona;
import model.Registrable;
import model.Reserva;
import model.Rut;
import model.Vehiculo;
import util.LectorArchivos;
import util.RutInvalidoException;

// Clase encargada de administrar la coleccion de entidades y reservas de la agencia
public class GestorEntidades {

    private final ArrayList<Registrable> entidades;
    private final HashMap<String, Reserva> reservasPorCodigo;

    public GestorEntidades() {
        this.entidades = new ArrayList<>();
        this.reservasPorCodigo = new HashMap<>();
    }

    public ArrayList<Registrable> getEntidades() {
        return entidades;
    }

    public void agregarEntidad(Registrable entidad) {
        if (entidad != null) {
            entidades.add(entidad);
        }
    }

    // Guarda la reserva en la coleccion general y en el mapa indexado por codigo
    public boolean agregarReserva(Reserva reserva) {
        if (reserva == null || reservasPorCodigo.containsKey(reserva.getCodigo().toUpperCase())) {
            return false;
        }
        reservasPorCodigo.put(reserva.getCodigo().toUpperCase(), reserva);
        entidades.add(reserva);
        return true;
    }

    public Reserva buscarReservaPorCodigo(String codigo) {
        if (codigo == null) {
            return null;
        }
        return reservasPorCodigo.get(codigo.trim().toUpperCase());
    }

    // Carga personas y paquetes desde archivos .txt y agrega datos operativos base
    public void cargarDatosIniciales() {
        ArrayList<Persona> personas = LectorArchivos.cargarPersonas("resources/personas.txt");
        for (Persona p : personas) {
            agregarEntidad(p);
        }

        // Colaborador externo y vehiculos de apoyo
        try {
            agregarEntidad(new ColaboradorExterno(
                    new Rut("17654321-5"), "Andrea Velasquez",
                    new Direccion("Av. Gramado", "890", "Puerto Varas", "Los Lagos"),
                    "andrea@fotosur.cl", "+56944556677",
                    "FotoSur Patagonia", "Fotografia de Expedicion", 180000
            ));
        } catch (RutInvalidoException e) {
            System.out.println("Error al cargar colaborador: " + e.getMessage());
        }

        agregarEntidad(new Vehiculo("LHTR-45", "Mercedes-Benz", "Sprinter", 15, true));
        agregarEntidad(new Vehiculo("PPLK-82", "Hyundai", "Staria", 9, false));

        // Carga paquetes desde paquetes.txt y asigna un guia disponible si existe
        GuiaTuristico primerGuia = obtenerPrimerGuia();
        ArrayList<PaqueteTuristico> paquetes = LectorArchivos.cargarPaquetes("resources/paquetes.txt");
        for (PaqueteTuristico pk : paquetes) {
            if (primerGuia != null) {
                pk.setGuiaResponsable(primerGuia);
            }
            agregarEntidad(pk);
        }

        // Crea una reserva inicial usando el primer cliente y paquete cargados
        ArrayList<Cliente> clientes = obtenerClientes();
        if (!clientes.isEmpty() && !paquetes.isEmpty()) {
            agregarReserva(new Reserva("RES-01", clientes.get(0), paquetes.get(0), "2026-12-22", 2));
        }
    }

    private GuiaTuristico obtenerPrimerGuia() {
        for (Registrable r : entidades) {
            if (r instanceof GuiaTuristico) {
                return (GuiaTuristico) r;
            }
        }
        return null;
    }

    public ArrayList<Cliente> obtenerClientes() {
        ArrayList<Cliente> lista = new ArrayList<>();
        for (Registrable r : entidades) {
            if (r instanceof Cliente) {
                lista.add((Cliente) r);
            }
        }
        return lista;
    }

    public ArrayList<PaqueteTuristico> obtenerPaquetes() {
        ArrayList<PaqueteTuristico> lista = new ArrayList<>();
        for (Registrable r : entidades) {
            if (r instanceof PaqueteTuristico) {
                lista.add((PaqueteTuristico) r);
            }
        }
        return lista;
    }

    public String generarCodigoReserva() {
        int numero = reservasPorCodigo.size() + 1;
        return String.format("RES-%02d", numero);
    }

    // Recorre la coleccion llamando al metodo comun de la interfaz Registrable
    public String obtenerResumenes() {
        String texto = "=== LISTADO DE ENTIDADES (" + entidades.size() + ") ===\n\n";
        for (Registrable entidad : entidades) {
            texto += "- " + entidad.mostrarResumen() + "\n";
        }
        return texto;
    }

    // Busca entidades cuyo resumen contenga el texto ingresado
    public String buscarPorTexto(String consulta) {
        String filtro = consulta.trim().toLowerCase();
        String texto = "=== RESULTADOS DE BUSQUEDA: \"" + consulta.trim() + "\" ===\n\n";
        int encontrados = 0;

        for (Registrable entidad : entidades) {
            String resumen = entidad.mostrarResumen();
            if (resumen.toLowerCase().contains(filtro)) {
                texto += "- " + resumen + "\n";
                encontrados++;
            }
        }

        if (encontrados == 0) {
            texto += "No se encontraron coincidencias.\n";
        } else {
            texto += "\nTotal encontrados: " + encontrados + "\n";
        }
        return texto;
    }

    // Filtra la coleccion por tipo usando instanceof
    public String filtrarPorTipo(String tipo) {
        String texto = "=== FILTRO POR TIPO: " + tipo + " ===\n\n";
        int encontrados = 0;

        for (Registrable entidad : entidades) {
            boolean coincide = false;
            if (tipo.equals("Guia Turistico") && entidad instanceof GuiaTuristico) {
                coincide = true;
            } else if (tipo.equals("Vehiculo") && entidad instanceof Vehiculo) {
                coincide = true;
            } else if (tipo.equals("Colaborador Externo") && entidad instanceof ColaboradorExterno) {
                coincide = true;
            } else if (tipo.equals("Cliente") && entidad instanceof Cliente) {
                coincide = true;
            } else if (tipo.equals("Paquete Turistico") && entidad instanceof PaqueteTuristico) {
                coincide = true;
            } else if (tipo.equals("Reserva") && entidad instanceof Reserva) {
                coincide = true;
            }

            if (coincide) {
                texto += "- " + entidad.mostrarResumen() + "\n";
                encontrados++;
            }
        }

        if (encontrados == 0) {
            texto += "No hay registros de este tipo.\n";
        } else {
            texto += "\nTotal: " + encontrados + "\n";
        }
        return texto;
    }

    // Recorre la coleccion y usa instanceof para aplicar logica distinta segun la clase
    public String generarReportePorTipo() {
        int guias = 0;
        int vehiculos = 0;
        int colaboradores = 0;
        int paquetes = 0;
        int reservas = 0;
        int otros = 0;

        String texto = "=== REPORTE POLIMORFICO (instanceof) ===\n\n";

        for (Registrable entidad : entidades) {
            texto += "- " + entidad.mostrarResumen() + "\n";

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

            } else if (entidad instanceof PaqueteTuristico) {
                PaqueteTuristico pk = (PaqueteTuristico) entidad;
                paquetes++;
                texto += "   -> Paquete: " + pk.getActividad() + " en " + pk.getDestino() + "\n";

            } else if (entidad instanceof Reserva) {
                Reserva res = (Reserva) entidad;
                reservas++;
                texto += "   -> Reserva " + res.getCodigo() + " (en HashMap): total base $" + res.calcularTotal() + "\n";

            } else if (entidad instanceof Persona) {
                otros++;
                texto += "   -> Contacto / Proveedor registrado\n";
            }
        }

        texto += "\n--- TOTALES ---\n";
        texto += "Guias Turisticos: " + guias + "\n";
        texto += "Vehiculos: " + vehiculos + "\n";
        texto += "Colaboradores Externos: " + colaboradores + "\n";
        texto += "Paquetes Turisticos: " + paquetes + "\n";
        texto += "Reservas: " + reservas + "\n";
        texto += "Otras personas (Empleados/Clientes/Proveedores): " + otros + "\n";
        return texto;
    }
}
