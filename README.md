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

Las mismas que muestra la pestaña **Evidencia** de la app, comprobadas en diciembre de 2026.

**Valoración Geriátrica Integral (VGI)**

- Ellis G, Gardner M, Tsiachristas A, et al. Comprehensive geriatric assessment for older adults admitted to hospital. Cochrane Database Syst Rev. 2017;(9):CD006211. doi:10.1002/14651858.CD006211.pub3.
- Xu Y, Ji T, Li X, et al. Int J Nurs Stud. 2024;159:104849. doi:10.1016/j.ijnurstu.2024.104849.
- Tan X, Miu X, Wang X, et al. Geriatr Nurs. 2025;64:103374. doi:10.1016/j.gerinurse.2025.05.013.

**Índice PROFUND: derivación y validaciones**

- Bernabeu-Wittel M, Ollero-Baturone M, Moreno-Gaviño L, et al. Development of a new predictive model for polypathological patients. The PROFUND index. Eur J Intern Med. 2011;22(3):311–317. doi:10.1016/j.ejim.2010.11.012.
- Bohórquez Colombo P, Nieto Martín MD, Pascual de la Pisa B, et al. Estudio PROFUND en atención primaria. Aten Primaria. 2014;46(Supl 3):41–48. doi:10.1016/S0212-6567(14)70064-2.
- Díez-Manglano J, Cabrerizo García JL, García-Arilla Calvo E, et al. Intern Emerg Med. 2015;10(8):915–926. doi:10.1007/s11739-015-1252-2.
- Bernabeu-Wittel M, Moreno-Gaviño L, Ollero-Baturone M, et al. Validation of PROFUND prognostic index over a four-year follow-up period. Eur J Intern Med. 2016;36:20–24. doi:10.1016/j.ejim.2016.07.022.
- Martín-Escalante MD, Quirós-López R, Martos-Pérez F, et al. QJM. 2019;112(11):854–860. doi:10.1093/qjmed/hcz179.
- Martins J, Viana S, Chora I, Friões F. J Clin Med. 2026;15(11):4040. doi:10.3390/jcm15114040.

**PROFUND en insuficiencia cardíaca y programa UMIPIC**

- Méndez-Bailón M, Iguarán-Bermúdez R, Formiga-Pérez F, et al. J Clin Med. 2022;11(7):1876. doi:10.3390/jcm11071876.
- Guzmán-Carreras A, Bernabeu-Wittel M, Sánchez-Del Hoyo R, et al. Med Clin (Barc). 2026;167(1):107667. doi:10.1016/j.medcli.2026.107667.
- Méndez-Bailón M, Lorenzo-Villalba N, González-Franco Á, et al. J Clin Med. 2023;12(23):7261. doi:10.3390/jcm12237261.
- Llàcer P, Croset F, González Franco Á, et al. Intern Emerg Med. 2026;21(6):2041–2051. doi:10.1007/s11739-026-04371-5.

**Índice PALIAR**

- Bernabeu-Wittel M, Murcia-Zaragoza J, Hernández-Quiles C, et al. Development of a six-month prognostic index in patients with advanced chronic medical conditions: the PALIAR score. J Pain Symptom Manage. 2014;47(3):551–565. doi:10.1016/j.jpainsymman.2013.04.011.
- Díez-Manglano J, Gómez-Aguirre N, Velilla-Marco J, et al. Med Clin (Barc). 2019;153(5):196–201. doi:10.1016/j.medcli.2019.01.034.

**Índice PROFUNCTION y Criterios A–H de Ollero**

- Bernabeu-Wittel M, Ollero-Baturone M, et al. Functional decline over 1-year follow-up in a multicenter cohort of polypathological patients. Int J Gerontol. 2012;6(2):68–74. doi:10.1016/j.ijge.2011.09.038.
- Bernabeu-Wittel M, Barón-Franco B, Murcia-Zaragoza J, et al. Arch Gerontol Geriatr. 2011;53(3):284–291. doi:10.1016/j.archger.2010.12.006.
- Ollero Baturone M (coord.). Atención a pacientes pluripatológicos: proceso asistencial integrado. Sevilla: Consejería de Salud, Junta de Andalucía; 2018.

**Nutrición y pronóstico (VGS, MNA-SF)**

- Moretti D, Buncuga MG, Laudanno CD, et al. Medicina (B Aires). 2020;80(6):622–632. PMID 33254106.
- Rubenstein LZ, Harker JO, Salvà A, et al. J Gerontol A Biol Sci Med Sci. 2001;56(6):M366–M372. doi:10.1093/gerona/56.6.m366.
- Hu Y, Yang H, Zhou Y, et al. Nutr Metab Cardiovasc Dis. 2022;32(6):1361–1374. doi:10.1016/j.numecd.2022.03.009.
- Liu N, Lv L, Jiao J, et al. Eur Rev Med Pharmacol Sci. 2023;27(6):2297–2304. doi:10.26355/eurrev_202303_31763 (con corrección publicada en 2024).

**Comorbilidad (Charlson) y fragilidad (CFS)**

- Charlson ME, Pompei P, Ales KL, MacKenzie CR. J Chronic Dis. 1987;40(5):373–383. doi:10.1016/0021-9681(87)90171-8.
- Rockwood K, Song X, MacKnight C, et al. CMAJ. 2005;173(5):489–495. doi:10.1503/cmaj.050051.
- Lee JH, Park YS, Kim MJ, et al. Acad Emerg Med. 2022;29(11):1347–1356. doi:10.1111/acem.14493.
- Bruno RR, Wernly B, Bagshaw SM, et al. Ann Intensive Care. 2023;13(1):37. doi:10.1186/s13613-023-01132-x.
- Sebastian SA, Yehya A. Curr Probl Cardiol. 2026;51(12):103432. doi:10.1016/j.cpcardiol.2026.103432.

**Funcionalidad (Barthel, Lawton-Brody)**

- Mahoney FI, Barthel DW. Functional evaluation: the Barthel Index. Md State Med J. 1965;14:61–65. PMID 14258950.
- Lawton MP, Brody EM. Gerontologist. 1969;9(3):179–186. PMID 5349366.
- Kang Y, Fang XY, Wang D, Wang XJ. BMC Infect Dis. 2021;21(1):314. doi:10.1186/s12879-021-06006-w.

**Cognición y ánimo (Pfeiffer, MMSE/MEC, Yesavage)**

- Pfeiffer E. J Am Geriatr Soc. 1975;23(10):433–441. doi:10.1111/j.1532-5415.1975.tb00927.x.
- Folstein MF, Folstein SE, McHugh PR. J Psychiatr Res. 1975;12(3):189–198. doi:10.1016/0022-3956(75)90026-6.
- Lobo A, Saz P, Marcos G, et al. Med Clin (Barc). 1999;112(20):767–774. PMID 10422057.
- Yesavage JA, Brink TL, Rose TL, et al. J Psychiatr Res. 1982;17(1):37–49. doi:10.1016/0022-3956(82)90033-4.
- Bernabeu-Wittel M, Nieto Martín D, Moreno-Gaviño L, et al. Rev Clin Esp (Barc). 2017;217(6):320–324. doi:10.1016/j.rce.2017.03.004.
- Fang Z, Huang T, Zhang Q, et al. Front Public Health. 2025;13:1603785. doi:10.3389/fpubh.2025.1603785.
- Li H, Fong S, Koh WP. BMJ Public Health. 2026;4(3):e004404. doi:10.1136/bmjph-2025-004404.

**Social, cuidadores y piel (Gijón, Zarit, Braden)**

- García González JV, Díaz Palacios E, Salamea García A, et al. Aten Primaria. 1999;23(7):434–440. PMID 10363397.
- Gort AM, March J, Gómez X, et al. Escala de Zarit reducida en cuidados paliativos. Med Clin (Barc). 2005;124(17):651–653. doi:10.1157/13074742.
- Higginson IJ, Gao W, Jackson D, et al. J Clin Epidemiol. 2010;63(5):535–542. doi:10.1016/j.jclinepi.2009.06.014.
- Pinquart M, Sörensen S. Int Psychogeriatr. 2006;18(4):577–595. doi:10.1017/S1041610206003462.
- Bergstrom N, Braden BJ, Laguzza A, Holman V. Nurs Res. 1987;36(4):205–210. PMID 3299278.
- He W, Liu P, Chen HL. Ostomy Wound Manage. 2012;58(2):34–40. PMID 22316631.
- Wei M, Wu L, Chen Y, et al. Nurs Crit Care. 2020;25(3):165–170. doi:10.1111/nicc.12500.
- Huang C, Ma Y, Wang C, et al. Nurs Open. 2021;8(5):2194–2207. doi:10.1002/nop2.792.
