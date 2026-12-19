package tutoralerta;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

/**
 * HU-B5: lista de riesgo. Muestra solo a los estudiantes en riesgo alto y medio, primero los de nivel
 * alto y, dentro de cada nivel, ordenados por apellido.
 */
public final class ListaRiesgo {

    private ListaRiesgo() {
    }

    /** Una fila de la lista de riesgo: estudiante, nivel, porcentaje de asistencia y promedio (ya formateados). */
    public static final class Fila {
        private final Estudiante estudiante;
        private final String nivel;
        private final String asistencia;
        private final String promedio;

        public Fila(Estudiante estudiante, String nivel, String asistencia, String promedio) {
            this.estudiante = estudiante;
            this.nivel = nivel;
            this.asistencia = asistencia;
            this.promedio = promedio;
        }

        public Estudiante getEstudiante() { return estudiante; }
        public String getNivel() { return nivel; }
        public String getAsistencia() { return asistencia; }
        public String getPromedio() { return promedio; }
    }

    /** Arma la lista de riesgo con los datos guardados en el repositorio. */
    public static List<Fila> armar(Repositorio repo) {
        int registradas = repo.sesiones().size();
        List<Fila> filas = new ArrayList<>();
        for (Estudiante e : repo.listarEstudiantes()) {
            int presentes = 0;
            for (Map<String, Boolean> sesion : repo.sesiones().values()) {
                if (Boolean.TRUE.equals(sesion.get(e.getCedula()))) {
                    presentes++;
                }
            }
            BigDecimal asistencia = registradas == 0 ? null
                    : BigDecimal.valueOf(presentes * 100L).divide(BigDecimal.valueOf(registradas), 6, RoundingMode.HALF_UP);
            BigDecimal promedio = repo.promedioDe(e.getCedula());
            String nivel = ClasificacionRiesgo.calcular(asistencia, promedio);
            if (!"Bajo".equals(nivel)) {
                String textoPromedio = promedio == null ? "Sin notas" : promedio.toPlainString().replace('.', ',');
                filas.add(new Fila(e, nivel, EstadisticaAsistencia.porcentaje(registradas, presentes), textoPromedio));
            }
        }
        // los de nivel Alto primero; la lista de estudiantes ya viene ordenada por apellido
        filas.sort(Comparator.comparingInt(f -> "Alto".equals(f.getNivel()) ? 0 : 1));
        return filas;
    }
}
