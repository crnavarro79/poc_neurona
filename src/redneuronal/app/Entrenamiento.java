package redneuronal.app;

import redneuronal.config.ConfiguracionNeuronal;
import redneuronal.config.ConfiguracionRed;
import redneuronal.datos.EjemploEntrenamiento;
import redneuronal.log.Log;
import redneuronal.modelo.EntradaNeuronal;
import redneuronal.modelo.Neurona;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/** Entrena la neurona con ejemplos etiquetados leídos desde un CSV. */
public class Entrenamiento {
    public static void main(String[] args) throws IOException {
        Path archivoDatos = Path.of(args.length > 0 ? args[0] : "datos.csv");
        Path archivoModelo = Path.of(args.length > 1 ? args[1] : "modelo.txt");
        List<EjemploEntrenamiento> ejemplos = leerEjemplos(archivoDatos);

        Log.info("=== ENTRENAMIENTO DE LA RED ===");
        Log.info("Arquitectura: 2 entradas -> 1 neurona de salida (sigmoide)");
        Log.info("Ejemplos: %d | Épocas: %d | Tasa de aprendizaje: %.3f",
                ejemplos.size(), ConfiguracionNeuronal.EPOCAS, ConfiguracionNeuronal.TASA_APRENDIZAJE);
        Log.info("Escalas: estatura / %.1f, peso / %.1f",
                ConfiguracionRed.ESCALA_ESTATURA, ConfiguracionRed.ESCALA_PESO);

        Neurona neuronaSalida = new Neurona(0.0, 0.0, 0.0);
        Log.info("Parámetros iniciales: pesoEstatura=%.6f, pesoCorporal=%.6f, sesgo=%.6f",
                neuronaSalida.getPesoEstatura(), neuronaSalida.getPesoCorporal(), neuronaSalida.getSesgo());

        for (int epoca = 0; epoca < ConfiguracionNeuronal.EPOCAS; epoca++) {
            boolean mostrarDetalles = epoca == 0;
            if (mostrarDetalles) Log.info("--- Época 1: detalle de cada ejemplo ---");

            for (int i = 0; i < ejemplos.size(); i++) {
                EjemploEntrenamiento ejemplo = ejemplos.get(i);
                if (mostrarDetalles) {
                    Log.info("  Ejemplo %d/%d (etiqueta=%s)", i + 1, ejemplos.size(),
                            ejemplo.getEtiquetaSobrepeso() == 1.0 ? "sobrepeso" : "no sobrepeso");
                }
                neuronaSalida.entrenar(ejemplo.getEntrada(), ejemplo.getEtiquetaSobrepeso(),
                        ConfiguracionNeuronal.TASA_APRENDIZAJE, mostrarDetalles);
            }

            int numeroEpoca = epoca + 1;
            if (numeroEpoca % ConfiguracionRed.MOSTRAR_AVANCE_CADA == 0
                    || numeroEpoca == ConfiguracionNeuronal.EPOCAS) {
                Log.info("Avance: época %d/%d", numeroEpoca, ConfiguracionNeuronal.EPOCAS);
                Log.info("Parámetros aprendidos: pesoEstatura=%.6f, pesoCorporal=%.6f, sesgo=%.6f",
                        neuronaSalida.getPesoEstatura(), neuronaSalida.getPesoCorporal(), neuronaSalida.getSesgo());
            }
        }

        guardarModelo(archivoModelo, neuronaSalida);
        Log.info("Modelo guardado en: %s", archivoModelo.toAbsolutePath());
    }


    /** CSV: estatura,peso,sobrepeso. Convierte cada fila en un ejemplo etiquetado. */
    private static List<EjemploEntrenamiento> leerEjemplos(Path archivo) throws IOException {
        List<EjemploEntrenamiento> ejemplos = new ArrayList<>();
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

            EntradaNeuronal entrada = new EntradaNeuronal(
                    estatura / ConfiguracionRed.ESCALA_ESTATURA,
                    peso / ConfiguracionRed.ESCALA_PESO);
            ejemplos.add(new EjemploEntrenamiento(entrada, etiqueta));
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

