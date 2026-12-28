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
- `src/main/resources` contiene los datos de ejemplo cuando se necesitan.
- `src/test/java` contiene las pruebas JUnit.

## Repeticiones

`repeticiones/01` y `repeticiones/02` son proyectos Maven independientes.
La versión final está en la raíz. Las variantes se prepararon con asistencia.
Para verificar una variante, entra en su carpeta y ejecuta `mvn clean test`.

## Verificación

La versión raíz pasó 2 pruebas con JDK 17. También se verificaron las dos variantes.

## Vídeo

Pendiente de grabar y enlazar un vídeo propio de hasta 7 minutos.
