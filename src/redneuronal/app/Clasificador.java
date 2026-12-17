package redneuronal.app;

import redneuronal.config.ConfiguracionRed;
import redneuronal.log.Log;
import redneuronal.modelo.EntradaNeuronal;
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

        Log.info("=== PREDICCIÓN CON LA RED NEURONAL ===");
        Log.info("Modelo cargado desde: %s", archivoModelo.toAbsolutePath());
        Log.info("Pesos: estatura=%.6f, peso=%.6f | Sesgo=%.6f",
                neurona.getPesoEstatura(), neurona.getPesoCorporal(), neurona.getSesgo());

        try (Scanner teclado = new Scanner(System.in)) {
            Log.prompt("Estatura en metros (ej. 1.70): ");
            double estatura = teclado.nextDouble();
            Log.prompt("Peso en kilogramos (ej. 70): ");
            double peso = teclado.nextDouble();

            double estaturaNormalizada = estatura / ConfiguracionRed.ESCALA_ESTATURA;
            double pesoNormalizado = peso / ConfiguracionRed.ESCALA_PESO;
            EntradaNeuronal entrada = new EntradaNeuronal(estaturaNormalizada, pesoNormalizado);
            Log.info("--- Paso 1: normalizar las entradas ---");
            Log.info("Estatura: %.4f / %.1f = %.6f", estatura, ConfiguracionRed.ESCALA_ESTATURA, estaturaNormalizada);
            Log.info("Peso: %.4f / %.1f = %.6f", peso, ConfiguracionRed.ESCALA_PESO, pesoNormalizado);

            Log.info("--- Paso 2: contribuciones ponderadas ---");
            double contribucionEstatura = estaturaNormalizada * neurona.getPesoEstatura();
            double contribucionPeso = pesoNormalizado * neurona.getPesoCorporal();
            double suma = contribucionEstatura + contribucionPeso + neurona.getSesgo();
            Log.info("Estatura: %.6f * %.6f = %.6f", estaturaNormalizada, neurona.getPesoEstatura(), contribucionEstatura);
            Log.info("Peso: %.6f * %.6f = %.6f", pesoNormalizado, neurona.getPesoCorporal(), contribucionPeso);
            Log.info("z = %.6f + %.6f + sesgo %.6f = %.6f", contribucionEstatura, contribucionPeso, neurona.getSesgo(), suma);

            Log.info("--- Paso 3: función de activación sigmoide ---");
            double salida = neurona.calcularSalida(entrada);
            Log.info("Sigmoide(z) = %.6f (%.1f%% estimado)", salida, salida * 100.0);

            Log.info("--- Paso 4: aplicar umbral de clasificación ---");
            Log.info("Umbral = %.2f; salida %s al umbral.", ConfiguracionRed.UMBRAL_CLASIFICACION,
                    salida >= ConfiguracionRed.UMBRAL_CLASIFICACION ? "mayor o igual" : "menor");
            Log.info("%s", salida >= ConfiguracionRed.UMBRAL_CLASIFICACION
                    ? "Predicción: sobrepeso (clase 1)"
                    : "Predicción: no sobrepeso (clase 0)");
        }
    }

    /** Lee los dos pesos y el sesgo guardados por el entrenamiento. */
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




