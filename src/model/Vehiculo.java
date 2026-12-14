package model;

// Vehiculo de la flota de la agencia
public class Vehiculo implements Registrable {

    private String patente;
    private String marca;
    private String modelo;
    private int capacidadPasajeros;
    private boolean disponible;

    public Vehiculo() {
        this.disponible = true;
    }

    public Vehiculo(String patente, String marca, String modelo, int capacidadPasajeros, boolean disponible) {
        setPatente(patente);
        this.marca = marca;
        this.modelo = modelo;
        setCapacidadPasajeros(capacidadPasajeros);
        this.disponible = disponible;
    }

    public String getPatente() {
        return patente;
    }

    public void setPatente(String patente) {
        if (patente != null && !patente.trim().isEmpty()) {
            this.patente = patente.trim().toUpperCase();
        }
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getCapacidadPasajeros() {
        return capacidadPasajeros;
    }

    public void setCapacidadPasajeros(int capacidadPasajeros) {
        if (capacidadPasajeros > 0) {
            this.capacidadPasajeros = capacidadPasajeros;
        }
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    // Clasifica el tipo de traslado segun capacidad
    public String clasificarOperacion() {
        if (capacidadPasajeros >= 12) {
            return "Transporte grupal (minibus / van grande)";
        }
        return "Traslado privado (vehiculo liviano)";
    }

    @Override
    public String mostrarResumen() {
        String estado = disponible ? "Disponible" : "En mantencion";
        return "[Vehiculo] " + marca + " " + modelo
                + " | Patente: " + patente
                + " | Capacidad: " + capacidadPasajeros + " pax"
                + " | Estado: " + estado;
    }

    @Override
    public String toString() {
        return mostrarResumen();
    }
}
