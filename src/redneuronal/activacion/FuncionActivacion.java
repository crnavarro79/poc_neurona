package redneuronal.activacion;

/**
 * Funciones de activación utilizadas por las neuronas de la red.
 * Se mantiene separada de Neurona para identificar claramente el paso de activación.
 */
public final class FuncionActivacion {
    private FuncionActivacion() {
        // Clase de utilidades estáticas: no se instancia.
    }

    /**
     * Función sigmoide: transforma la suma ponderada z en una salida entre 0 y 1.
     * Fórmula: sigma(z) = 1 / (1 + e^(-z)).
     */
    public static double sigmoide(double sumaPonderada) {
        return 1.0 / (1.0 + Math.exp(-sumaPonderada));
    }

    /** Derivada de la sigmoide respecto de z, calculada a partir de su salida. */
    public static double derivadaSigmoide(double salidaSigmoide) {
        return salidaSigmoide * (1.0 - salidaSigmoide);
    }
}
