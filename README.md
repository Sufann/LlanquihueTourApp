# LlanquihueTourApp

## Descripcion
Prototipo en Java (Swing) para la agencia Llanquihue Tour (Region de Los Lagos). Carga datos desde archivos `.txt` (`resources/personas.txt` y `resources/paquetes.txt`), organiza las entidades en colecciones (`ArrayList<Registrable>` y `HashMap<String, Reserva>`), aplica herencia, composicion, interfaces, sobrecarga y diferenciacion por tipo con `instanceof`, y permite registrar entidades, crear reservas y buscar o filtrar desde una ventana grafica.

## Paquetes, clases e interfaces
- `model`:
  - `Registrable` (interfaz comun con el metodo `mostrarResumen()`)
  - `Persona` (clase base con composicion de `Rut` y `Direccion`)
  - `Empleado`, `GuiaTuristico`, `Cliente`, `ColaboradorExterno` (subclases de `Persona`)
  - `Vehiculo` (implementa `Registrable` de forma independiente)
  - `PaqueteTuristico` (implementa `Registrable`, con sobrecarga de constructor y guia responsable)
  - `Reserva` (implementa `Registrable`, con composicion de `Cliente` y `PaqueteTuristico`, y sobrecarga de `calcularTotal`)
- `data`: `GestorEntidades` (`ArrayList<Registrable>`, `HashMap<String, Reserva>`, carga inicial, busqueda, filtrado y reporte con `instanceof`)
- `ui`: `VentanaPrincipal` (interfaz grafica en Swing) y `Main` (clase principal)
- `util`: `LectorArchivos` (lectura de `personas.txt` y `paquetes.txt`) y `RutInvalidoException` (validacion del formato de RUT)
- `resources`: `personas.txt` y `paquetes.txt` (datos de prueba separados por `;`)

## Como clonar y ejecutar
1. Clonar el repositorio:
   ```bash
   git clone https://github.com/Sufann/LlanquihueTourApp.git
   ```
2. Abrir la carpeta `LlanquihueTourApp` en IntelliJ IDEA o NetBeans (JDK 17 o superior).
3. Verificar que `src` este marcada como carpeta de fuentes y que el directorio de trabajo sea la raiz del proyecto (para leer `resources/`).
4. Abrir `src/ui/Main.java` y ejecutar el metodo `main`.
5. Usar los botones de la ventana para agregar guias o vehiculos, crear reservas, buscar/filtrar, ver el resumen o ejecutar el analisis con `instanceof`.
