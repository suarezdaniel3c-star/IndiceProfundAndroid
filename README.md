# HIPP — Herramienta Integral del Paciente pluripatológico (Android)

Aplicación clínica gratuita, de código abierto, 100% offline y diseñada con criterios de accesibilidad **WCAG 2.2 AA** y **Material Design 3** para la valoración multidimensional del paciente pluripatológico (con **Índice PROFUND** como eje pronóstico principal y 13 herramientas complementarias).

- **Application ID:** `io.github.suarezdaniel3c.profund`
- **Licencia:** MIT ([LICENSE](LICENSE))
- **Privacidad:** 100% offline, sin permiso `INTERNET` ([PRIVACY.md](PRIVACY.md))

---

## Funcionalidades incluidas (v1.1.0)

- **4 momentos asistenciales:** *Ingreso a internación*, *Paciente internado*, *Alta hospitalaria* y *Ambulatorio / Atención Primaria*, con recomendación de escalas priorizadas por escenario.
- **Dimensión 1 — Pronóstico y Comorbilidad:**
  - **Índice PROFUND** (9 variables, 0–30 pts, 4 estratos y calibración ambulatoria).
  - **Índice PALIAR** (mortalidad a 6 meses en enfermedad crónica no oncológica avanzada).
  - **Índice de Charlson ajustado por edad** (19 comorbilidades y supervivencia a 10 años).
  - **Criterios de Ollero (A–H)** para confirmar pluripatología.
- **Dimensión 2 — Funcionalidad y Fragilidad:** **Índice de Barthel** (sincronizado con PROFUND), **Lawton y Brody** (AIVD), **Índice PROFUNCTION** (deterioro funcional a 12 meses) y **Escala Clínica de Fragilidad (CFS 1–9)**.
- **Dimensión 3 — Cognitiva y Psicoafectiva:** **Cuestionario de Pfeiffer (SPMSQ)** con ajuste educativo, **Mini-Mental (MMSE / MEC Lobo)** y **Yesavage (GDS-15)**.
- **Dimensión 4 — Social, Nutricional y Cuidados:** **Escala de Gijón**, **Zarit reducida (7 ítems)**, **MNA-SF** y **Escala de Braden**.
- **Criterios de Ollero (A–H) con morbimortalidad por categoría:** prevalencia, riesgo de reingreso/mortalidad por categoría y detección automática de sinergias (cardiorrenal A+B, cardiopulmonar A+C, neuro-osteoarticular E+H).
- **Cálculo Conjunto de Morbimortalidad Multidimensional:** integra las categorías A–H junto con las 4 dimensiones clínicas en tres ejes (*Mortalidad conjunta*, *Morbilidad y reingresos*, *Deterioro funcional y cuidados*) y plan sugerido según ECA Cochrane (Ellis et al., 2017), cohortes multicéntricas PROFUND/PALIAR/PROFUNCTION/UMIPIC y metaanálisis validados.
- **Tablero de Resumen Multidimensional:** alertas automáticas por punto de corte, cálculo conjunto y exportación anónima unificada al portapapeles.
- **Accesibilidad universal (WCAG 2.2 AA):** soporte para TalkBack (`LiveRegionMode.Polite`, encabezados semánticos), alto contraste claro/oscuro, objetivos táctiles ≥ 48 dp y escalado al 200%.

---

## Documentación de la revisión sistemática y publicación

El diseño clínico y de usabilidad de esta aplicación se fundamenta en una revisión sistemática en dos ramas:

- [Protocolo PRISMA 2020 (Rama A clínica + Rama B mHealth)](docs/PRISMA_2020_PROTOCOL.md): preguntas PICOTS/PCC, ecuaciones de búsqueda para PubMed y LILACS, criterios de elegibilidad, matriz CHARMS, PROBAST y trazabilidad hacia la app.
- [Matriz MARS, Accesibilidad WCAG 2.2 AA y Piloto SUS](docs/MARS_ACCESSIBILITY_MATRIX.md): instrumento de auditoría para calculadoras médicas Android, viñetas clínicas de prueba y guía para el piloto de usabilidad.
- [Kit de Prueba Cerrada en Google Play (12 testers × 14 días)](docs/CLOSED_TESTING_KIT.md): invitación para colegas, cuestionario SUS y plantilla para solicitar acceso a Producción.
- [Firma automática en GitHub Actions](docs/SIGNING_GITHUB_ACTIONS.md): cómo generar tu keystore `.jks` y cargar los Secrets para obtener el `.aab` firmado directo desde CI.
- [Política de Privacidad Web (GitHub Pages)](docs/privacy.html) · [Versión Markdown](PRIVACY.md)

---

## Cómo compilar y probar el APK / AAB

### Opción A — En la nube con GitHub Actions (sin instalar Android Studio)
1. Asegúrate de que el workflow activo en el repositorio sea [.github/workflows/android-build.yml](.github/workflows/android-build.yml) (elimina cualquier workflow de plantilla antiguo como `android-bluid.yml` si existiera).
2. En cada `push` o `pull_request` a `main` (o manualmente desde la pestaña **Actions → Run workflow**), se ejecutan:
   - `gradle testDebugUnitTest` (pruebas unitarias JVM de PROFUND, Barthel, Pluripatología y ViewModel).
   - `gradle lintDebug` (análisis estático Android Lint).
   - `gradle assembleDebug`, `gradle assembleRelease` y `gradle bundleRelease`.
3. Al finalizar, descarga desde **Artifacts**:
   - `IndiceProfund-debug-apk`: APK listo para instalar y probar en un teléfono Android.
   - `IndiceProfund-release-unsigned-apk` y `IndiceProfund-release-unsigned-aab`: artefactos release listos para firma.
   - `IndiceProfund-reports`: reportes HTML/XML de pruebas y Lint.

### Opción B — En tu computadora con Android Studio
1. Abre la carpeta `IndiceProfundAndroid` desde **Android Studio → Open**.
2. Espera a que finalice la sincronización de Gradle (requiere **JDK 17** y Android SDK 35).
3. Para correr pruebas unitarias: haz clic derecho sobre `app/src/test` → **Run 'Tests in...'** (o ejecuta `gradle testDebugUnitTest`).
4. Para generar el paquete firmado para Google Play: ve a **Build → Generate Signed App Bundle / APK…**.

---

## Compatibilidad con Google Play y F-Droid

- **Sin dependencias privativas:** utiliza únicamente Kotlin, Jetpack Compose, Material 3 y AndroidX (sin Play Services, Firebase ni SDKs de publicidad).
- **Compatible con `fdroid scanner`:** `dependenciesInfo` (`includeInApk = false`, `includeInBundle = false`) configurado en `app/build.gradle.kts`.
- **Metadatos Fastlane:** incluidos en `fastlane/metadata/android/es-ES/`.

---

## Referencias clínicas

- Bernabeu-Wittel M, Ollero-Baturone M, Moreno-Gaviño L, et al. *Development of a new predictive model for polypathological patients. The PROFUND index.* Eur J Intern Med. 2011;22(3):311–317.
- Ollero-Baturone M, et al. *Proceso Asistencial Integrado: Atención a Pacientes Pluripatológicos.* Consejería de Salud, Junta de Andalucía.
- Mahoney FI, Barthel DW. *Functional evaluation: The Barthel Index.* Md State Med J. 1965;14:61–65.
