package redneuronal.log;

/** Registro centralizado de mensajes para entrenamiento e inferencia. */
public final class Log {
    private Log() {
        // Clase de utilidades: no se instancia.
    }

    /** Imprime un mensaje formateado y agrega un único salto de línea. */
    public static void info(String formato, Object... valores) {
        String formatoSinSaltos = formato.replace("%n", "");
        System.out.println(String.format(formatoSinSaltos, valores));
    }

    /** Muestra una pregunta sin salto de línea para permitir escribir la respuesta en la misma línea. */
    public static void prompt(String mensaje) {
        System.out.print(mensaje);
    }
}


