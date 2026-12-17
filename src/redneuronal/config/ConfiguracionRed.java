package redneuronal.config;

/** Parámetros fijos que conectan la red neuronal con esta aplicación. */
public final class ConfiguracionRed {
    private ConfiguracionRed() { }

    /** Divisor para normalizar la estatura en metros antes de usarla como entrada. */
    public static final double ESCALA_ESTATURA = 2.0;

    /** Divisor para normalizar el peso en kilogramos antes de usarlo como entrada. */
    public static final double ESCALA_PESO = 150.0;

    /** Frecuencia, en épocas, con que la aplicación informa el avance del entrenamiento. */
    public static final int MOSTRAR_AVANCE_CADA = 1_000;

    /** Umbral de decisión que asigna la salida sigmoide a la clase 0 o 1. */
    public static final double UMBRAL_CLASIFICACION = 0.5;
}
