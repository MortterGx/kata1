# Kata 1 · IntelliJ IDEA

Calcular la edad de una persona en una fecha mediante un microproyecto Java.

## Entorno

JDK 17 y Maven 3.9 o compatible. Abre `pom.xml` en IntelliJ IDEA y selecciona JDK 17.

## Compilar y ejecutar

```powershell
mvn clean test
mvn exec:java
```

La clase de entrada es `software.ulpgc.katas.Main`.

## IntelliJ IDEA
Abre el pom.xml como proyecto Maven y selecciona JDK 17. Ejecuta Main con el icono del margen.
Usa Shift dos veces para buscar, Shift+F6 para renombrar y Ctrl+F8 para alternar un breakpoint.
Pon breakpoints en el constructor de Person y en ageOn para inspeccionar las fechas.

## Estructura

- `src/main/java` contiene `Main`, `Person`.
- `src/test/java` contiene las pruebas JUnit.

## Repeticiones

`repeticiones/01` y `repeticiones/02` son proyectos Maven independientes.
La versión final está en la raíz. Las variantes se prepararon con asistencia.
Para verificar una variante, entra en su carpeta y ejecuta `mvn clean test`.

### Repeticiones personales

- [Repetición personal 01](repeticiones-personales/01): realizada el
  2026-12-29 con `Person` como clase normal con getters y datos de Marta.
  `Main` imprimió «Marta tiene 25 años», `PersonTest` pasó, y se practicó
  el depurador con breakpoints y el renombrado con Shift+F6. El proceso,
  errores y ayuda recibida están en su
  [registro](repeticiones-personales/01/REGISTRO.md).
- Repeticiones personales 02 y 03: pendientes en sesiones separadas.

## Verificación

El 2026-12-29 cloné el repositorio en una carpeta nueva, lo abrí en IntelliJ IDEA
con Microsoft OpenJDK 17 y comprobé la versión raíz: `Main` imprimió
«Lucía tiene 24 años» y `PersonTest` pasó sus 2 pruebas. También practiqué el
buscador con Shift dos veces, el depurador con breakpoints en el constructor de
`Person` y en `ageOn`, y el renombrado con Shift+F6 de la variable `person` a
`lucia`, volviendo a ejecutar `Main` y las pruebas.

## Vídeo

Pendiente de grabar y enlazar un vídeo propio de hasta 7 minutos.
