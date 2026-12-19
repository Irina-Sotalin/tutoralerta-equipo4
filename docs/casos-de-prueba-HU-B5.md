# Planificación de casos de prueba: HU-B5 Clasificación de riesgo

Equipo 4 · Escenario B (TutorAlerta) · Sprint 2

Historia: *Como tutor, quiero que el sistema clasifique a cada estudiante en riesgo alto, medio o bajo para saber a quién citar primero.*

Los nombres de los casos (HU-B5-CP1, HU-B5-CP2, HU-B5-CP3) son los que se usan en los mensajes de los commits `test(...)` y `feat(...)`. Dentro de cada caso, las letras (a, b, c...) son variantes con distintos datos.

## Regla de clasificación

Las condiciones se revisan en este orden. Los valores exactos del límite no cuentan como "menor".

| Nivel | Condición |
|---|---|
| Alto | Asistencia menor a 70 % o promedio menor a 14 |
| Medio | Asistencia menor a 80 % o promedio menor a 16 |
| Bajo | Todos los demás |

## HU-B5-CP1: nivel de riesgo según asistencia y promedio

| Caso de prueba | Entrada1: asistencia (%) | Entrada2: promedio | Resultado esperado |
|---|---|---|---|
| HU-B5-CP1 (a) | 85 | 13 | Alto (por el promedio) |
| HU-B5-CP1 (b) | 65 | 18 | Alto (por la asistencia) |
| HU-B5-CP1 (c) | 75 | 18 | Medio |
| HU-B5-CP1 (d) | 70 | 17 | Medio (70 exacto no es menor que 70) |
| HU-B5-CP1 (e) | 80 | 15 | Medio (80 exacto no es menor que 80; el promedio es menor que 16) |
| HU-B5-CP1 (f) | 90 | 16 | Bajo (16 exacto no es menor que 16) |

## HU-B5-CP2: estudiante sin notas o sin sesiones registradas

Si el estudiante no tiene notas, se clasifica solo por su asistencia. Si no hay sesiones registradas, solo por su promedio.

| Caso de prueba | Entrada1: asistencia (%) | Entrada2: promedio | Resultado esperado |
|---|---|---|---|
| HU-B5-CP2 (a) | 60 | sin notas | Alto |
| HU-B5-CP2 (b) | 75 | sin notas | Medio |
| HU-B5-CP2 (c) | 90 | sin notas | Bajo |
| HU-B5-CP2 (d) | sin sesiones | 12 | Alto |
| HU-B5-CP2 (e) | sin sesiones | 15 | Medio |
| HU-B5-CP2 (f) | sin sesiones | 17 | Bajo |
| HU-B5-CP2 (g) | sin sesiones | sin notas | Bajo (no se cumple ninguna condición de la tabla; **a confirmar con el equipo y el docente**) |

## HU-B5-CP3: lista de riesgo

La lista muestra solo los niveles alto y medio: primero los de alto y, dentro de cada nivel, ordenados por apellido.

| Caso de prueba | Entrada1: estudiantes y su nivel | Entrada2 | Resultado esperado |
|---|---|---|---|
| HU-B5-CP3 (a) | Andrade (Bajo), Bravo (Medio) | - | Solo Bravo: los de riesgo bajo no aparecen |
| HU-B5-CP3 (b) | Zambrano (Alto), Andrade (Medio) | - | Zambrano, Andrade: el nivel alto va primero aunque su apellido sea posterior |
| HU-B5-CP3 (c) | Zambrano (Alto), Andrade (Alto), Mena (Alto) | - | Andrade, Mena, Zambrano: dentro del mismo nivel, por apellido |
| HU-B5-CP3 (d) | Andrade (Bajo), Bravo (Bajo) | - | Lista vacía, sin error |
