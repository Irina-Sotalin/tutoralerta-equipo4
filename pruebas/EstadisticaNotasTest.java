import static org.junit.jupiter.api.Assertions.assertEquals;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;

import tutoralerta.EstadisticaNotas;

class EstadisticaNotasTest {

    private static List<BigDecimal> notas(String... valores) {
        List<BigDecimal> lista = new ArrayList<>();
        for (String v : valores) {
            lista.add(new BigDecimal(v));
        }
        return lista;
    }

    @Test
    void promedioDeCatorceDieciseisYQuinceEs15Coma00() {
        assertEquals("15,00", EstadisticaNotas.promedio(notas("14", "16", "15")));
    }

    @Test
    void promedioDeDieciochoComaCincoYSieteComaVeinticincoSeRedondeaA12Coma88() {
        // 12,875 se redondea a 12,88
        assertEquals("12,88", EstadisticaNotas.promedio(notas("18.5", "7.25")));
    }

    @Test
    void sinNotasMuestraSinNotas() {
        assertEquals("Sin notas", EstadisticaNotas.promedio(notas()));
    }
}
