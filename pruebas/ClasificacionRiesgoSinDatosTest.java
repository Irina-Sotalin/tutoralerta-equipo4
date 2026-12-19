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

    @Test
    void sinSesionesYPromedioDoceEsAlto() {
        assertEquals("Alto", ClasificacionRiesgo.calcular(null, new BigDecimal("12")));
    }

    @Test
    void sinSesionesYPromedioQuinceEsMedio() {
        assertEquals("Medio", ClasificacionRiesgo.calcular(null, new BigDecimal("15")));
    }

    @Test
    void sinSesionesYPromedioDiecisieteEsBajo() {
        assertEquals("Bajo", ClasificacionRiesgo.calcular(null, new BigDecimal("17")));
    }

    @Test
    void sinNotasNiSesionesEsBajo() {
        assertEquals("Bajo", ClasificacionRiesgo.calcular(null, null));
    }
}
