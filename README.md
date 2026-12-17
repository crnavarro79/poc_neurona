# Red neuronal para clasificación de sobrepeso

Ejemplo educativo en Java: una neurona con dos entradas (estatura y peso), pesos, sesgo y activación sigmoide aprende a clasificar ejemplos etiquetados. No es una herramienta de diagnóstico médico.

## Estructura

```text
src/redneuronal/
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

- **`redneuronal.activacion`**: sigmoide y derivada.
- **`redneuronal.app`**: aplicaciones para entrenar y clasificar.
- **`redneuronal.config.ConfiguracionRed`**: ajustes de esta aplicación, como escalas de estatura/peso, umbral de decisión y frecuencia de mensajes.
- **`redneuronal.config.ConfiguracionNeuronal`**: hiperparámetros del aprendizaje neuronal: tasa de aprendizaje y épocas.
- **`redneuronal.datos`**: `EjemploEntrenamiento` representa las entradas junto con su etiqueta conocida.
- **`redneuronal.log`**: registro de mensajes por consola.
- **`redneuronal.modelo`**: `EntradaNeuronal` nombra las características y `Neurona` contiene los pesos, el sesgo y las operaciones de la neurona.

## Datos de entrenamiento

`datos.csv` usa tres columnas separadas por comas:

```csv
estatura,peso,sobrepeso
1.70,60,0
1.70,82,1
```

Estatura en metros, peso en kilogramos y etiqueta (`0` = no sobrepeso, `1` = sobrepeso). El archivo contiene 116 filas: 16 iniciales y 100 sintéticas, equilibradas en clases. Las etiquetas se asignaron mediante IMC = peso / estatura², con IMC ≥ 25 para adultos como clase 1. La [OMS](https://www.who.int/news-room/fact-sheets/detail/obesity-and-overweight) señala que en menores el criterio depende de edad. Los datos son artificiales para practicar, no mediciones reales ni diagnóstico.

## Requisitos

JDK 11 o posterior. Ejecuta los comandos desde la carpeta raíz del proyecto, donde están `datos.csv` y `README.md`.

## Compilar

PowerShell en Windows:

```powershell
$fuentes = Get-ChildItem -Recurse -Path src -Filter *.java | ForEach-Object { $_.FullName }
javac -d out $fuentes
```

Bash en Linux o macOS:

```bash
javac -d out $(find src -name '*.java')
```

## Entrenar

```text
java -cp out redneuronal.app.Entrenamiento
```

Lee `datos.csv`, muestra detalles de la primera época y resúmenes de avance, y guarda el modelo en `modelo.txt`. También acepta rutas como argumentos: `java -cp out redneuronal.app.Entrenamiento datos.csv modelo.txt`.

## Clasificar

Después del entrenamiento:

```text
java -cp out redneuronal.app.Clasificador
```

Solicita estatura y peso y muestra paso a paso el cálculo. Se puede indicar otro archivo de modelo: `java -cp out redneuronal.app.Clasificador modelo.txt`.

## Configuración

Edita `src/redneuronal/config/ConfiguracionRed.java` para cambiar normalización, umbral o frecuencia de los registros. Edita `ConfiguracionNeuronal.java` para cambiar tasa de aprendizaje o número de épocas.
