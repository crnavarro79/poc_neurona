package redneuronal.app;

import redneuronal.config.ConfiguracionRed;
import redneuronal.log.Log;
import redneuronal.modelo.Neurona;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Scanner;

/** Carga el modelo entrenado y muestra paso a paso la inferencia de una persona. */
public class Clasificador {

    public static void main(String[] args) throws IOException {
        Path archivoModelo = Path.of(args.length > 0 ? args[0] : "modelo.txt");
        Neurona neurona = cargarModelo(archivoModelo);

        Log.info("%s", "=== PREDICCIÓN CON LA RED NEURONAL ===");
        Log.info("%s", "Modelo cargado desde: " + archivoModelo.toAbsolutePath());
        Log.info("Pesos: estatura=%.6f, peso=%.6f | Sesgo=%.6f%n",
                neurona.getPesoEstatura(), neurona.getPesoCorporal(), neurona.getSesgo());

        try (Scanner teclado = new Scanner(System.in)) {
            Log.prompt("Estatura en metros (ej. 1.70): ");
            double estatura = teclado.nextDouble();
            Log.prompt("Peso en kilogramos (ej. 70): ");
            double peso = teclado.nextDouble();

            double entradaEstatura = estatura / ConfiguracionRed.ESCALA_ESTATURA;
            double entradaPeso = peso / ConfiguracionRed.ESCALA_PESO;
            Log.info("%s", "\n--- Paso 1: normalizar las entradas ---");
            Log.info("Estatura: %.4f / %.1f = %.6f%n", estatura, ConfiguracionRed.ESCALA_ESTATURA, entradaEstatura);
            Log.info("Peso:     %.4f / %.1f = %.6f%n", peso, ConfiguracionRed.ESCALA_PESO, entradaPeso);

            Log.info("%s", "\n--- Paso 2: multiplicar cada entrada por su peso ---");
            double contribucionEstatura = entradaEstatura * neurona.getPesoEstatura();
            double contribucionPeso = entradaPeso * neurona.getPesoCorporal();
            Log.info("Estatura: %.6f * %.6f = %.6f%n",
                    entradaEstatura, neurona.getPesoEstatura(), contribucionEstatura);
            Log.info("Peso:     %.6f * %.6f = %.6f%n",
                    entradaPeso, neurona.getPesoCorporal(), contribucionPeso);
            Log.info("Suma ponderada z = %.6f + %.6f + sesgo %.6f = %.6f%n",
                    contribucionEstatura, contribucionPeso, neurona.getSesgo(),
                    contribucionEstatura + contribucionPeso + neurona.getSesgo());

            Log.info("%s", "\n--- Paso 3: función de activación sigmoide ---");
            double salida = neurona.calcularSalida(new double[] { entradaEstatura, entradaPeso });
            Log.info("Sigmoide(z) = %.6f (%.1f%% estimado)%n", salida, salida * 100.0);

            Log.info("%s", "\n--- Paso 4: aplicar umbral de clasificación ---");
            Log.info("Umbral = %.2f; salida %s al umbral.%n", ConfiguracionRed.UMBRAL_CLASIFICACION,
                    salida >= ConfiguracionRed.UMBRAL_CLASIFICACION ? "mayor o igual" : "menor");
            Log.info("%s", salida >= ConfiguracionRed.UMBRAL_CLASIFICACION
                    ? "Predicción: sobrepeso (clase 1)"
                    : "Predicción: no sobrepeso (clase 0)");
        }
    }

    /** Lee los dos pesos y el sesgo almacenados por Entrenar.java. */
    private static Neurona cargarModelo(Path archivo) throws IOException {
        List<String> lineas = Files.readAllLines(archivo);
        if (lineas.size() < 3) {
            throw new IllegalArgumentException("El modelo requiere dos pesos y un sesgo.");
        }
        double pesoEstatura = Double.parseDouble(lineas.get(0).trim());
        double pesoCorporal = Double.parseDouble(lineas.get(1).trim());
        double sesgo = Double.parseDouble(lineas.get(2).trim());
        return new Neurona(pesoEstatura, pesoCorporal, sesgo);
    }
}







