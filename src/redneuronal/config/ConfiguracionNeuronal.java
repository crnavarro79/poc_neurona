package redneuronal.config;

/**
 * Hiperparámetros propios del algoritmo de aprendizaje neuronal.
 * No son pesos aprendidos: son decisiones que configuran el proceso de entrenamiento.
 */
public final class ConfiguracionNeuronal {
    private ConfiguracionNeuronal() { }

    /** Tamaño de cada ajuste aplicado a los pesos y al sesgo durante el aprendizaje. */
    public static final double TASA_APRENDIZAJE = 0.5;

    /** Cantidad de pasadas completas sobre todos los ejemplos de entrenamiento. */
    public static final int EPOCAS = 20_000;
}
