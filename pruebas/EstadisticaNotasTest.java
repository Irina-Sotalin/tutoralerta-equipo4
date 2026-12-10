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
}
