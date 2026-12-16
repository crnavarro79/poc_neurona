package redneuronal.config;

/**
 * Configuración compartida por el entrenamiento y la predicción.
 *
 * Esta clase no representa una neurona ni forma parte de los parámetros aprendidos;
 * contiene valores fijos que determinan cómo se entrena y utiliza la red.
 */
public final class ConfiguracionRed {
    private ConfiguracionRed() {
        // Clase de constantes: no se instancia.
    }

    /** Divisor para normalizar la estatura en metros antes de entregarla a la neurona. */
    public static final double ESCALA_ESTATURA = 2.0;

    /** Divisor para normalizar el peso en kilogramos antes de entregarlo a la neurona. */
    public static final double ESCALA_PESO = 150.0;

    /**
     * Tamaño del ajuste aplicado a los pesos y al sesgo en cada ejemplo.
     * Un valor demasiado grande puede volver inestable el aprendizaje.
     */
    public static final double TASA_APRENDIZAJE = 0.5;

    /** Número de pasadas completas sobre todos los ejemplos del archivo de entrenamiento. */
    public static final int EPOCAS = 20_000;

    /** Cada cuántas épocas se imprime un resumen del avance del entrenamiento. */
    public static final int MOSTRAR_AVANCE_CADA = 1_000;

    /**
     * Umbral para convertir la salida sigmoide (0 a 1) en una clase.
     * Salida >= 0.5 significa clase 1 (sobrepeso); menor significa clase 0.
     */
    public static final double UMBRAL_CLASIFICACION = 0.5;
}

