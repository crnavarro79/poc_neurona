package redneuronal.modelo;

/**
 * Las características numéricas que una persona entrega a la neurona.
 * Los valores se guardan normalizados, usando las escalas de ConfiguracionRed.
 */
public class EntradaNeuronal {
    private final double estaturaNormalizada;
    private final double pesoNormalizado;

    public EntradaNeuronal(double estaturaNormalizada, double pesoNormalizado) {
        this.estaturaNormalizada = estaturaNormalizada;
        this.pesoNormalizado = pesoNormalizado;
    }

    public double getEstaturaNormalizada() {
        return estaturaNormalizada;
    }

    public double getPesoNormalizado() {
        return pesoNormalizado;
    }
}
