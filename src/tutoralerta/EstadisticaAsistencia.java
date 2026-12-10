package tutoralerta;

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
        double p = sesionesPresente * 100.0 / sesionesRegistradas;
        return String.valueOf(p).replace('.', ',') + " %";
    }
}
