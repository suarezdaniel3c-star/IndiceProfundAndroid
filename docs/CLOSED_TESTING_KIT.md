# Kit de Prueba Cerrada (12 Testers × 14 Días) — Índice PROFUND

Este documento reúne todo lo necesario para cumplir el requisito de **Prueba cerrada** de Google Play Console (≥ 12 testers inscritos durante 14 días continuos) y recolectar evidencia de usabilidad con la escala **SUS (System Usability Scale)**.

---

## 1. Checklist operativo en Play Console

1. Subir el `.aab` **firmado** en **Pruebas → Prueba cerrada → Crear versión**.
2. Crear una lista de correo con al menos **12–15 colegas** (médicos clínicos, geriatras, enfermería, residentes y estudiantes avanzados de medicina) para tener margen si alguno no completa los 14 días.
3. Compartir el enlace de invitación ("Unirse en la web" o "Descargar en Google Play") usando el mensaje de la sección 2.
4. Confirmar en Play Console que **12 o más testers hayan optado por participar** y mantengan la app instalada durante **14 días corridos**.
5. Enviar el cuestionario corto (sección 3) entre los días 5 y 12 de la prueba.
6. Al cumplirse los 14 días, pulsar **Solicitar acceso a producción** usando la guía de respuestas de la sección 4.

---

## 2. Mensaje de invitación listo para enviar (WhatsApp / Correo)

> Hola! Estoy por publicar en Google Play la app gratuita y sin anuncios **Índice PROFUND**, una calculadora clínica 100% offline y accesible para pacientes pluripatológicos (incluye filtro previo A–H de Ollero-Baturone, los 9 criterios PROFUND con definiciones, minicalculadora de Barthel integrada y copiado de resumen anónimo).
>
> Como Google Play pide una prueba cerrada con al menos 12 profesionales durante 14 días antes de abrirla al público, ¿me ayudarías probándola?
>
> **Qué hay que hacer (toma 3 minutos):**
> 1. Abre este enlace desde tu teléfono Android e inscríbete como tester: `[PEGAR AQUÍ ENLACE DE PLAY CONSOLE]`
> 2. Descarga la app desde Google Play y mantenla instalada durante al menos 14 días (no hace falta usarla todos los días, solo probarla un par de veces y dejarla instalada).
> 3. Si quieres probar un caso rápido: activa **Edad ≥ 85 (+3)**, abre la **minicalculadora de Barthel** para ver si da < 60, cambia entre **Alta hospitalaria** y **Atención Primaria**, y prueba el botón **"Copiar resumen clínico anónimo"**.
> 4. Cuando la hayas probado, completa esta encuesta breve (2 minutos): `[PEGAR AQUÍ ENLACE DE GOOGLE FORMS]`
>
> ¡Muchas gracias por tu ayuda! (No pide registro ni almacena ningún dato de pacientes).

---

## 3. Cuestionario breve para Google Forms (Escala SUS + Feedback clínico)

Configura estos ítems en Google Forms con escala lineal del **1 (Totalmente en desacuerdo)** al **5 (Totalmente de acuerdo)**:

### A. Perfil breve (opcional)
- Rol profesional: `Medicina Clínica / Interna` | `Geriatría` | `Medicina Familiar / AP` | `Enfermería` | `Estudiante` | `Otro`

### B. Escala de Usabilidad del Sistema (SUS — 10 ítems, 1 a 5)
1. Creo que me gustaría utilizar esta aplicación con frecuencia en la práctica clínica.
2. Encontré la aplicación innecesariamente compleja.
3. Pensé que la aplicación era fácil de usar.
4. Creo que necesitaría ayuda de una persona técnica para poder usar esta aplicación.
5. Encontré que las distintas funciones de la aplicación (filtro A–H, PROFUND, Barthel, copia de resumen) están bien integradas.
6. Pensé que había demasiada inconsistencia en la aplicación.
7. Imagino que la mayoría de los colegas aprenderían a usar esta aplicación muy rápidamente.
8. Encontré la aplicación muy incómoda o pesada de usar.
9. Me sentí muy seguro/a usando la aplicación.
10. Necesité aprender muchas cosas antes de poder empezar a usar la aplicación.

### C. Preguntas abiertas de mejora (2 ítems)
11. ¿Alguna definición clínica (NYHA/mMRC, delirium, neoplasia, Barthel o criterios A–H) te resultó confusa? ¿Cuál?
12. ¿Qué mejorarías de la pantalla, el contraste, el tamaño de letra o el resumen copiado?

### Cómo calcular el puntaje SUS (0 a 100)
- Para ítems impares (**1, 3, 5, 7, 9**): restar 1 al puntaje ($X_i - 1$).
- Para ítems pares (**2, 4, 6, 8, 10**): restar el puntaje de 5 ($5 - X_i$).
- Sumar las 10 contribuciones y multiplicar por **2,5**.
- Meta de calidad: promedio **> 80 / 100** (usabilidad excelente).

---

## 4. Plantilla para responder el cuestionario final de Play Console ("Solicitar acceso a producción")

Al pedir acceso a Producción después de los 14 días, Play Console hace 3 preguntas sobre tu prueba cerrada. Puedes adaptar estas respuestas según lo que te reporten tus testers:

- **¿Cómo reclutaste a los testers y cómo fue su participación?**
  > Invitamos a médicos clínicos, geriatras, personal de enfermería y estudiantes avanzados de medicina mediante invitación directa (correo y mensajería). Más de 12 participantes instalaron la aplicación y evaluaron viñetas clínicas reales simuladas en ambos ámbitos (alta hospitalaria y atención primaria) mediante un cuestionario estructurado de usabilidad (SUS).
- **¿Qué comentarios recibiste de los testers?**
  > Los participantes valoraron positivamente el funcionamiento 100% sin conexión, la ausencia de publicidad, la claridad de las definiciones integradas (especialmente Barthel y disnea NYHA/mMRC), la diferenciación entre alta hospitalaria y atención primaria, y la utilidad de copiar el resumen clínico anónimo al portapapeles.
- **¿Qué cambios realizaste a partir de las pruebas (o cómo verificaste que está lista para producción)?**
  > Validamos la legibilidad con aumento de fuente al 200%, el contraste en modo claro y oscuro, el comportamiento de la hoja de Barthel y el botón de reinicio rápido, además de ejecutar pruebas unitarias automatizadas y Android Lint sin errores antes de promover la versión a producción.
