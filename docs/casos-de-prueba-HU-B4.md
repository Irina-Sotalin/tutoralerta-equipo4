# Planificación de casos de prueba: HU-B4 Ficha del estudiante

Equipo 4 · Escenario B (TutorAlerta) · Sprint 2

Historia: *Como tutor, quiero ver la asistencia y el promedio de cada estudiante para preparar la tutoría.*

Los nombres de los casos (HU-B4-CP1, HU-B4-CP2, ...) son los que se usan en los mensajes de los commits `test(...)`.

## Porcentaje de asistencia

Porcentaje = sesiones en que estuvo presente ÷ sesiones registradas × 100, con un decimal. Si no hay sesiones registradas, aparece "Sin datos".

| Caso de prueba | Entrada1: sesiones registradas | Entrada2: sesiones en que estuvo presente | Resultado esperado |
|---|---|---|---|
| HU-B4-CP1 | 8 | 7 | 87,5 % |
| HU-B4-CP2 | 3 | 1 | 33,3 % (se redondea a un decimal) |
| HU-B4-CP3 | 0 | 0 | Sin datos |

## Promedio de notas

Promedio = media de sus notas sobre 20, con dos decimales. Si el estudiante no tiene notas, aparece "Sin notas".

| Caso de prueba | Entrada1: notas del estudiante | Entrada2 | Resultado esperado |
|---|---|---|---|
| HU-B4-CP4 | 14, 16 y 15 | - | 15,00 |
| HU-B4-CP5 | 18,5 y 7,25 | - | 12,88 (12,875 redondeado a dos decimales) |
| HU-B4-CP6 | ninguna nota | - | Sin notas |

## Notas y faltas de la ficha

La ficha muestra todas sus notas y las fechas en que faltó, de la más reciente a la más antigua.

| Caso de prueba | Entrada1: notas (evaluación y fecha) | Entrada2: fechas en que faltó | Resultado esperado |
|---|---|---|---|
| HU-B4-CP7 | Parcial 1 (05/11/2026), Parcial 2 (18/11/2026), Parcial 3 (02/12/2026) | - | Notas en este orden: Parcial 3 (02/12), Parcial 2 (18/11), Parcial 1 (05/11) |
| HU-B4-CP8 | - | 05/11/2026, 18/11/2026, 02/12/2026 | Faltas en este orden: 02/12, 18/11, 05/11 |
| HU-B4-CP9 | ninguna nota | ninguna falta | Las dos listas salen vacías y no hay error |
