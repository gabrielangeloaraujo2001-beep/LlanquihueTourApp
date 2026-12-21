# LlanquihueTourApp

Aplicación de escritorio en Java (Swing) con arquitectura modular para gestionar y consultar entidades turísticas y reservas a partir de un archivo de texto delimitado (`data/entidades.txt`).

## Estructura del proyecto
- `src/main/java/cl/llanquihuetour/model`: Entidades del dominio (`Cliente`, `Guia`, `Vehiculo`, `Colaborador`, `PaqueteTuristico`, `Reserva`, `Rut`, `Direccion`, etc.).
- `src/main/java/cl/llanquihuetour/exceptions`: Excepciones personalizadas.
- `src/main/java/cl/llanquihuetour/data`: Gestión y consulta de entidades.
- `src/main/java/cl/llanquihuetour/utils`: `CargadorEntidades` (lectura UTF-8 y parseo DSV).
- `src/main/java/cl/llanquihuetour/ui`: `VentanaPrincipal` (interfaz Swing) y `Main`.
- `data/entidades.txt`: Datos de prueba.
- `pom.xml`: Configuración Maven.

## Ejecución
1. Abrir el proyecto en IntelliJ IDEA con JDK 23.
2. Ejecutar `cl.llanquihuetour.ui.Main` usando la raíz del proyecto como directorio de trabajo.
