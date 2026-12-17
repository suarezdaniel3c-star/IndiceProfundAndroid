# Política de Privacidad — HIPP (Herramienta Integral del Paciente pluripatológico)

**Aplicación:** HIPP — Herramienta Integral del Paciente pluripatológico (`io.github.suarezdaniel3c.profund`)  
**Última actualización:** Diciembre de 2026  
**Repositorio público:** https://github.com/suarezdaniel3c-star/IndiceProfundAndroid

La aplicación **HIPP (Herramienta Integral del Paciente pluripatológico)** ha sido diseñada bajo el principio de privacidad por diseño (*Privacy by Design*) y cumple con los requisitos de transparencia para aplicaciones de referencia médica:

1. **Funcionamiento 100% sin conexión (offline):** La aplicación no declara el permiso `android.permission.INTERNET` en su manifiesto (`AndroidManifest.xml`), no realiza solicitudes de red ni se conecta a servidores externos.
2. **Cero recolección y cero compartición de datos:** No recopila, almacena, transmite ni comparte datos personales de usuarios, datos clínicos de pacientes (nombres, DNI, números de historia clínica, fechas de nacimiento) ni identificadores de dispositivo. No incluye SDKs de analítica, telemetría ni publicidad.
3. **Procesamiento exclusivamente local y volátil:** Todos los cálculos clínicos (Índice PROFUND, criterios A–H, PALIAR, Charlson, Barthel, Lawton-Brody, PROFUNCTION, CFS, Pfeiffer, MMSE/MEC, Yesavage, Gijón, Zarit, MNA-SF y Braden) se procesan únicamente en la memoria volátil (RAM) del dispositivo mientras la sesión está activa y se descartan al reiniciar o cerrar la aplicación (`android:allowBackup="false"`).
4. **Copiado al portapapeles bajo acción explícita del usuario:** La función *"Copiar resumen clínico anónimo"* genera texto plano sin datos identificatorios y lo coloca en el portapapeles del sistema únicamente cuando el usuario pulsa el botón correspondiente.
5. **Aviso clínico y alcance:** Esta herramienta tiene fines exclusivamente de referencia clínica, educación y apoyo profesional. No realiza diagnósticos autónomos, no sustituye el juicio clínico individualizado ni reemplaza la toma de decisiones compartidas con el paciente y su entorno.
6. **Contacto:** Para consultas sobre privacidad, reporte de errores o auditoría de código, utiliza la sección *Issues* del repositorio oficial en GitHub.
