package redneuronal.datos;

import redneuronal.modelo.EntradaNeuronal;

/** Un ejemplo etiquetado que se utiliza en aprendizaje supervisado. */
public class EjemploEntrenamiento {
    private final EntradaNeuronal entrada;
    private final double etiquetaSobrepeso;

    public EjemploEntrenamiento(EntradaNeuronal entrada, double etiquetaSobrepeso) {
        if (entrada == null) {
            throw new IllegalArgumentException("El ejemplo debe tener una entrada.");
        }
        if (etiquetaSobrepeso != 0.0 && etiquetaSobrepeso != 1.0) {
            throw new IllegalArgumentException("La etiqueta debe ser 0 o 1.");
        }
        this.entrada = entrada;
        this.etiquetaSobrepeso = etiquetaSobrepeso;
    }

    public EntradaNeuronal getEntrada() {
        return entrada;
    }

    public double getEtiquetaSobrepeso() {
        return etiquetaSobrepeso;
    }
}
