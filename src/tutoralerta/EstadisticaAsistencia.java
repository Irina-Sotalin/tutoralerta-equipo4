package tutoralerta;

import java.math.BigDecimal;
import java.math.RoundingMode;

/** HU-B4: cálculo del porcentaje de asistencia que se muestra en la ficha del estudiante. */
public final class EstadisticaAsistencia {

    private EstadisticaAsistencia() {
    }

    /**
     * Porcentaje = sesiones en que estuvo presente / sesiones registradas x 100, con un decimal.
     *
     * @return por ejemplo "87,5 %", o "Sin datos" si todavía no hay sesiones registradas
     */
    public static String porcentaje(int sesionesRegistradas, int sesionesPresente) {
        if (sesionesRegistradas == 0) {
            return "Sin datos";
        }
        BigDecimal p = BigDecimal.valueOf(sesionesPresente).multiply(BigDecimal.valueOf(100))
                .divide(BigDecimal.valueOf(sesionesRegistradas), 1, RoundingMode.HALF_UP);
        return p.toPlainString().replace('.', ',') + " %";
    }
}
