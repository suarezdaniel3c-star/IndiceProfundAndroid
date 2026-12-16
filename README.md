# Índice PROFUND — Aplicación Android Accesible

Calculadora clínica gratuita, de código abierto, 100% offline y diseñada con criterios de accesibilidad **WCAG 2.2 AA** y **Material Design 3** para estimar el pronóstico en pacientes pluripatológicos mediante el **Índice PROFUND**.

## Funcionalidades incluidas
- **Cálculo completo del Índice PROFUND** (9 variables dicotómicas, 0 a 30 puntos y 4 estratos de riesgo).
- **Selector de ámbito asistencial:** Alta hospitalaria (mortalidad a 12 meses) y Atención Primaria (mortalidad a 24 meses, con nota de calibración).
- **Filtro previo opcional de Pluripatología (A–H)** según criterios de Ollero-Baturone.
- **Minicalculadora integrada del Índice de Barthel** (10 actividades) vinculada automáticamente al umbral menor a 60 puntos.
- **Resumen clínico anónimo** listo para copiar al portapapeles sin almacenar datos del paciente.
- **Accesibilidad universal:** soporte para TalkBack (`LiveRegionMode.Polite`, encabezados semánticos), alto contraste en modo claro/oscuro, objetivos táctiles >= 48dp y soporte para escalado de fuente al 200%.

## Cómo compilar el APK / AAB

### Opción A — En tu computadora con Android Studio
1. Descomprime este proyecto y ábrelo desde **Android Studio → Open**.
2. Espera a que finalice la sincronización de Gradle (requiere JDK 17).
3. Para probar: pulsa **Run** (o ejecuta `./gradlew assembleDebug` si generas el wrapper).
4. Para generar el paquete firmado de Google Play: ve a **Build → Generate Signed App Bundle / APK…**.

### Opción B — En la nube sin instalar Android Studio (GitHub Actions)
1. Sube el contenido de esta carpeta a un repositorio de GitHub (rama `main`).
2. En la pestaña **Actions** de GitHub se ejecutará automáticamente el flujo `Compilar Android (Tests + APK + AAB)`.
3. Al finalizar, descarga el artefacto `IndiceProfund-debug-apk` directamente para instalarlo en tu teléfono Android.

## Referencias clínicas
- Bernabeu-Wittel M, Ollero-Baturone M, Moreno-Gaviño L, et al. *Development of a new predictive model for polypathological patients. The PROFUND index.* Eur J Intern Med. 2011;22(3):311–317.
- Ollero-Baturone M, et al. *Proceso Asistencial Integrado: Atención a Pacientes Pluripatológicos.* Consejería de Salud.
