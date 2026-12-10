import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import tutoralerta.EstadisticaAsistencia;

class EstadisticaAsistenciaTest {

    @Test
    void porcentajeDeSieteDeOchoSesionesEs87Coma5() {
        // sesiones registradas: 8, sesiones en que estuvo presente: 7
        assertEquals("87,5 %", EstadisticaAsistencia.porcentaje(8, 7));
    }

    @Test
    void porcentajeDeUnaDeTresSesionesSeRedondeaA33Coma3() {
        assertEquals("33,3 %", EstadisticaAsistencia.porcentaje(3, 1));
    }

    @Test
    void sinSesionesRegistradasMuestraSinDatos() {
        assertEquals("Sin datos", EstadisticaAsistencia.porcentaje(0, 0));
    }
}
