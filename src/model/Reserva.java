package model;

// Reserva de un paquete turistico realizada por un cliente
// Usa composicion con Cliente y PaqueteTuristico
public class Reserva implements Registrable {

    private String codigo;
    private Cliente cliente;
    private PaqueteTuristico paquete;
    private String fecha;
    private int cantidadPersonas;
    private String estado;

    public Reserva(String codigo, Cliente cliente, PaqueteTuristico paquete,
                   String fecha, int cantidadPersonas) {
        this.codigo = codigo;
        this.cliente = cliente;
        this.paquete = paquete;
        this.fecha = fecha;
        setCantidadPersonas(cantidadPersonas);
        this.estado = "Confirmada";
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public PaqueteTuristico getPaquete() {
        return paquete;
    }

    public void setPaquete(PaqueteTuristico paquete) {
        this.paquete = paquete;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public int getCantidadPersonas() {
        return cantidadPersonas;
    }

    public void setCantidadPersonas(int cantidadPersonas) {
        if (cantidadPersonas > 0) {
            this.cantidadPersonas = cantidadPersonas;
        }
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    // Calcula el total base de la reserva
    public int calcularTotal() {
        if (paquete == null) {
            return 0;
        }
        return paquete.getPrecio() * cantidadPersonas;
    }

    // Sobrecarga para calcular el total aplicando porcentaje de descuento
    public int calcularTotal(int porcentajeDescuento) {
        int base = calcularTotal();
        if (porcentajeDescuento <= 0) {
            return base;
        }
        return base - (base * porcentajeDescuento / 100);
    }

    @Override
    public String mostrarResumen() {
        int total = (cliente != null && cliente.getViajesRealizados() >= 5)
                ? calcularTotal(10)
                : calcularTotal();

        return "[Reserva] " + codigo
                + " | Cliente: " + (cliente != null ? cliente.getNombre() : "Sin cliente")
                + " | Paquete: " + (paquete != null ? paquete.getNombre() : "Sin paquete")
                + " | Fecha: " + fecha
                + " | Personas: " + cantidadPersonas
                + " | Total: $" + total
                + " | Estado: " + estado;
    }

    @Override
    public String toString() {
        return mostrarResumen();
    }
}
