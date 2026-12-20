package util;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;

import model.Cliente;
import model.Direccion;
import model.Empleado;
import model.GuiaTuristico;
import model.PaqueteTuristico;
import model.Persona;
import model.Rut;

// Clase utilitaria para leer archivos .txt y convertir cada linea en objetos del modelo
public class LectorArchivos {

    // Lee personas.txt separado por ";" y devuelve la lista de personas validas
    public static ArrayList<Persona> cargarPersonas(String rutaArchivo) {
        ArrayList<Persona> lista = new ArrayList<>();
        int numeroLinea = 0;

        try (BufferedReader br = new BufferedReader(new FileReader(rutaArchivo, StandardCharsets.UTF_8))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                numeroLinea++;
                if (linea.trim().isEmpty()) {
                    continue;
                }
                try {
                    Persona persona = convertirLineaAPersona(linea);
                    if (persona != null) {
                        lista.add(persona);
                    }
                } catch (RutInvalidoException e) {
                    System.out.println("Error en personas.txt linea " + numeroLinea + ": " + e.getMessage());
                } catch (NumberFormatException | ArrayIndexOutOfBoundsException e) {
                    System.out.println("Error en personas.txt linea " + numeroLinea + ": formato invalido.");
                }
            }
        } catch (IOException e) {
            System.out.println("No se pudo leer '" + rutaArchivo + "': " + e.getMessage());
        }

        return lista;
    }

    // Lee paquetes.txt separado por ";" y devuelve la lista de paquetes turisticos
    public static ArrayList<PaqueteTuristico> cargarPaquetes(String rutaArchivo) {
        ArrayList<PaqueteTuristico> lista = new ArrayList<>();
        int numeroLinea = 0;

        try (BufferedReader br = new BufferedReader(new FileReader(rutaArchivo, StandardCharsets.UTF_8))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                numeroLinea++;
                if (linea.trim().isEmpty()) {
                    continue;
                }
                try {
                    String[] datos = linea.split(";");
                    PaqueteTuristico paquete = new PaqueteTuristico(
                            datos[0].trim(),
                            datos[1].trim(),
                            datos[2].trim(),
                            datos[3].trim(),
                            datos[4].trim(),
                            Integer.parseInt(datos[5].trim())
                    );
                    lista.add(paquete);
                } catch (NumberFormatException | ArrayIndexOutOfBoundsException e) {
                    System.out.println("Error en paquetes.txt linea " + numeroLinea + ": formato invalido.");
                }
            }
        } catch (IOException e) {
            System.out.println("No se pudo leer '" + rutaArchivo + "': " + e.getMessage());
        }

        return lista;
    }

    private static Persona convertirLineaAPersona(String linea) throws RutInvalidoException {
        String[] datos = linea.split(";");

        String tipo = datos[0].trim().toUpperCase();
        Rut rut = new Rut(datos[1].trim());
        String nombre = datos[2].trim();
        Direccion direccion = new Direccion(
                datos[3].trim(),
                datos[4].trim(),
                datos[5].trim(),
                datos[6].trim()
        );
        String email = datos[7].trim();
        String telefono = datos[8].trim();

        if (tipo.equals("GUIA")) {
            return new GuiaTuristico(
                    rut, nombre, direccion, email, telefono,
                    datos[9].trim(),
                    Integer.parseInt(datos[10].trim()),
                    Integer.parseInt(datos[11].trim()),
                    datos[12].trim(),
                    datos[13].trim()
            );
        } else if (tipo.equals("EMPLEADO")) {
            return new Empleado(
                    rut, nombre, direccion, email, telefono,
                    datos[9].trim(),
                    Integer.parseInt(datos[10].trim()),
                    Integer.parseInt(datos[11].trim())
            );
        } else if (tipo.equals("CLIENTE")) {
            return new Cliente(
                    rut, nombre, direccion, email, telefono,
                    Integer.parseInt(datos[9].trim()),
                    datos[10].trim()
            );
        } else if (tipo.equals("PROVEEDOR")) {
            return new Persona(rut, nombre, direccion, email, telefono);
        }

        return null;
    }
}
