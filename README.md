# Práctica de aplicación de estándares de codificación en Java.

## Parte II: Identificación de errores (`src/producto.java`)

| N | Error encontrado | Corrección propuesta |
| --- | --- | --- |
| 1 | **Nombres de clases:** La clase se llama `producto` en minúsculas y el archivo `producto.java` tampoco sigue la convención. | Usar `UpperCamelCase`: nombrar la clase como `Producto` y el archivo como `Producto.java`. |
| 2 | **Encapsulamiento:** Los atributos `CODIGO`, `Nombre` y `Precio` están declarados como `public`, exponiendo el estado interno de la clase sin validación. | Declarar los atributos como `private` y proporcionar métodos `getter` y `setter` con validaciones. |
| 3 | **Nombres de variables:** El atributo `CODIGO` está escrito completamente en mayúsculas (`UPPER_CASE`), formato reservado para constantes `static final`. | Usar `lowerCamelCase` para atributos de instancia: `codigo`. |
| 4 | **Nombres de variables:** Los atributos `Nombre` y `Precio` comienzan con letra mayúscula (`UpperCamelCase`). | Usar `lowerCamelCase` para variables y atributos: `nombre` y `precio`. |
| 5 | **Nombres de métodos:** El método `Mostrar()` comienza con mayúscula y es poco descriptivo. | Usar `lowerCamelCase` y un nombre descriptivo con verbo + sustantivo: `mostrarInformacion()`. |
| 6 | **Legibilidad (parámetros):** El constructor usa nombres de parámetros de una sola letra (`c`, `n`, `p`) sin usar `this.`. | Usar nombres descriptivos (`codigo`, `nombre`, `precio`) y asignarlos con `this.codigo = codigo;`, etc. |
| 7 | **Sangría:** Todo el contenido de la clase, constructor y método carece de indentación (todo está pegado al margen izquierdo). | Aplicar sangría consistente (2 espacios según el estándar de Google Java Style Guide) en cada nivel de bloque. |
| 8 | **Formato:** Faltan espacios antes de las llaves de apertura (`producto{`, `){`, `Mostrar(){`), después de las comas (`String c,String n,double p`) y alrededor del operador `=` (`CODIGO=c;`). | Insertar un espacio antes de `{`, después de cada coma `,` y alrededor de los operadores (`this.codigo = codigo;`). |
| 9 | **Legibilidad (estructura y documentación):** No existen líneas en blanco entre miembros de la clase ni comentarios Javadoc que expliquen la clase, constructor y métodos. | Separar constructores y métodos con líneas en blanco y añadir documentación Javadoc (`/** ... */`). |
| 10 | **Legibilidad / Funcionalidad incompleta:** El método `Mostrar()` únicamente imprime `CODIGO` y omite `Nombre` y `Precio`, además de no pertenecer a un paquete organizado (`package`). | Ubicar la clase en un paquete adecuado (por ejemplo `com.tienda.model`) e imprimir todos los datos formateados en `mostrarInformacion()`. |
