package model;

// Paquete turistico ofrecido por la agencia
public class PaqueteTuristico implements Registrable {

    private String codigo;
    private String nombre;
    private String destino;
    private String horario;
    private String actividad;
    private int precio;
    private GuiaTuristico guiaResponsable;

    public PaqueteTuristico(String codigo, String nombre, String destino, String horario,
                            String actividad, int precio) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.destino = destino;
        this.horario = horario;
        this.actividad = actividad;
        setPrecio(precio);
    }

    // Sobrecarga de constructor cuando el paquete ya tiene guia asignado
    public PaqueteTuristico(String codigo, String nombre, String destino, String horario,
                            String actividad, int precio, GuiaTuristico guiaResponsable) {
        this(codigo, nombre, destino, horario, actividad, precio);
        this.guiaResponsable = guiaResponsable;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDestino() {
        return destino;
    }

    public void setDestino(String destino) {
        this.destino = destino;
    }

    public String getHorario() {
        return horario;
    }

    public void setHorario(String horario) {
        this.horario = horario;
    }

    public String getActividad() {
        return actividad;
    }

    public void setActividad(String actividad) {
        this.actividad = actividad;
    }

    public int getPrecio() {
        return precio;
    }

    public void setPrecio(int precio) {
        if (precio >= 0) {
            this.precio = precio;
        }
    }

    public GuiaTuristico getGuiaResponsable() {
        return guiaResponsable;
    }

    public void setGuiaResponsable(GuiaTuristico guiaResponsable) {
        this.guiaResponsable = guiaResponsable;
    }

    @Override
    public String mostrarResumen() {
        String responsable = (guiaResponsable != null) ? guiaResponsable.getNombre() : "Por asignar";
        return "[Paquete] " + codigo + " - " + nombre
                + " | Destino: " + destino
                + " | Horario: " + horario
                + " | Precio: $" + precio
                + " | Guia: " + responsable;
    }

    @Override
    public String toString() {
        return codigo + " - " + nombre + " ($" + precio + ")";
    }
}
