import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.nio.file.Path;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import tutoralerta.ListaRiesgo;
import tutoralerta.Repositorio;

class ListaRiesgoTest {

    @TempDir
    Path carpeta;

    Repositorio repo;

    @BeforeEach
    void crearRepositorio() {
        repo = new Repositorio(carpeta);
    }

    /**
     * Registra los estudiantes {cédula, apellido, nivel} con una sesión (todos presentes) y una evaluación.
     * La nota decide el nivel: Alto = 10, Medio = 15, Bajo = 18 (la asistencia es 100 % para todos).
     */
    private void curso(String[][] datos) {
        Map<String, Boolean> asistencia = new LinkedHashMap<>();
        Map<String, String> notas = new HashMap<>();
        for (String[] d : datos) {
            repo.agregarEstudiante(d[0], "Nombre", d[1], d[0] + "@epn.edu.ec");
            asistencia.put(d[0], true);
            notas.put(d[0], nota(d[2]));
        }
        repo.guardarSesion(LocalDate.of(2026, 11, 5), asistencia);
        repo.guardarEvaluacion(null, "Parcial 1", LocalDate.of(2026, 11, 5), notas);
    }

    private static String nota(String nivel) {
        if ("Alto".equals(nivel)) {
            return "10";
        }
        return "Medio".equals(nivel) ? "15" : "18";
    }

    private static String apellido(List<ListaRiesgo.Fila> lista, int posicion) {
        return lista.get(posicion).getEstudiante().getApellidos();
    }

    @Test
    void losDeRiesgoBajoNoAparecenEnLaLista() {
        curso(new String[][]{{"1750000001", "Andrade", "Bajo"}, {"1750000002", "Bravo", "Medio"}});

        List<ListaRiesgo.Fila> lista = ListaRiesgo.armar(repo);

        assertEquals(1, lista.size());
        assertEquals("Bravo", apellido(lista, 0));
    }

    @Test
    void siTodosSonDeRiesgoBajoLaListaEstaVacia() {
        curso(new String[][]{{"1750000001", "Andrade", "Bajo"}, {"1750000002", "Bravo", "Bajo"}});

        assertTrue(ListaRiesgo.armar(repo).isEmpty());
    }

    @Test
    void losDeRiesgoAltoVanAntesQueLosDeRiesgoMedio() {
        // Zambrano (Alto) va primero aunque su apellido sea posterior al de Andrade (Medio)
        curso(new String[][]{{"1750000001", "Zambrano", "Alto"}, {"1750000002", "Andrade", "Medio"}});

        List<ListaRiesgo.Fila> lista = ListaRiesgo.armar(repo);

        assertEquals(2, lista.size());
        assertEquals("Zambrano", apellido(lista, 0));
        assertEquals("Andrade", apellido(lista, 1));
    }

    @Test
    void dentroDelMismoNivelSeOrdenaPorApellido() {
        curso(new String[][]{{"1750000001", "Zambrano", "Alto"}, {"1750000002", "Andrade", "Alto"},
            {"1750000003", "Mena", "Alto"}});

        List<ListaRiesgo.Fila> lista = ListaRiesgo.armar(repo);

        assertEquals("Andrade", apellido(lista, 0));
        assertEquals("Mena", apellido(lista, 1));
        assertEquals("Zambrano", apellido(lista, 2));
    }
}
