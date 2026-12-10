package tutoralerta;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

/** HU-B4: cálculo del promedio de notas que se muestra en la ficha del estudiante. */
public final class EstadisticaNotas {

    private EstadisticaNotas() {
    }

    /**
     * Promedio = media de las notas (sobre 20), con dos decimales.
     *
     * @return por ejemplo "15,00", o "Sin notas" si el estudiante no tiene ninguna nota
     */
    public static String promedio(List<BigDecimal> notas) {
        if (notas.isEmpty()) {
            return "Sin notas";
        }
        BigDecimal suma = BigDecimal.ZERO;
        for (BigDecimal nota : notas) {
            suma = suma.add(nota);
        }
        BigDecimal promedio = suma.divide(BigDecimal.valueOf(notas.size()), 2, RoundingMode.HALF_UP);
        return promedio.toPlainString().replace('.', ',');
    }
}
