package tutoralerta;

import java.math.BigDecimal;

/** HU-B5: cálculo del nivel de riesgo (Alto, Medio o Bajo) según asistencia y promedio. */
public final class ClasificacionRiesgo {

    private static final BigDecimal LIMITE_ASISTENCIA_ALTO = new BigDecimal("70");
    private static final BigDecimal LIMITE_PROMEDIO_ALTO = new BigDecimal("14");

    private static final BigDecimal LIMITE_ASISTENCIA_MEDIO = new BigDecimal("80");
    private static final BigDecimal LIMITE_PROMEDIO_MEDIO = new BigDecimal("16");

    private ClasificacionRiesgo() {
    }

    /**
     * Evalúa en orden:
     * - "Alto" si asistencia < 70 o promedio < 14
     * - "Medio" si asistencia < 80 o promedio < 16
     * - "Bajo" en los demás casos
     *
     * Si el estudiante no tiene notas (promedio null) se clasifica solo por su asistencia; si no hay
     * sesiones registradas (asistencia null), solo por su promedio; si no hay ninguno de los dos, es "Bajo".
     */
    public static String calcular(BigDecimal porcentajeAsistencia, BigDecimal promedioNotas) {
        if (porcentajeAsistencia == null && promedioNotas == null) {
            return "Bajo";
        }
        if (promedioNotas == null) {
            return porAsistencia(porcentajeAsistencia);
        }
        if (porcentajeAsistencia == null) {
            return porPromedio(promedioNotas);
        }
        if (porcentajeAsistencia.compareTo(LIMITE_ASISTENCIA_ALTO) < 0
                || promedioNotas.compareTo(LIMITE_PROMEDIO_ALTO) < 0) {
            return "Alto";
        }
        if (porcentajeAsistencia.compareTo(LIMITE_ASISTENCIA_MEDIO) < 0
                || promedioNotas.compareTo(LIMITE_PROMEDIO_MEDIO) < 0) {
            return "Medio";
        }
        return "Bajo";
    }

    private static String porAsistencia(BigDecimal porcentajeAsistencia) {
        if (porcentajeAsistencia.compareTo(LIMITE_ASISTENCIA_ALTO) < 0) {
            return "Alto";
        }
        if (porcentajeAsistencia.compareTo(LIMITE_ASISTENCIA_MEDIO) < 0) {
            return "Medio";
        }
        return "Bajo";
    }

    private static String porPromedio(BigDecimal promedioNotas) {
        if (promedioNotas.compareTo(LIMITE_PROMEDIO_ALTO) < 0) {
            return "Alto";
        }
        if (promedioNotas.compareTo(LIMITE_PROMEDIO_MEDIO) < 0) {
            return "Medio";
        }
        return "Bajo";
    }
}
