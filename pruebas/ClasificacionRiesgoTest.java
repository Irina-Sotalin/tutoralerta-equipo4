import static org.junit.jupiter.api.Assertions.assertEquals;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;

import tutoralerta.ClasificacionRiesgo;

class ClasificacionRiesgoTest {

    @Test
    void setentaPorCientoYPromedioDiecisieteEsMedio() {
        assertEquals("Medio", ClasificacionRiesgo.calcular(
                new BigDecimal("70"), new BigDecimal("17")));
    }

    @Test
    void noventaPorCientoYPromedioDieciseisEsBajo() {
        assertEquals("Bajo", ClasificacionRiesgo.calcular(
                new BigDecimal("90"), new BigDecimal("16")));
    }

    @Test
    void setentaYCincoPorCientoYPromedioDieciochoEsMedio() {
        assertEquals("Medio", ClasificacionRiesgo.calcular(
                new BigDecimal("75"), new BigDecimal("18")));
    }

    @Test
    void ochentaYCincoPorCientoYPromedioTreceEsAlto() {
        assertEquals("Alto", ClasificacionRiesgo.calcular(
                new BigDecimal("85"), new BigDecimal("13")));
    }

    @Test
    void sesentaYCincoPorCientoEsAlto() {
        assertEquals("Alto", ClasificacionRiesgo.calcular(
                new BigDecimal("65"), new BigDecimal("18")));
    }

    @Test
    void promedioQuinceYAsistenciaOchentaEsMedio() {
        assertEquals("Medio", ClasificacionRiesgo.calcular(
                new BigDecimal("80"), new BigDecimal("15")));
    }
}