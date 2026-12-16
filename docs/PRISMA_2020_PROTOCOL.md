# Protocolo de Revisión Sistemática (PRISMA-P / PRISMA 2020)

**Título:** Desempeño pronóstico del Índice PROFUND en pacientes pluripatológicos y auditoría sistemática de aplicaciones móviles de cálculo clínico: protocolo de revisión sistemática para el desarrollo de una aplicación Android accesible.

**Registro prospectivo recomendado:**
- **PROSPERO:** Rama A (revisión de modelo pronóstico clínico).
- **OSF (Open Science Framework):** Protocolo completo (Rama A + Rama B, auditoría en Google Play Store y matriz MARS/WCAG).

**Guías metodológicas de referencia:** PRISMA-P (protocolo), PRISMA 2020 (reporte y flujo de selección), CHARMS (extracción de estudios pronósticos) y PROBAST (riesgo de sesgo y aplicabilidad).

---

## 1. Preguntas de investigación

### Rama A — Evidencia clínica del Índice PROFUND (Formato PICOTS)
> En adultos con pluripatología en ámbitos hospitalarios o de atención primaria, ¿cuál es el rendimiento predictivo (discriminación, calibración y utilidad clínica) del Índice PROFUND para estimar la mortalidad y qué brechas operativas condicionan su aplicación en la práctica asistencial?

| Componente | Definición operativa |
|---|---|
| **P (Población)** | Adultos (≥ 18 años) clasificados como pluripatológicos (criterios de Ollero-Baturone u otros equivalentes de enfermedad crónica compleja). |
| **I (Modelo índice)** | Índice PROFUND (9 variables dicotómicas, 0–30 puntos, 4 estratos de riesgo). |
| **C (Comparador)** | Juicio clínico subjetivo del médico tratante, otros índices pronósticos (PALIAR, Walter, Charlson, NECPAL) o cohortes de validación externa sin comparador. |
| **O (Outcome)** | Primario: mortalidad por todas las causas a 12 meses (alta hospitalaria) y 24 meses (atención primaria). Secundarios: mortalidad intrahospitalaria, reingresos y discordancias operativas al puntuar ítems (Barthel, delirium, cuidador). |
| **T (Timing)** | Medición al ingreso, al alta hospitalaria o en consulta ambulatoria; seguimiento ≥ 3 meses (preferente 12–24 meses). |
| **S (Setting)** | Internación de clínica médica/geriatría, urgencias/guardia y atención primaria de la salud. |

### Rama B — Auditoría de aplicaciones móviles existentes (Formato PCC)
> ¿Qué calidad técnica, rigor científico y nivel de accesibilidad presentan las aplicaciones móviles disponibles para calcular el Índice PROFUND u otros scores pronósticos en pacientes crónicos complejos en entornos Android?

| Componente | Definición operativa |
|---|---|
| **P (Población)** | Profesionales de la salud (medicina, enfermería, cuidados paliativos, estudiantes) y usuarios con requerimientos de accesibilidad visual o motora. |
| **C (Concepto)** | Aplicaciones que calculan el Índice PROFUND (dedicadas o suites geriátricas/pluripatológicas) evaluadas mediante calidad **MARS** y cumplimiento **WCAG 2.2 nivel AA**. |
| **C (Contexto)** | Google Play Store (Android) y literatura científica indexada sobre usabilidad y accesibilidad de calculadoras clínicas mHealth. |

---

## 2. Estrategia y ecuaciones de búsqueda

**Ventana temporal:** Enero de 2011 (publicación original de Bernabeu-Wittel et al.) hasta la fecha de ejecución de la búsqueda, sin restricción de idioma en la captura inicial.

### 2.1. PubMed (MEDLINE)

**Rama A — Validación y desempeño del Índice PROFUND:**
```text
("PROFUND"[tiab] OR "PROFUND index"[tiab] OR "indice PROFUND"[tiab] OR "PROFOUND index"[tiab])
AND
(
  "Multiple Chronic Conditions"[Mesh] OR "Comorbidity"[Mesh] OR "Multimorbidity"[Mesh]
  OR "pluripathological"[tiab] OR "polypathological"[tiab] OR "multimorbid*"[tiab]
  OR "complex chronic"[tiab] OR "chronic complex"[tiab]
  OR "Prognosis"[Mesh] OR "Mortality"[Mesh] OR "Validation Study"[pt]
  OR "prognos*"[tiab] OR "mortalit*"[tiab] OR "validat*"[tiab] OR "calibrat*"[tiab]
)
```

**Rama B — Literatura mHealth sobre calculadoras pronósticas y accesibilidad:**
```text
("Mobile Applications"[Mesh] OR "Smartphone"[Mesh] OR "Telemedicine"[Mesh] OR "mobile app*"[tiab] OR "Android"[tiab] OR "mHealth"[tiab])
AND
("Clinical Decision Rules"[Mesh] OR "prognostic calculator*"[tiab] OR "clinical calculator*"[tiab] OR "scoring system*"[tiab] OR "PROFUND"[tiab])
AND
("Accessibility"[tiab] OR "Usability"[tiab] OR "Mobile App Rating Scale"[tiab] OR "MARS"[tiab] OR "User-Centered Design"[Mesh] OR "WCAG"[tiab])
```

### 2.2. LILACS (vía BVS)

**Rama A — Evidencia clínica:**
```text
(tw:("PROFUND" OR "indice PROFUND" OR "índice PROFUND" OR "PROFOUND index"))
AND
(
  mh:("Comorbilidad" OR "Multimorbilidad" OR "Enfermedad Crónica" OR "Pronóstico" OR "Mortalidad")
  OR tw:("pluripatológico" OR "pluripatológicos" OR "pluripatología" OR "multimorbilidad" OR "crónico complejo" OR "pronóstico" OR "mortalidad" OR "validación" OR "validacao" OR "mortalidade")
)
```

**Rama B — Aplicaciones móviles y usabilidad clínica:**
```text
(mh:("Aplicaciones Móviles" OR "Telemedicina") OR tw:("aplicación móvil" OR "aplicaciones móviles" OR "aplicativo móvel" OR "Android" OR "mHealth"))
AND
(tw:("calculadora clínica" OR "escala pronóstica" OR "índice pronóstico" OR "PROFUND" OR "pluripatología"))
AND
(tw:("accesibilidad" OR "usabilidad" OR "acessibilidade" OR "usabilidade" OR "MARS"))
```

### 2.3. Fuentes complementarias y Google Play Store
- **Bases adicionales:** Embase, SciELO, Cochrane Library y revisión manual de referencias citadas (*snowballing*).
- **Google Play Store (Rama B):** Búsqueda en sesión limpia (sin personalización, región y fecha registradas) con los términos: `"PROFUND"`, `"Índice PROFUND"`, `"pluripatológico"`, `"calculadora geriátrica"`, `"prognostic index multimorbidity"` y `"clinical calculator geriatrics"`. Se revisan los primeros 50 resultados por relevancia por término y se deduplican por `package_name`.

---

## 3. Criterios de inclusión y exclusión

| Dimensión | Inclusión | Exclusión |
|---|---|---|
| **Rama A: Diseño** | Cohortes prospectivas/retrospectivas, validaciones externas, estudios comparativos de precisión pronóstica y revisiones previas (para verificación de referencias). | Reportes de caso, editoriales, cartas sin datos originales, protocolos sin resultados o resúmenes sin métricas extraíbles. |
| **Rama A: Datos** | Al menos una métrica de rendimiento (estadístico C/AUC, sensibilidad, especificidad, calibración, mortalidad por estrato) o barreras operativas de aplicación. | Estudios que solo mencionan el puntaje como dato basal descriptivo sin evaluar desenlaces ni aplicabilidad. |
| **Rama A: Idioma/Fecha** | Español, inglés o portugués; desde enero de 2011. | Otros idiomas sin traducción validada; publicaciones previas a 2011. |
| **Rama B: Apps Android** | Apps Android disponibles que calculan el Índice PROFUND (dedicadas o en suite clínica), en español/inglés/portugués, gratuitas o con prueba funcional. | Apps exclusivas de iOS, apps con cierre forzoso al iniciar, acceso restringido institucional cerrado o documentos PDF/libros sin cálculo interactivo. |

---

## 4. Selección, extracción de datos (CHARMS) y sesgo (PROBAST)

1. **Deduplicación y cribado:** Exportación RIS/BibTeX a Zotero/Rayyan. Dos revisores independientes evalúan títulos/resúmenes y textos completos; discrepancias por consenso o tercer revisor. Concordancia medida con **Kappa de Cohen**.
2. **Plantilla de extracción CHARMS (Rama A):** Autor/año, país, ámbito asistencial, tamaño muestral, edad media, criterio de pluripatología, distribución por estratos PROFUND, mortalidad observada vs. predicha, AUC (IC 95%), calibración (Hosmer-Lemeshow, razón O/E, pendiente) y dificultades operativas de los 9 ítems.
3. **Riesgo de sesgo PROBAST (Rama A):** Evaluación por 4 dominios (participantes, predictores, desenlace, análisis) + aplicabilidad (bajo, alto, incierto).
4. **Síntesis:** Narrativa estructurada por ámbito y región geográfica. Si existen ≥ 3 estudios homogéneos por ámbito con AUC e IC 95%/EE, metaanálisis de efectos aleatorios (DerSimonian-Laird o REML) con evaluación de heterogeneidad ($I^2$).

---

## 5. Matriz de trazabilidad hacia la aplicación Android

| Hallazgo de la revisión | Requisito implementado en `IndiceProfundAndroid` |
|---|---|
| Sobreestimación de mortalidad en ambulatorio (Rama A) | Selector obligatorio de ámbito (`Alta hospitalaria` vs. `Atención Primaria`) con intervalos diferenciados y nota clínica de calibración (`ResultCard.kt`). |
| Variabilidad al estimar Barthel, disnea o pluripatología (Rama A) | Filtro previo opcional de Pluripatología A–H (`PluripathologySheet.kt`), minicalculadora integrada de Barthel (`BarthelSheet.kt`) y definiciones operativas por ítem (`ProfundModels.kt`). |
| Bajo puntaje MARS en funcionalidad/fuentes (Rama B) | Flujo en pantalla única, copiado anónimo al portapapeles (`ProfundCalculator.formatAnonymousClinicalSummary`) y diálogo de evidencia científica (`ProfundScreen.kt`). |
| Brechas de accesibilidad WCAG 2.2 AA y privacidad (Rama B) | Material 3 nativo con contraste ≥ 4,5:1, áreas táctiles ≥ 48 dp, `LiveRegionMode.Polite` para TalkBack, soporte 200% de fuente, 0 permisos de red (`AndroidManifest.xml`). |
