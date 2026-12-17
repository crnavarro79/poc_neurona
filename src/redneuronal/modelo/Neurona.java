package redneuronal.modelo;

import redneuronal.activacion.FuncionActivacion;
import redneuronal.log.Log;

/** Neurona artificial con dos características de entrada, pesos, sesgo y salida sigmoide. */
public class Neurona {
    private final double[] pesos;
    private double sesgo;

    public Neurona(double pesoEstatura, double pesoCorporal, double sesgo) {
        this.pesos = new double[] { pesoEstatura, pesoCorporal };
        this.sesgo = sesgo;
    }

    /** Propagación hacia delante: suma ponderada más sesgo, seguida de la activación. */
    public double calcularSalida(EntradaNeuronal entrada) {
        double sumaPonderada = pesos[0] * entrada.getEstaturaNormalizada()
                + pesos[1] * entrada.getPesoNormalizado() + sesgo;
        return FuncionActivacion.sigmoide(sumaPonderada);
    }

    /** Ajusta pesos y sesgo con un ejemplo supervisado y descenso de gradiente. */
    public void entrenar(EntradaNeuronal entrada, double salidaEsperada,
                         double tasaAprendizaje, boolean mostrarDetalle) {
        if (salidaEsperada < 0.0 || salidaEsperada > 1.0) {
            throw new IllegalArgumentException("La salida esperada debe estar entre 0 y 1.");
        }

        double contribucionEstatura = pesos[0] * entrada.getEstaturaNormalizada();
        double contribucionPeso = pesos[1] * entrada.getPesoNormalizado();
        double sumaPonderada = contribucionEstatura + contribucionPeso + sesgo;
        double salida = FuncionActivacion.sigmoide(sumaPonderada);
        double error = salidaEsperada - salida;
        double delta = error * FuncionActivacion.derivadaSigmoide(salida);

        if (mostrarDetalle) {
            Log.info("    Entradas normalizadas: estatura=%.4f, peso=%.4f",
                    entrada.getEstaturaNormalizada(), entrada.getPesoNormalizado());
            Log.info("    z = (%.6f * %.4f) + (%.6f * %.4f) + sesgo %.6f = %.6f",
                    pesos[0], entrada.getEstaturaNormalizada(), pesos[1], entrada.getPesoNormalizado(), sesgo, sumaPonderada);
            Log.info("    Activación sigmoide(z) = %.6f", salida);
            Log.info("    Objetivo=%.1f, error=%.6f, delta=%.6f", salidaEsperada, error, delta);
        }

        double cambioPesoEstatura = tasaAprendizaje * delta * entrada.getEstaturaNormalizada();
        double cambioPesoCorporal = tasaAprendizaje * delta * entrada.getPesoNormalizado();
        double cambioSesgo = tasaAprendizaje * delta;
        if (mostrarDetalle) {
            Log.info("    Peso estatura: %.6f + %.6f = %.6f", pesos[0], cambioPesoEstatura, pesos[0] + cambioPesoEstatura);
            Log.info("    Peso corporal: %.6f + %.6f = %.6f", pesos[1], cambioPesoCorporal, pesos[1] + cambioPesoCorporal);
            Log.info("    Sesgo: %.6f + %.6f = %.6f", sesgo, cambioSesgo, sesgo + cambioSesgo);
        }
        pesos[0] += cambioPesoEstatura;
        pesos[1] += cambioPesoCorporal;
        sesgo += cambioSesgo;
    }

    public double getPesoEstatura() { return pesos[0]; }
    public double getPesoCorporal() { return pesos[1]; }
    public double getSesgo() { return sesgo; }
}
