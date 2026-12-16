package redneuronal.app;

import redneuronal.config.ConfiguracionRed;
import redneuronal.log.Log;
import redneuronal.modelo.Neurona;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/** Entrena una neurona con aprendizaje supervisado: entradas y etiquetas conocidas. */
public class Entrenamiento {

    public static void main(String[] args) throws IOException {
        Path archivoDatos = Path.of(args.length > 0 ? args[0] : "datos.csv");
        Path archivoModelo = Path.of(args.length > 1 ? args[1] : "modelo.txt");
        List<double[]> ejemplos = leerEjemplos(archivoDatos);

        Log.info("%s", "=== ENTRENAMIENTO DE LA RED ===");
        Log.info("%s", "Arquitectura: 2 entradas -> 1 neurona de salida (sigmoide)");
        Log.info("%s", "Ejemplos: " + ejemplos.size() + " | Épocas: " + ConfiguracionRed.EPOCAS
                + " | Tasa de aprendizaje: " + ConfiguracionRed.TASA_APRENDIZAJE);
        Log.info("Escalas: estatura / %.1f, peso / %.1f%n", ConfiguracionRed.ESCALA_ESTATURA, ConfiguracionRed.ESCALA_PESO);

        Neurona neuronaSalida = new Neurona(0.0, 0.0, 0.0);
        Log.info("Parámetros iniciales: pesoEstatura=%.6f, pesoCorporal=%.6f, sesgo=%.6f",
                neuronaSalida.getPesoEstatura(), neuronaSalida.getPesoCorporal(), neuronaSalida.getSesgo());

        for (int epoca = 0; epoca < ConfiguracionRed.EPOCAS; epoca++) {
            boolean mostrarDetalles = epoca == 0; // Detallar cada ejemplo solo en la primera época.
            if (mostrarDetalles) {
                Log.info("%s", "\n--- Época 1: detalle de cada ejemplo ---");
            }

            for (int i = 0; i < ejemplos.size(); i++) {
                double[] ejemplo = ejemplos.get(i);
                double[] entradas = { ejemplo[0], ejemplo[1] };
                double etiqueta = ejemplo[2];
                if (mostrarDetalles) {
                    Log.info("  Ejemplo %d/%d (etiqueta=%s)%n", i + 1, ejemplos.size(),
                            etiqueta == 1.0 ? "sobrepeso" : "no sobrepeso");
                }
                neuronaSalida.entrenar(entradas, etiqueta, ConfiguracionRed.TASA_APRENDIZAJE, mostrarDetalles);
            }

            int numeroEpoca = epoca + 1;
            if (numeroEpoca % ConfiguracionRed.MOSTRAR_AVANCE_CADA == 0 || numeroEpoca == ConfiguracionRed.EPOCAS) {
                Log.info("\nAvance: época %d/%d%n", numeroEpoca, ConfiguracionRed.EPOCAS);
                Log.info("Parámetros aprendidos: pesoEstatura=%.6f, pesoCorporal=%.6f, sesgo=%.6f",
                        neuronaSalida.getPesoEstatura(), neuronaSalida.getPesoCorporal(), neuronaSalida.getSesgo());
            }
        }

        guardarModelo(archivoModelo, neuronaSalida);
        Log.info("%s", "\nModelo guardado en: " + archivoModelo.toAbsolutePath());
    }


    /** CSV esperado: estatura,peso,sobrepeso. La etiqueta binaria es la respuesta objetivo. */
    private static List<double[]> leerEjemplos(Path archivo) throws IOException {
        List<double[]> ejemplos = new ArrayList<>();
        for (String linea : Files.readAllLines(archivo)) {
            linea = linea.trim();
            if (linea.isEmpty() || linea.toLowerCase().startsWith("estatura")) continue;

            String[] columnas = linea.split(",");
            if (columnas.length != 3) {
                throw new IllegalArgumentException("Fila inválida (se esperan 3 columnas): " + linea);
            }
            double estatura = Double.parseDouble(columnas[0].trim());
            double peso = Double.parseDouble(columnas[1].trim());
            double etiqueta = Double.parseDouble(columnas[2].trim());
            if (etiqueta != 0.0 && etiqueta != 1.0) {
                throw new IllegalArgumentException("La etiqueta debe ser 0 o 1: " + linea);
            }

            // Normalizar mantiene entradas en magnitudes comparables y estables para el aprendizaje.
            ejemplos.add(new double[] { estatura / ConfiguracionRed.ESCALA_ESTATURA, peso / ConfiguracionRed.ESCALA_PESO, etiqueta });
        }
        if (ejemplos.isEmpty()) {
            throw new IllegalArgumentException("No hay ejemplos de entrenamiento en " + archivo);
        }
        return ejemplos;
    }

    /** Guarda los parámetros finales en orden: peso de estatura, peso corporal, sesgo. */
    private static void guardarModelo(Path archivo, Neurona neurona) throws IOException {
        String modelo = neurona.getPesoEstatura() + "\n"
                + neurona.getPesoCorporal() + "\n"
                + neurona.getSesgo() + "\n";
        Files.writeString(archivo, modelo);
    }
}








