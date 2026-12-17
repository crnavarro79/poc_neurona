# Red neuronal para clasificación de sobrepeso

Ejemplo educativo en Java que entrena una neurona con dos entradas: estatura y peso. La neurona combina estas entradas mediante pesos y un sesgo, y aplica una función sigmoide para producir una salida entre 0 y 1. El clasificador convierte esa salida en la clase `0` (no sobrepeso) o `1` (sobrepeso).

Este proyecto sirve para aprender los componentes básicos de una neurona artificial. No es una herramienta de diagnóstico médico.

## Estructura

```text
poc_neurona/
├── datos.csv
├── modelo.txt                       # Se genera al entrenar
├── README.md
└── src/redneuronal/
    ├── activacion/FuncionActivacion.java
    ├── app/Clasificador.java
    ├── app/Entrenamiento.java
    ├── config/ConfiguracionNeuronal.java
    ├── config/ConfiguracionRed.java
    ├── datos/EjemploEntrenamiento.java
    ├── log/Log.java
    └── modelo/
        ├── EntradaNeuronal.java
        └── Neurona.java
```

### Función de cada paquete

- **`redneuronal.activacion`**: `FuncionActivacion` contiene la sigmoide y su derivada.
- **`redneuronal.app`**: `Entrenamiento` lee los ejemplos y aprende el modelo; `Clasificador` carga el modelo y evalúa una entrada nueva.
- **`redneuronal.config`**: `ConfiguracionRed` contiene escalas, umbral y frecuencia de los mensajes. `ConfiguracionNeuronal` contiene los hiperparámetros del aprendizaje: tasa de aprendizaje y épocas.
- **`redneuronal.datos`**: `EjemploEntrenamiento` representa una entrada junto con su etiqueta esperada.
- **`redneuronal.log`**: `Log` centraliza los mensajes de consola.
- **`redneuronal.modelo`**: `EntradaNeuronal` nombra las dos características de entrada; `Neurona` contiene los pesos, el sesgo, la propagación y el ajuste de parámetros.

## Datos de entrenamiento

`datos.csv` usa tres columnas separadas por comas:

```csv
estatura,peso,sobrepeso
1.70,60,0
1.70,82,1
```

La estatura se expresa en metros, el peso en kilogramos y la etiqueta usa `0` para no sobrepeso y `1` para sobrepeso. Los decimales deben escribirse con punto.

El archivo contiene 116 filas de datos: 16 ejemplos iniciales y 100 sintéticos añadidos, con 58 ejemplos por clase. Las etiquetas se calcularon usando IMC = peso / estatura² y el criterio para adultos de IMC ≥ 25 como sobrepeso. La [OMS explica que para menores el criterio depende de la edad](https://www.who.int/news-room/fact-sheets/detail/obesity-and-overweight). Los datos son artificiales para practicar, no mediciones reales ni datos para diagnóstico.

## Requisitos

Se necesita JDK 11 o posterior. Ejecuta los comandos desde la raíz del proyecto, donde están `datos.csv` y este README.

## Compilar

En Windows PowerShell:

```powershell
$fuentes = Get-ChildItem -Recurse -Path src -Filter *.java | ForEach-Object { $_.FullName }
javac -d out $fuentes
```

En Linux o macOS:

```bash
javac -d out $(find src -name '*.java')
```

## Entrenar

```text
java -cp out redneuronal.app.Entrenamiento
```

El programa lee `datos.csv`, muestra el detalle de cada ejemplo durante la primera época y luego informa el avance periódicamente. Al terminar, guarda los dos pesos y el sesgo en `modelo.txt`.

Se pueden indicar otros archivos de entrada y salida:

```text
java -cp out redneuronal.app.Entrenamiento ruta/datos.csv ruta/modelo.txt
```

## Clasificar

Después de entrenar, ejecuta:

```text
java -cp out redneuronal.app.Clasificador
```

El programa solicita estatura y peso, y muestra la normalización, las contribuciones de los pesos, la suma con el sesgo, la salida sigmoide y la clase asignada.

Para usar otro archivo de modelo:

```text
java -cp out redneuronal.app.Clasificador ruta/modelo.txt
```

## Configuración

En `src/redneuronal/config/ConfiguracionRed.java` puedes modificar las escalas de las entradas, el umbral de clasificación y cada cuánto se muestran mensajes de avance. En `src/redneuronal/config/ConfiguracionNeuronal.java` puedes cambiar la tasa de aprendizaje y el número de épocas.
