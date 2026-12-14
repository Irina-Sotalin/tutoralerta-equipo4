import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.nio.file.Path;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import tutoralerta.FichaEstudiante;
import tutoralerta.Repositorio;

class FichaEstudianteTest {

    private static final String ANA = "1750000001";

    @TempDir
    Path carpeta;

    Repositorio repo;

    @BeforeEach
    void crearRepositorio() {
        repo = new Repositorio(carpeta);
        repo.agregarEstudiante(ANA, "Ana", "Andrade", "ana@epn.edu.ec");
    }

    private static Map<String, String> nota(String valor) {
        return Collections.singletonMap(ANA, valor);
    }

    private static Map<String, Boolean> asistencia(boolean presente) {
        return Collections.singletonMap(ANA, presente);
    }

    @Test
    void notasSeListanDeLaMasRecienteALaMasAntigua() {
        // se guardan fuera de orden a propósito
        repo.guardarEvaluacion(null, "Parcial 1", LocalDate.of(2026, 11, 5), nota("14"));
        repo.guardarEvaluacion(null, "Parcial 3", LocalDate.of(2026, 12, 2), nota("18"));
        repo.guardarEvaluacion(null, "Parcial 2", LocalDate.of(2026, 11, 18), nota("16"));

        List<FichaEstudiante.NotaFicha> notas = FichaEstudiante.notas(repo, ANA);

        assertEquals(3, notas.size());
        assertEquals("Parcial 3", notas.get(0).getEvaluacion());
        assertEquals("Parcial 2", notas.get(1).getEvaluacion());
        assertEquals("Parcial 1", notas.get(2).getEvaluacion());
    }

    @Test
    void fechasDeFaltaSeListanDeLaMasRecienteALaMasAntigua() {
        // se guardan fuera de orden a propósito; el 20/11 estuvo presente
        repo.guardarSesion(LocalDate.of(2026, 11, 5), asistencia(false));
        repo.guardarSesion(LocalDate.of(2026, 12, 2), asistencia(false));
        repo.guardarSesion(LocalDate.of(2026, 11, 20), asistencia(true));
        repo.guardarSesion(LocalDate.of(2026, 11, 18), asistencia(false));

        List<LocalDate> faltas = FichaEstudiante.fechasDeFalta(repo, ANA);

        assertEquals(Arrays.asList(
                LocalDate.of(2026, 12, 2), LocalDate.of(2026, 11, 18), LocalDate.of(2026, 11, 5)), faltas);
    }

    @Test
    void estudianteSinNotasNiFaltasTieneListasVacias() {
        repo.guardarEvaluacion(null, "Parcial 1", LocalDate.of(2026, 11, 5), nota("14"));
        repo.guardarSesion(LocalDate.of(2026, 11, 5), asistencia(true));
        // Beto se registra después: no tiene notas ni filas de asistencia
        repo.agregarEstudiante("1750000002", "Beto", "Bravo", "beto@epn.edu.ec");

        assertTrue(FichaEstudiante.notas(repo, "1750000002").isEmpty());
        assertTrue(FichaEstudiante.fechasDeFalta(repo, "1750000002").isEmpty());
    }
}
