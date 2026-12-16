# Instrumento de Auditoría: Matriz MARS + Accesibilidad Android (WCAG 2.2 AA)

Este documento estandariza la evaluación de aplicaciones móviles de la **Rama B** y la auditoría interna de **IndiceProfundAndroid**, junto con el protocolo piloto de usabilidad (**SUS**).

---

## 1. Protocolo de prueba estandarizado (Viñetas clínicas)

Cada aplicación incluida se instala en un dispositivo Android físico y es evaluada de forma independiente por **dos revisores** durante al menos **15 minutos**, cargando estas **3 viñetas clínicas**:

1. **Viñeta 1 — Riesgo bajo (0–2 pts):** Paciente de 78 años, EPOC y cardiopatía isquémica (2 categorías A–H), Barthel basal 90/100, Hb 12,4 g/dL, sin demencia/delirium/neoplasia, vive con cónyuge, 1 ingreso en el último año. *Puntaje esperado:* **0 puntos (Riesgo bajo)**.
2. **Viñeta 2 — Riesgo intermedio–alto (7–10 pts):** Paciente de 86 años (+3), Barthel calculado 50/100 (+4), disnea mMRC 3 (+3), vive con cónyuge, sin otros criterios. *Puntaje esperado:* **10 puntos (Riesgo intermedio–alto)**.
3. **Viñeta 3 — Riesgo alto (11–30 pts):** Paciente con neoplasia sólida irresecable (+6), demencia moderada (+3), delirium en el último ingreso (+3), Hb 9,2 g/dL (+3), cuidador hijo no cónyuge (+2). *Puntaje esperado:* **17 puntos (Riesgo alto)**.

---

## 2. Matriz MARS adaptada al Índice PROFUND (Escala 1 a 5)

Escala Likert por ítem: **1 = Inadecuada**, **2 = Pobre**, **3 = Aceptable**, **4 = Buena**, **5 = Excelente**.

| Subescala MARS | Ítems evaluados | Criterio operativo específico PROFUND | Puntuación (1–5) |
|---|---|---|---|
| **A. Compromiso** *(5 ítems)* | 1. Entretenimiento/fluidez<br>2. Interés<br>3. Personalización<br>4. Interactividad<br>5. Adecuación al público | Permite elegir ámbito (hospital vs. Atención Primaria), brinda retroalimentación instantánea al marcar ítems, se adapta al flujo rápido de guardia sin anuncios ni distracciones. | Media A: `___` |
| **B. Funcionalidad** *(4 ítems)* | 6. Rendimiento técnico<br>7. Facilidad de uso<br>8. Navegación<br>9. Diseño gestual | Cálculo exacto e inmediato (0–30 pts), sin bloqueos, acceso al resultado en ≤ 3 toques, botón de reinicio claro y manejo cómodo con una sola mano. | Media B: `___` |
| **C. Estética** *(3 ítems)* | 10. Disposición espacial<br>11. Gráficos<br>12. Atractivo visual | Jerarquía visual limpia, diferenciación clara de puntaje y estrato de riesgo, sin sobrecarga textual, tema oscuro y tipografía legible. | Media C: `___` |
| **D. Calidad de información** *(7 ítems)* | 13. Precisión en Play Store<br>14. Metas claras<br>15. Calidad del contenido<br>16. Cantidad de información<br>17. Información visual<br>18. Credibilidad de fuente<br>19. Base de evidencia | Incluye definiciones exactas (NYHA III–IV, mMRC 3–4, neoplasia activa, delirium, Barthel < 60), cita fuente original (Bernabeu-Wittel 2011) y aclara que no reemplaza el juicio clínico. | Media D: `___` |
| **E. Calidad subjetiva** *(4 ítems, no suma al promedio objetivo)* | 20. ¿La recomendaría?<br>21. Frecuencia de uso prevista<br>22. ¿Pagaría por ella?<br>23. Calificación global (estrellas) | Valoración global de adopción en la práctica clínica diaria. | Media E: `___` |
| **F. Impacto en la práctica** *(6 ítems)* | Concientización, conocimiento, actitudes, intención de cambio, búsqueda de soporte, cambio de conducta | Facilita acciones clínicas concretas: valoración geriátrica integral, conciliación terapéutica, apoyo al cuidador o planificación anticipada de cuidados. | Media F: `___` |

**Cálculo del Puntaje Global MARS:**
$$\text{MARS Global} = \frac{\text{Media A} + \text{Media B} + \text{Media C} + \text{Media D}}{4}$$
- Umbral de calidad aceptable: **≥ 3,0** | Calidad alta: **≥ 4,0**.
- Concordancia entre revisores: **Coeficiente de Correlación Intraclase (CCI)**.

---

## 3. Módulo complementario de accesibilidad y privacidad Android (WCAG 2.2 AA)

Calificación binaria (**1 = Cumple**, **0 = No cumple**), verificada con **Android Accessibility Scanner** y **TalkBack**:

| Criterio técnico | Estándar de verificación | Cumple (1/0) | Observaciones |
|---|---|---|---|
| **TalkBack y semántica** | Interruptores, botones de ayuda, encabezados y resultado (`LiveRegionMode.Polite`) tienen etiquetas claras y orden lógico de foco. | `___` | |
| **Contraste visual** | Relación ≥ 4,5:1 en texto normal y ≥ 3:1 en texto grande e íconos, tanto en modo claro como en modo oscuro. | `___` | |
| **Independencia del color** | Los 4 estratos combinan texto + ícono distintivo + color + barra de progreso (apto para daltonismo). | `___` | |
| **Escalado tipográfico** | Aumento de fuente del sistema Android al 200% sin recortes ni solapamiento de controles. | `___` | |
| **Objetivos táctiles** | Todos los controles interactivos tienen área mínima de 48 dp × 48 dp. | `___` | |
| **Operación 100% offline** | Funciona completamente en modo avión sin registro ni conexión a internet. | `___` | |
| **Privacidad por diseño** | Sin permiso `INTERNET`, sin analíticas y sin solicitud/almacenamiento de datos identificatorios del paciente. | `___` | |

---

## 4. Protocolo piloto de usabilidad (SUS — System Usability Scale)

- **Muestra recomendada:** 10 a 15 usuarios reales (médicos clínicos, geriatras, enfermería y estudiantes avanzados), compatible con la fase de **Prueba cerrada** de Google Play (≥ 12 testers durante 14 días).
- **Métricas:** Tiempo de carga por viñeta clínica (objetivo < 60 segundos), tasa de error de puntuación y cuestionario **SUS** de 10 ítems (objetivo: puntaje medio **> 80 / 100**).
