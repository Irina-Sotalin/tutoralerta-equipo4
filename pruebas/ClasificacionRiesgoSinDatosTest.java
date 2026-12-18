import static org.junit.jupiter.api.Assertions.assertEquals;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;

import tutoralerta.ClasificacionRiesgo;

class ClasificacionRiesgoSinDatosTest {

    @Test
    void sinNotasYSesentaPorCientoDeAsistenciaEsAlto() {
        assertEquals("Alto", ClasificacionRiesgo.calcular(new BigDecimal("60"), null));
    }

    @Test
    void sinNotasYSetentaYCincoPorCientoDeAsistenciaEsMedio() {
        assertEquals("Medio", ClasificacionRiesgo.calcular(new BigDecimal("75"), null));
    }

    @Test
    void sinNotasYNoventaPorCientoDeAsistenciaEsBajo() {
        assertEquals("Bajo", ClasificacionRiesgo.calcular(new BigDecimal("90"), null));
    }
}
