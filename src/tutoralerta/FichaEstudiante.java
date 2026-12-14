package tutoralerta;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

/** HU-B4: datos de la ficha de un estudiante: sus notas y las fechas en que faltó. */
public final class FichaEstudiante {

    private FichaEstudiante() {
    }

    /** Una nota de la ficha: evaluación, fecha de la evaluación y calificación. */
    public static final class NotaFicha {
        private final String evaluacion;
        private final LocalDate fecha;
        private final BigDecimal nota;

        public NotaFicha(String evaluacion, LocalDate fecha, BigDecimal nota) {
            this.evaluacion = evaluacion;
            this.fecha = fecha;
            this.nota = nota;
        }

        public String getEvaluacion() { return evaluacion; }
        public LocalDate getFecha() { return fecha; }
        public BigDecimal getNota() { return nota; }
    }

    /** Todas las notas del estudiante, de la evaluación más reciente a la más antigua. */
    public static List<NotaFicha> notas(Repositorio repo, String cedula) {
        List<NotaFicha> lista = new ArrayList<>();
        for (Evaluacion ev : repo.listarEvaluaciones()) {
            BigDecimal nota = repo.notasDe(ev.getId()).get(cedula);
            if (nota != null) {
                lista.add(new NotaFicha(ev.getNombre(), ev.getFecha(), nota));
            }
        }
        lista.sort(Comparator.comparing(NotaFicha::getFecha).reversed());
        return lista;
    }

    /** Fechas en que el estudiante faltó, de la más reciente a la más antigua. */
    public static List<LocalDate> fechasDeFalta(Repositorio repo, String cedula) {
        List<LocalDate> fechas = new ArrayList<>();
        // repo.sesiones() ya viene ordenado de la más reciente a la más antigua
        for (Map.Entry<LocalDate, Map<String, Boolean>> sesion : repo.sesiones().entrySet()) {
            if (Boolean.FALSE.equals(sesion.getValue().get(cedula))) {
                fechas.add(sesion.getKey());
            }
        }
        return fechas;
    }
}
