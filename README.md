# Una pequeña red neuronal para clasificación de sobrepeso

Este proyecto es un ejemplo de una red neuronal pequeña escrita en Java. Usa estatura y peso como entradas para estimar si un ejemplo pertenece a la clase **sobrepeso** (`1`) o **no sobrepeso** (`0`). 

La red tiene dos características de entrada y una neurona de salida. La neurona calcula una suma ponderada de las entradas más un sesgo y aplica la función sigmoide para producir una salida entre 0 y 1. Durante el entrenamiento, ajusta los pesos y el sesgo a partir de ejemplos etiquetados.

## Estructura del proyecto

```text
poc_neurona/
├── datos.csv
├── modelo.txt                       # Se genera al entrenar
├── README.md
└── src/
    └── redneuronal/
        ├── app/
        │   ├── Clasificador.java     # Inferencia y clasificación
        │   └── Entrenamiento.java    # Lectura de datos y entrenamiento
        ├── config/
        │   └── ConfiguracionRed.java # Constantes compartidas
        ├── log/
        │   └── Log.java              # Registro por consola
        └── modelo/
            └── Neurona.java          # Pesos, sesgo y activación
```

## Paquetes y clases

- **`redneuronal.app`**: contiene los puntos de entrada ejecutables. `Entrenamiento` aprende el modelo y `Clasificador` usa un modelo ya entrenado.
- **`redneuronal.config`**: `ConfiguracionRed` define las escalas de entrada, tasa de aprendizaje, número de épocas, frecuencia de avance y umbral.
- **`redneuronal.log`**: `Log` centraliza los mensajes y preguntas de consola.
- **`redneuronal.modelo`**: `Neurona` implementa las entradas, pesos, sesgo, función sigmoide, cálculo de salida y actualización de parámetros.

## Datos de entrenamiento

`datos.csv` usa tres columnas separadas por comas:

```csv
estatura,peso,sobrepeso
1.70,60,0
1.70,82,1
```

- `estatura`: metros.
- `peso`: kilogramos.
- `sobrepeso`: etiqueta objetivo; `0` significa no sobrepeso y `1` significa sobrepeso.

La primera fila es el encabezado. Usa punto para los decimales. El archivo contiene 116 filas: 16 ejemplos iniciales y 100 ejemplos sintéticos añadidos, equilibrados entre las dos etiquetas. Las etiquetas de estos ejemplos se calcularon con IMC = peso / estatura² y el criterio para adultos de IMC >= 25 para la clase 1; un IMC inferior a 25 corresponde a la clase 0. La OMS indica que el criterio para menores depende de edad y sexo, por lo que estos datos no deben usarse para clasificar niños o adolescentes. Son ejemplos artificiales para practicar el programa, no mediciones reales ni datos para diagnóstico. Consulta la definición de la [OMS sobre sobrepeso y obesidad](https://www.who.int/news-room/fact-sheets/detail/obesity-and-overweight).

## Requisitos

- JDK 11 o posterior (`Path.of` y `Files.writeString` requieren Java 11).
- Ejecuta los comandos desde la raíz del proyecto, donde están `datos.csv` y este README.

## Compilar

Desde PowerShell en Windows:

```powershell
$fuentes = Get-ChildItem -Recurse -Path src -Filter *.java | ForEach-Object { $_.FullName }
javac -d out $fuentes
```

Desde Bash en Linux o macOS:

```bash
javac -d out $(find src -name '*.java')
```

Las clases compiladas se guardan en `out/`, siguiendo la jerarquía de paquetes.

## Entrenar el modelo

Desde la raíz del proyecto:

```text
java -cp out redneuronal.app.Entrenamiento
```

Por defecto, lee `datos.csv` y escribe los pesos y el sesgo en `modelo.txt`. También puedes indicar otros archivos:

```text
java -cp out redneuronal.app.Entrenamiento ruta/datos.csv ruta/modelo.txt
```

Se muestra el detalle de cada ejemplo en la primera época y un resumen periódico en las siguientes. El intervalo y los demás parámetros se configuran en `ConfiguracionRed.java`.

## Clasificar una entrada

Primero entrena el modelo. Luego ejecuta:

```text
java -cp out redneuronal.app.Clasificador
```

El programa carga `modelo.txt`, solicita estatura y peso e imprime el cálculo de la neurona y la clasificación. También puedes indicar otro archivo de modelo:

```text
java -cp out redneuronal.app.Clasificador ruta/modelo.txt
```

## Parámetros principales

En `src/redneuronal/config/ConfiguracionRed.java` están documentados los valores compartidos:

- **Escalas**: normalizan estatura y peso; deben coincidir en entrenamiento y clasificación.
- **Tasa de aprendizaje**: controla el tamaño de los ajustes de pesos y sesgo.
- **Épocas**: pasadas completas por el conjunto de entrenamiento.
- **Frecuencia de avance**: cada cuántas épocas se imprime un resumen.
- **Umbral de clasificación**: transforma la salida sigmoide continua en clase `0` o `1`.

