package model;

// Colaborador externo que presta servicios puntuales a la agencia
public class ColaboradorExterno extends Persona {

    private String empresa;
    private String servicio;
    private int tarifaPorServicio;

    public ColaboradorExterno() {
        super();
    }

    public ColaboradorExterno(Rut rut, String nombre, Direccion direccion, String email, String telefono,
                              String empresa, String servicio, int tarifaPorServicio) {
        super(rut, nombre, direccion, email, telefono);
        this.empresa = empresa;
        this.servicio = servicio;
        setTarifaPorServicio(tarifaPorServicio);
    }

    public String getEmpresa() {
        return empresa;
    }

    public void setEmpresa(String empresa) {
        this.empresa = empresa;
    }

    public String getServicio() {
        return servicio;
    }

    public void setServicio(String servicio) {
        this.servicio = servicio;
    }

    public int getTarifaPorServicio() {
        return tarifaPorServicio;
    }

    public void setTarifaPorServicio(int tarifaPorServicio) {
        if (tarifaPorServicio >= 0) {
            this.tarifaPorServicio = tarifaPorServicio;
        }
    }

    // Resumen del convenio con la empresa externa
    public String obtenerDetalleConvenio() {
        return "Convenio externo con " + empresa + " (" + servicio + ") - Tarifa base: $" + tarifaPorServicio;
    }

    @Override
    public String getTipo() {
        return "Colaborador Externo";
    }

    @Override
    public String mostrarResumen() {
        return "[Colaborador Externo] " + getNombre()
                + " | RUT: " + getRut()
                + " | Empresa: " + empresa
                + " | Servicio: " + servicio
                + " | Tarifa: $" + tarifaPorServicio;
    }

    @Override
    public String toString() {
        return super.toString()
                + " | Empresa: " + empresa
                + " | Servicio: " + servicio
                + " | Tarifa: $" + tarifaPorServicio;
    }
}
