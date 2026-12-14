# LlanquihueTourApp

## Descripcion
Aplicacion de escritorio en Java (Swing) para la agencia Llanquihue Tour (Region de Los Lagos). Permite gestionar distintas entidades de la agencia (guias turisticos, empleados, clientes, colaboradores externos y vehiculos) en una misma coleccion (`ArrayList<Registrable>`), diferenciando cada tipo con `instanceof` y operando desde una ventana grafica.

## Paquetes, clases e interfaces
- `model`:
  - `Registrable` (interfaz con el metodo `mostrarResumen()`)
  - `Persona` (clase base con composicion de `Rut` y `Direccion`)
  - `Empleado`, `GuiaTuristico`, `Cliente`, `ColaboradorExterno` (subclases de `Persona`)
  - `Vehiculo` (implementa `Registrable` de forma independiente)
- `data`: `GestorEntidades` (coleccion `ArrayList<Registrable>`, carga inicial, listado y reporte con `instanceof`)
- `ui`: `VentanaPrincipal` (interfaz grafica con `JFrame` y formularios en `JOptionPane`) y `Main` (clase principal)
- `util`: `RutInvalidoException` (validacion de formato del RUT)

## Como ejecutar
1. Abrir el proyecto en IntelliJ IDEA o NetBeans (JDK 17 o superior).
2. Verificar que la carpeta `src` este marcada como carpeta de fuentes.
3. Abrir `src/ui/Main.java` y ejecutar el metodo `main`.
4. Usar los botones de la ventana para agregar guias o vehiculos, ver el resumen o ejecutar el analisis con `instanceof`.
