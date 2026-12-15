# LlanquihueTourApp

Aplicación de escritorio en Java Swing para la gestión de entidades operativas de una agencia de turismo en la cuenca del Lago Llanquihue. Las entidades son Guías Turísticos, Vehículos y Colaboradores Externos.

## Estructura del Proyecto
- **`cl.llanquihuetour.model`**: Interfaz `Registrable`, clase abstracta `EntidadOperativa` y subclases (`GuiaTuristico`, `Vehiculo`, `ColaboradorExterno`).
- **`cl.llanquihuetour.data`**: Clase `GestorEntidades` con colección polimórfica `ArrayList<Registrable>` y análisis dinámico mediante `instanceof`.
- **`cl.llanquihuetour.ui`**: Interfaz gráfica `VentanaPrincipal` construida con Java Swing.

## Cómo ejecutar el proyecto
1. Abrir el proyecto en Apache NetBeans (JDK 17 o superior).
2. Ejecutar la clase principal `cl.llanquihuetour.ui.VentanaPrincipal`.
