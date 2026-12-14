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
     */
    public static String calcular(BigDecimal porcentajeAsistencia, BigDecimal promedioNotas) {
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
}