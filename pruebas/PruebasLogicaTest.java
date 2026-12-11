import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assumptions.assumeTrue;

import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;
import org.junit.jupiter.api.io.TempDir;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import tutoralerta.Repositorio;
import tutoralerta.ValidacionException;
import tutoralerta.Validador;

/**
 * Pruebas JUnit 5 de las reglas de las historias del Sprint 1 (HU-B1, HU-B2 y HU-B3).
 * Son las mismas pruebas que tenia PruebasLogica.java, ahora como tests independientes.
 * Ejecutar con pruebas.bat / ./pruebas.sh o desde el IDE (clic derecho > Run).
 */
class PruebasLogicaTest {

    private static final LocalDate D1 = LocalDate.of(2026, 11, 18);

    @TempDir
    Path tmp;

    Repositorio r;

    @BeforeEach
    void crearRepositorio() {
        r = new Repositorio(tmp);
    }

    // ---------- ayudas

    /** Verifica que la accion lance ValidacionException y que su mensaje contenga el texto indicado. */
    private static void assertError(String contiene, Executable accion) {
        ValidacionException e = assertThrows(ValidacionException.class, accion);
        assertTrue(e.getMessage().contains(contiene),
                "El mensaje \"" + e.getMessage() + "\" debia contener \"" + contiene + "\"");
    }

    private void registrarDosEstudiantes() {
        r.agregarEstudiante("1750000002", "Zoila", "Zambrano", "zoila@epn.edu.ec");
        r.agregarEstudiante("1750000001", "Ana", "Andrade", "ana@epn.edu.ec");
    }

    private Map<String, String> notasBase() {
        Map<String, String> notas = new HashMap<>();
        notas.put("1750000001", "18,5");
        notas.put("1750000002", "7.25");
        return notas;
    }

    // ---------- HU-B1: registrar estudiantes

    @Test
    @DisplayName("B1 lista ordenada por apellido")
    void b1ListaOrdenadaPorApellido() {
        registrarDosEstudiantes();
        assertEquals("Andrade", r.listarEstudiantes().get(0).getApellidos());
    }

    @Test
    @DisplayName("B1 cédula repetida")
    void b1CedulaRepetida() {
        registrarDosEstudiantes();
        assertError("Ya existe", () -> r.agregarEstudiante("1750000001", "X", "Y", "x@y.com"));
    }

    @Test
    @DisplayName("B1 cédula de 9 dígitos")
    void b1CedulaDeNueveDigitos() {
        assertError("10 dígitos", () -> r.agregarEstudiante("175000000", "X", "Y", "x@y.com"));
    }

    @Test
    @DisplayName("B1 cédula con letras")
    void b1CedulaConLetras() {
        assertError("10 dígitos", () -> r.agregarEstudiante("17500000AB", "X", "Y", "x@y.com"));
    }

    @Test
    @DisplayName("B1 campo vacío")
    void b1CampoVacio() {
        assertError("obligatorios", () -> r.agregarEstudiante("1750000003", "", "Y", "x@y.com"));
    }

    @Test
    @DisplayName("B1 correo inválido")
    void b1CorreoInvalido() {
        assertError("correo", () -> r.agregarEstudiante("1750000003", "X", "Y", "sin-arroba"));
    }

    @Test
    @DisplayName("B1 edición guardada")
    void b1EdicionGuardada() {
        registrarDosEstudiantes();
        r.editarEstudiante("1750000001", "Ana María", "Andrade", "ana.m@epn.edu.ec");
        assertEquals("Ana María", r.listarEstudiantes().get(0).getNombres());
    }

    @Test
    @DisplayName("B1 no se duplicó al editar")
    void b1NoSeDuplicaAlEditar() {
        registrarDosEstudiantes();
        r.editarEstudiante("1750000001", "Ana María", "Andrade", "ana.m@epn.edu.ec");
        assertEquals(2, r.listarEstudiantes().size());
    }

    @Test
    @DisplayName("B1 datos persisten al reabrir")
    void b1DatosPersistenAlReabrir() {
        registrarDosEstudiantes();
        r.editarEstudiante("1750000001", "Ana María", "Andrade", "ana.m@epn.edu.ec");
        Repositorio reabierto = new Repositorio(tmp); // simula cerrar y abrir
        assertEquals(2, reabierto.listarEstudiantes().size());
        assertEquals("Ana María", reabierto.listarEstudiantes().get(0).getNombres());
    }

    // ---------- HU-B2: tomar asistencia

    private Map<String, Boolean> asistenciaBase() {
        Map<String, Boolean> asis = new LinkedHashMap<>();
        asis.put("1750000001", true);
        asis.put("1750000002", false);
        return asis;
    }

    @Test
    @DisplayName("B2 sesión repetida en la misma fecha")
    void b2SesionRepetidaEnLaMismaFecha() {
        registrarDosEstudiantes();
        Map<String, Boolean> asis = asistenciaBase();
        r.guardarSesion(D1, asis);
        assertError("Ya existe una sesión", () -> r.guardarSesion(D1, asis));
    }

    @Test
    @DisplayName("B2 sesión persiste")
    void b2SesionPersiste() {
        registrarDosEstudiantes();
        r.guardarSesion(D1, asistenciaBase());
        assertEquals(Boolean.FALSE, new Repositorio(tmp).sesiones().get(D1).get("1750000002"));
    }

    @Test
    @DisplayName("B2 lista vacía")
    void b2ListaVacia() {
        registrarDosEstudiantes();
        assertError("No hay estudiantes", () -> r.guardarSesion(LocalDate.of(2026, 11, 19), new HashMap<>()));
    }

    // ---------- HU-B3: registrar notas

    @Test
    @DisplayName("B3 guarda y recupera notas")
    void b3GuardaYRecuperaNotas() {
        registrarDosEstudiantes();
        int id = r.guardarEvaluacion(null, "Parcial 1", D1, notasBase());
        BigDecimal nota = new Repositorio(tmp).notasDe(id).get("1750000001");
        assertEquals(0, nota.compareTo(new BigDecimal("18.5")));
    }

    @ParameterizedTest(name = "B3 nota inválida \"{0}\" no guarda")
    @ValueSource(strings = {"21", "-1", "abc", "", "7.255", "1e1", "NaN", "--3"})
    void b3NotaInvalidaNoGuarda(String mala) {
        registrarDosEstudiantes();
        Map<String, String> notas = notasBase();
        r.guardarEvaluacion(null, "Parcial 1", D1, notas);
        Map<String, String> conError = new HashMap<>(notas);
        conError.put("1750000002", mala);
        assertError("no se guardó", () -> r.guardarEvaluacion(null, "Otra", D1, conError));
        assertEquals(1, r.listarEvaluaciones().size(), "No debia guardarse ninguna evaluacion nueva");
    }

    @Test
    @DisplayName("B3 acepta 0 y 20")
    void b3AceptaLosLimites() {
        registrarDosEstudiantes();
        Map<String, String> limites = new HashMap<>();
        limites.put("1750000001", "0");
        limites.put("1750000002", "20");
        r.guardarEvaluacion(null, "Limites", D1, limites);
        assertEquals(1, r.listarEvaluaciones().size());
    }

    @Test
    @DisplayName("B3 nombre vacío")
    void b3NombreVacio() {
        registrarDosEstudiantes();
        assertError("obligatorio", () -> r.guardarEvaluacion(null, "  ", D1, notasBase()));
    }

    @Test
    @DisplayName("B3 nombre repetido")
    void b3NombreRepetido() {
        registrarDosEstudiantes();
        r.guardarEvaluacion(null, "Parcial 1", D1, notasBase());
        assertError("Ya existe", () -> r.guardarEvaluacion(null, "parcial 1", D1, notasBase()));
    }

    @Test
    @DisplayName("B3 corregir evaluación abierta")
    void b3CorregirEvaluacionAbierta() {
        registrarDosEstudiantes();
        Map<String, String> notas = notasBase();
        int id = r.guardarEvaluacion(null, "Parcial 1", D1, notas);
        notas.put("1750000002", "9");
        r.guardarEvaluacion(id, "Parcial 1", D1, notas);
        assertEquals(0, r.notasDe(id).get("1750000002").compareTo(new BigDecimal("9")));
        assertEquals(1, r.listarEvaluaciones().size(), "Corregir no debe crear otra evaluacion");
    }

    // ---------- Fechas

    @Test
    @DisplayName("Fecha inválida")
    void fechaInvalida() {
        assertError("no es válida", () -> Validador.parseFecha("31/02/2026"));
    }

    @Test
    @DisplayName("Fecha vacía")
    void fechaVacia() {
        assertError("obligatoria", () -> Validador.parseFecha(""));
    }

    @Test
    @DisplayName("Fecha válida")
    void fechaValida() {
        assertEquals(LocalDate.of(2026, 1, 5), Validador.parseFecha("5/1/2026"));
    }

    // ---------- Datos de prueba entregados (dist/datos)

    @Test
    @DisplayName("Datos de prueba entregados: 13 estudiantes, 10 sesiones y 4 evaluaciones; la última estudiante no tiene notas")
    void datosDePruebaEntregados() {
        Path dist = Paths.get("dist", "datos");
        assumeTrue(Files.exists(dist), "No se encontro dist/datos (ejecutar desde la raiz del proyecto)");
        Repositorio real = new Repositorio(dist);
        assertEquals(13, real.listarEstudiantes().size());
        assertEquals(10, real.sesiones().size());
        assertEquals(4, real.listarEvaluaciones().size());
        assertEquals(12, real.notasDe(2).size());
        assertEquals(12, real.notasDe(4).size());
        assertNull(real.promedioDe("1750123413"), "La estudiante 1750123413 no debe tener notas");
    }
}
