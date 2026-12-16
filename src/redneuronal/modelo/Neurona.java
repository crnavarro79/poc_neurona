package redneuronal.modelo;

import redneuronal.log.Log;

/**
 * Una neurona artificial con dos entradas y una salida.
 *
 * Modelo matemático:
 *   z = pesoEstatura * estatura + pesoCorporal * peso + sesgo
 *   salida = sigmoide(z)
 *
 * Entradas: características del caso (estatura y peso ya escalados).
 * Pesos: cuánto influye cada entrada. Sesgo: desplaza el umbral de activación.
 * Activación: sigmoide, que convierte z en un valor entre 0 y 1.
 * Esta red tiene una sola neurona de salida y ninguna capa oculta.
 */
public class Neurona {
    private double[] pesos;
    private double sesgo;

    public Neurona(double pesoEstatura, double pesoCorporal, double sesgo) {
        this.pesos = new double[] { pesoEstatura, pesoCorporal };
        this.sesgo = sesgo;
    }

    /** Función de activación sigmoide: sigma(z) = 1 / (1 + e^-z). */
    public static double funcionActivacion(double sumaPonderada) {
        return 1.0 / (1.0 + Math.exp(-sumaPonderada));
    }

    /** Derivada de la sigmoide, necesaria para calcular el gradiente. */
    private static double derivadaSigmoide(double salida) {
        return salida * (1.0 - salida);
    }

    /** Propagación hacia delante: suma ponderada más sesgo, seguida de la activación. */
    public double calcularSalida(double[] entradas) {
        validarEntradas(entradas);
        double sumaPonderada = sesgo;
        for (int i = 0; i < entradas.length; i++) {
            sumaPonderada += entradas[i] * pesos[i];
        }
        return funcionActivacion(sumaPonderada);
    }

    /**
     * Realiza un paso de aprendizaje supervisado. Cuando mostrarDetalle es true,
     * imprime el cálculo y los cambios de pesos/sesgo de este ejemplo.
     */
    public void entrenar(double[] entradas, double salidaEsperada,
                         double tasaAprendizaje, boolean mostrarDetalle) {
        validarEntradas(entradas);
        if (salidaEsperada < 0.0 || salidaEsperada > 1.0) {
            throw new IllegalArgumentException("La salida esperada debe estar entre 0 y 1.");
        }

        // Forward pass: se calcula la salida actual antes de modificar parámetros.
        double sumaPonderada = sesgo;
        for (int i = 0; i < entradas.length; i++) {
            sumaPonderada += entradas[i] * pesos[i];
        }
        double salida = funcionActivacion(sumaPonderada);
        double error = salidaEsperada - salida;
        double delta = error * derivadaSigmoide(salida);

        if (mostrarDetalle) {
            Log.info("    Entradas: estatura=%.4f, peso=%.4f%n", entradas[0], entradas[1]);
            Log.info("    Suma ponderada z = (%.6f * %.4f) + (%.6f * %.4f) + sesgo %.6f = %.6f%n",
                    pesos[0], entradas[0], pesos[1], entradas[1], sesgo, sumaPonderada);
            Log.info("    Activación sigmoide(z) = %.6f%n", salida);
            Log.info("    Objetivo=%.1f, error=objetivo-salida=%.6f, delta=error*sigmoide'(salida)=%.6f%n",
                    salidaEsperada, error, delta);
        }

        // Descenso de gradiente: el gradiente determina dirección y magnitud del ajuste.
        for (int i = 0; i < pesos.length; i++) {
            double cambioPeso = tasaAprendizaje * delta * entradas[i];
            if (mostrarDetalle) {
                Log.info("    Peso[%d]: %.6f + cambio %.6f = %.6f%n",
                        i, pesos[i], cambioPeso, pesos[i] + cambioPeso);
            }
            pesos[i] += cambioPeso;
        }
        double cambioSesgo = tasaAprendizaje * delta;
        if (mostrarDetalle) {
            Log.info("    Sesgo: %.6f + cambio %.6f = %.6f%n", sesgo, cambioSesgo, sesgo + cambioSesgo);
        }
        sesgo += cambioSesgo;
    }

    public double getPesoEstatura() { return pesos[0]; }
    public double getPesoCorporal() { return pesos[1]; }
    public double getSesgo() { return sesgo; }

    private void validarEntradas(double[] entradas) {
        if (entradas == null || entradas.length != pesos.length) {
            throw new IllegalArgumentException("La neurona requiere exactamente dos entradas.");
        }
    }
}



