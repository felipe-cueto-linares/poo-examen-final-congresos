# Congresos y eventos científicos

Examen final de Programación Orientada a Objetos, Universidad de Cartagena.

Caso asignado: Ejercicio 6. Eventos para Congresos.

Estudiante: Felipe Cueto Linares (7502610047)

## Descripción

Aplicación de consola en Java con Maven para organizar una reunión científica. Los congresistas se registran con su nombre, primer apellido, institución, correo y, opcionalmente, teléfono móvil. Pueden enviar trabajos con título, resumen y lista de autores. El comité de selección revisa los trabajos y elige cuáles se presentan. Los trabajos seleccionados se asignan a sesiones, cada una con su sala, fecha, hora y un chairman, y cada trabajo lo presenta un ponente que debe ser uno de sus autores.

## Diagrama de clases

![Diagrama de clases](docs/diagrama-clases.png)

## Estructura

- `co.edu.udec.poo.felipe.cueto`: clase principal `Main`.
- `co.edu.udec.poo.felipe.cueto.domain.model`: clases del modelo (Evento, Congresista, Trabajo, EstadoTrabajo, Comite, ComiteSeleccion, ComiteOrganizador, Sala, Sesion, Presentacion).
- `co.edu.udec.poo.felipe.cueto.ui`: interfaz de consola (menús).
- `docs`: diagrama de clases.

## Cómo ejecutar

Requisitos: JDK 17 o superior y Maven.

Desde la raíz del proyecto:

```
mvn package
java -jar target/poo-examen-final-congresos-1.0-SNAPSHOT.jar
```

También se puede abrir el proyecto en IntelliJ IDEA y ejecutar la clase `Main`.

## Uso

Al iniciar, la aplicación pide los datos del evento (nombre, fechas y nombres de los comités). Luego muestra un menú principal para gestionar congresistas, trabajos, comités, salas y sesiones, y para consultar la información del evento. Los datos se mantienen en memoria mientras la aplicación está abierta.