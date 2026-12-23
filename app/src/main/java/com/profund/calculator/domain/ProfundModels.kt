package com.profund.calculator.domain

enum class CareSetting(
    val shortLabel: String,
    val fullLabel: String,
    val horizonLabel: String,
    val clinicalFocus: String
) {
    HOSPITAL_ADMISSION(
        shortLabel = "Ingreso",
        fullLabel = "Ingreso a internación",
        horizonLabel = "Mortalidad estimada a 12 meses (referencia hospitalaria)",
        clinicalFocus = "Priorizar: Criterios A–H, PROFUND (Barthel basal 2 semanas previas), Pfeiffer, MNA-SF, Gijón y Braden."
    ),
    INPATIENT(
        shortLabel = "Internado",
        fullLabel = "Paciente internado",
        horizonLabel = "Mortalidad estimada a 12 meses (referencia hospitalaria)",
        clinicalFocus = "Priorizar: Delirium, Braden (UPP), MNA-SF/VGS, PALIAR (si crónico no oncológico avanzado) y PROFUNCTION."
    ),
    HOSPITAL_DISCHARGE(
        shortLabel = "Alta",
        fullLabel = "Alta hospitalaria",
        horizonLabel = "Mortalidad estimada a 12 meses (alta hospitalaria)",
        clinicalFocus = "Priorizar: PROFUND al alta, PROFUNCTION (deterioro funcional a 12 m), Lawton y Brody, Gijón y Zarit."
    ),
    PRIMARY_CARE(
        shortLabel = "Ambulatorio",
        fullLabel = "Ambulatorio / Atención Primaria",
        horizonLabel = "Mortalidad estimada a 24 meses (Atención Primaria)",
        clinicalFocus = "Priorizar: PROFUND (con nota de calibración), Charlson, Lawton y Brody, CFS, Pfeiffer, Yesavage y Zarit."
    )
}

enum class RiskLevel(
    val label: String,
    val scoreRangeLabel: String,
    val hospitalOneYearMortality: String,
    /** Mortalidad observada; el estudio agrupa ≥ 7 pts en un solo estrato (doi:10.1016/S0212-6567(14)70064-2). */
    val primaryCareTwoYearMortality: String,
    val clinicalGuidance: String
) {
    LOW(
        label = "Riesgo bajo",
        scoreRangeLabel = "0–2 pts",
        hospitalOneYearMortality = "12,1% – 14,6%",
        primaryCareTwoYearMortality = "16,7%",
        clinicalGuidance = "Seguimiento habitual, optimización de enfermedades crónicas y prevención del deterioro funcional."
    ),
    LOW_INTERMEDIATE(
        label = "Riesgo bajo–intermedio",
        scoreRangeLabel = "3–6 pts",
        hospitalOneYearMortality = "21,5% – 31,5%",
        primaryCareTwoYearMortality = "19,5%",
        clinicalGuidance = "Reforzar plan de cuidados compartidos, conciliación terapéutica y monitoreo de reingresos."
    ),
    INTERMEDIATE_HIGH(
        label = "Riesgo intermedio–alto",
        scoreRangeLabel = "7–10 pts",
        hospitalOneYearMortality = "45,0% – 50,0%",
        primaryCareTwoYearMortality = "36% en el grupo de ≥ 7 pts",
        clinicalGuidance = "Priorizar valoración geriátrica/integral, soporte al cuidador y revisión de objetivos terapéuticos."
    ),
    HIGH(
        label = "Riesgo alto",
        scoreRangeLabel = "11–30 pts",
        hospitalOneYearMortality = "61,3% – 68,0%",
        primaryCareTwoYearMortality = "36% en el grupo de ≥ 7 pts",
        clinicalGuidance = "Considerar enfoque paliativo, planificación anticipada de cuidados y desprescripción razonada."
    )
}

enum class ProfundCriterion(
    val title: String,
    val dimension: String,
    val points: Int,
    val clinicalDefinition: String
) {
    AGE_85_OR_OLDER(
        title = "Edad de 85 años o más",
        dimension = "Demográfica",
        points = 3,
        clinicalDefinition = "Paciente con 85 o más años cumplidos al momento de la evaluación."
    ),
    ACTIVE_NEOPLASIA(
        title = "Neoplasia activa",
        dimension = "Clínica",
        points = 6,
        clinicalDefinition = "Neoplasia sólida o hematológica activa sin intención curativa (enfermedad metastásica, irresecable o con tratamiento paliativo/sintomático)."
    ),
    DEMENTIA(
        title = "Demencia",
        dimension = "Clínica",
        points = 3,
        clinicalDefinition = "Diagnóstico clínico establecido de demencia (Alzheimer, vascular, cuerpos de Lewy u otras) con repercusión funcional previa al episodio agudo."
    ),
    SEVERE_DYSPNEA(
        title = "Disnea NYHA III–IV y/o mMRC 3–4",
        dimension = "Clínica",
        points = 3,
        clinicalDefinition = "NYHA III: disnea ante esfuerzos menores a los habituales. NYHA IV: disnea en reposo. mMRC 3: obliga a detenerse tras caminar ~100 metros o pocos minutos en llano. mMRC 4: impide salir de casa o aparece al vestirse."
    ),
    DELIRIUM_LAST_ADMISSION(
        title = "Delirium en el último ingreso",
        dimension = "Clínica",
        points = 3,
        clinicalDefinition = "Episodio de síndrome confusional agudo (criterios DSM o escala CAM positiva) documentado durante la internación actual o la más reciente."
    ),
    HEMOGLOBIN_UNDER_10(
        title = "Hemoglobina menor a 10 g/dL",
        dimension = "Analítica",
        points = 3,
        clinicalDefinition = "Valor de hemoglobina basal o al alta inferior a 10,0 g/dL en el laboratorio más reciente representativo del estado del paciente."
    ),
    BARTHEL_UNDER_60(
        title = "Índice de Barthel basal menor a 60",
        dimension = "Funcional",
        points = 4,
        clinicalDefinition = "Dependencia funcional basal moderada-severa o total (puntaje de 0 a 55 sobre 100) evaluada idealmente 2 semanas antes del cuadro agudo o en situación clínica estable. Puedes calcularlo desde el botón integrado."
    ),
    NO_CAREGIVER_OR_NON_SPOUSE(
        title = "Sin cuidador o cuidador distinto al cónyuge",
        dimension = "Sociofamiliar",
        points = 2,
        clinicalDefinition = "El paciente carece de cuidador principal identificado o el cuidador principal no es su cónyuge/pareja (por ejemplo: hijos, otros familiares, cuidador contratado o residencia)."
    ),
    FOUR_OR_MORE_ADMISSIONS(
        title = "4 o más ingresos en los últimos 12 meses",
        dimension = "Asistencial",
        points = 3,
        clinicalDefinition = "Cuatro o más hospitalizaciones no programadas (excluyendo visitas breves sin internación) durante el año previo a la valoración."
    )
}

data class ProfundResult(
    val totalScore: Int,
    val riskLevel: RiskLevel,
    val setting: CareSetting,
    val selectedCriteria: Set<ProfundCriterion>,
    val computedBarthelScore: Int? = null,
    val pluripathologyAssessment: PluripathologyAssessment? = null
) {
    val estimatedMortality: String
        get() = when (setting) {
            CareSetting.PRIMARY_CARE -> riskLevel.primaryCareTwoYearMortality
            CareSetting.HOSPITAL_ADMISSION,
            CareSetting.INPATIENT,
            CareSetting.HOSPITAL_DISCHARGE -> riskLevel.hospitalOneYearMortality
        }

    val isHighRiskAlert: Boolean
        get() = totalScore >= 7
}

data class ClinicalReference(
    val title: String,
    val citation: String
)

data class OutcomeEvidenceItem(
    val scaleOrDomain: String,
    val studyTypeBadge: String,
    val outcome: String,
    val metricsSummary: String,
    val citation: String
)

object ProfundEvidence {
    /** Última comprobación de citas y cifras contra PubMed. */
    const val LAST_REVIEWED = "diciembre de 2026"

    val outcomeStudies = listOf(
        OutcomeEvidenceItem(
            scaleOrDomain = "Valoración Geriátrica Integral (VGI / Cuidado Multidimensional)",
            studyTypeBadge = "Revisión Cochrane (29 ECA, N=13.766) y metaanálisis de ECA 2024–2025",
            outcome = "Supervivencia en domicilio, institucionalización y mortalidad",
            metricsSummary = "Cochrane 2017: más probabilidad de seguir vivo y en domicilio a 3–12 meses (RR 1,06; IC 95%: 1,01–1,10), menos ingresos en residencia (RR 0,80; 0,72–0,89) y mortalidad sin diferencias (RR 1,00; 0,93–1,07). En mayores con fragilidad hospitalizados (18 ECA, 2024): mortalidad RR 0,85 (0,73–0,99). En ingresos urgentes (23 ECA, N=9.477, 2025): sin reducción global de mortalidad; reingresos a 6 meses RR 0,49 (0,36–0,68).",
            citation = "Ellis G, et al. 2017 (doi:10.1002/14651858.CD006211.pub3); Xu Y, et al. 2024 (doi:10.1016/j.ijnurstu.2024.104849); Tan X, et al. 2025 (doi:10.1016/j.gerinurse.2025.05.013)."
        ),
        OutcomeEvidenceItem(
            scaleOrDomain = "Índice PROFUND (Bernabeu-Wittel et al.)",
            studyTypeBadge = "Cohorte de derivación/validación (33 hospitales, N=1.632) y validaciones externas 2014–2026",
            outcome = "Mortalidad a 30 y 90 días, 1, 2 y 4 años en pluripatológicos",
            metricsSummary = "12 meses: AUC 0,77 (derivación) y 0,70 (validación) vs Charlson 0,59. Tras el alta: AUC 0,74 a 30 días y 0,73 a 90 días. 4 años: AUC 0,71 (IC 95%: 0,67–0,77). Atención Primaria a 2 años (N=446): AUC 0,62; mortalidad observada 16,7% (0–2 pts), 19,5% (3–6) y 36% (≥ 7). Rinde peor en Geriatría (C 0,55) que en Medicina Interna (C 0,73). Cohorte 2026: AUC 0,76 en hospitalizados y 0,71 en ambulatorios, con sobreestimación del riesgo absoluto, sobre todo en ambulatorios.",
            citation = "Bernabeu-Wittel M, et al. 2011 (doi:10.1016/j.ejim.2010.11.012) y 2016 (doi:10.1016/j.ejim.2016.07.022); Bohórquez Colombo P, et al. 2014 (doi:10.1016/S0212-6567(14)70064-2); Díez-Manglano J, et al. 2015 (doi:10.1007/s11739-015-1252-2); Martín-Escalante MD, et al. 2019 (doi:10.1093/qjmed/hcz179); Martins J, et al. 2026 (doi:10.3390/jcm15114040)."
        ),
        OutcomeEvidenceItem(
            scaleOrDomain = "Índice PROFUND en insuficiencia cardíaca aguda",
            studyTypeBadge = "Registros multicéntricos RICA (N=5.424) y PROFUND-IC (N=880)",
            outcome = "Mortalidad a 1 año y respuesta al tratamiento",
            metricsSummary = "RICA: PROFUND > 11 se asocia a mayor mortalidad a 1 año (HR 1,84; IC 95%: 1,41–2,40). PROFUND-IC 2026: con PROFUND 3–6, los iSGLT2 se asociaron a menos reingresos (25,5% vs 38,3%), sin significación tras emparejar por propensión (p=0,065).",
            citation = "Méndez-Bailón M, et al. 2022 (doi:10.3390/jcm11071876); Guzmán-Carreras A, et al. 2026 (doi:10.1016/j.medcli.2026.107667)."
        ),
        OutcomeEvidenceItem(
            scaleOrDomain = "Cálculo Conjunto PROFUND + Valoración Nutricional (VGS / MNA-SF)",
            studyTypeBadge = "Cohorte prospectiva unicéntrica (N=111) y metaanálisis",
            outcome = "Discriminación pronóstica de mortalidad a 12 meses",
            metricsSummary = "PROFUND solo AUC 0,747 y VGS sola AUC 0,733; combinados AUC 0,788 (IC 95%: 0,703–0,872; p=0,048). El estudio usó VGS, no MNA-SF. MNA-SF baja y mortalidad: HR 1,94 (1,40–2,70) en insuficiencia cardíaca y OR 3,61 (1,70–7,70) tras fractura de cadera.",
            citation = "Moretti D, et al. Medicina (B Aires) 2020;80(6):622–632 (PMID 33254106); Hu Y, et al. 2022 (doi:10.1016/j.numecd.2022.03.009); Liu N, et al. 2023 (doi:10.26355/eurrev_202303_31763)."
        ),
        OutcomeEvidenceItem(
            scaleOrDomain = "Categorías de Ollero A–H y Programa UMIPIC (registro RICA)",
            studyTypeBadge = "Cohorte multicéntrica PROFUND y cohortes comparativas SEMI",
            outcome = "Perfil de pluripatología; reingresos y mortalidad a 1 año en insuficiencia cardíaca",
            metricsSummary = "Categorías más frecuentes en hospital (N=1.632): cardíaca 77,5%, pulmonar 45,6%, neurológica 38,2% y renal 32,2%. UMIPIC frente a seguimiento convencional a 1 año, en síndrome cardiorrenal: reingresos por IC 20% vs 32% (HR 0,48; IC 95%: 0,40–0,57) y mortalidad 24% vs 36% (HR 0,64; 0,54–0,75). El beneficio se mantiene en ≥ 90 años (mortalidad HR 0,60; 0,50–0,73). Estudios no aleatorizados.",
            citation = "Bernabeu-Wittel M, et al. 2011 (doi:10.1016/j.archger.2010.12.006); Méndez-Bailón M, et al. 2023 (doi:10.3390/jcm12237261); Llàcer P, et al. 2026 (doi:10.1007/s11739-026-04371-5)."
        ),
        OutcomeEvidenceItem(
            scaleOrDomain = "Índice PALIAR",
            studyTypeBadge = "Cohorte Prospectiva Multicéntrica (41 hospitales, N=1.778) y comparación externa (N=213)",
            outcome = "Mortalidad a 6 meses en crónicos no oncológicos avanzados",
            metricsSummary = "Estudio original: mortalidad a 6 meses 37,6% (derivación) y 37,7% (validación); AUC 0,69 (IC 95%: 0,66–0,72). Comparación externa con PROFUND: AUC 0,734 (0,665–0,803) a 6 meses, superior a PROFUND; sin diferencias a 12 meses.",
            citation = "Bernabeu-Wittel M, et al. 2014 (doi:10.1016/j.jpainsymman.2013.04.011); Díez-Manglano J, et al. 2019 (doi:10.1016/j.medcli.2019.01.034)."
        ),
        OutcomeEvidenceItem(
            scaleOrDomain = "Índice PROFUNCTION (y versión simplificada 0–7)",
            studyTypeBadge = "Cohorte Prospectiva Multicéntrica en Pluripatológicos (36 hospitales)",
            outcome = "Deterioro funcional (pérdida ≥ 20 pts en Barthel) a 12 meses",
            metricsSummary = "Versión simplificada 0–7: riesgo de pérdida funcional de ~21–24% en el grupo más bajo a ~38–46% en el más alto. Discriminación limitada (AUC 0,56–0,59): úsese como orientación, no como predicción individual.",
            citation = "Bernabeu-Wittel M, et al. Int J Gerontol. 2012;6(2):68–74 (doi:10.1016/j.ijge.2011.09.038)."
        ),
        OutcomeEvidenceItem(
            scaleOrDomain = "Índice de Charlson (ajustado por edad)",
            studyTypeBadge = "Cohorte original y comparaciones con PROFUND",
            outcome = "Mortalidad a 1 año y a 10 años por comorbilidad",
            metricsSummary = "Cohorte original (N=559): mortalidad a 1 año de 12% con 0 puntos, 26% con 1–2, 52% con 3–4 y 85% con ≥ 5. En pluripatológicos discrimina peor que PROFUND: AUC 0,59 en hospital y 0,51 en Atención Primaria.",
            citation = "Charlson ME, et al. 1987 (doi:10.1016/0021-9681(87)90171-8); Bernabeu-Wittel M, et al. 2011 (doi:10.1016/j.ejim.2010.11.012); Bohórquez Colombo P, et al. 2014 (doi:10.1016/S0212-6567(14)70064-2)."
        ),
        OutcomeEvidenceItem(
            scaleOrDomain = "Escala Clínica de Fragilidad (CFS 1–9) y Barthel / Lawton-Brody",
            studyTypeBadge = "Metaanálisis (datos individuales en UCI, urgencias e IC) y cohorte hospitalaria",
            outcome = "Mortalidad en UCI, hospitalaria y a largo plazo",
            metricsSummary = "CFS ≥ 5 en UCI, ≥ 65 años: HR 1,34 (IC 95%: 1,25–1,44) ajustado por SOFA. En urgencias: OR diagnóstica 2,73 (1,87–3,98) para mortalidad hospitalaria. En IC (2026): mayor CFS, HR 2,39 (1,72–3,32). Barthel < 60 al ingreso por neumonía: OR ajustada 3,74 (2,37–5,91) de muerte hospitalaria.",
            citation = "Bruno RR, et al. 2023 (doi:10.1186/s13613-023-01132-x); Lee JH, et al. 2022 (doi:10.1111/acem.14493); Sebastian SA, et al. 2026 (doi:10.1016/j.cpcardiol.2026.103432); Kang Y, et al. 2021 (doi:10.1186/s12879-021-06006-w)."
        ),
        OutcomeEvidenceItem(
            scaleOrDomain = "Pfeiffer (SPMSQ), Mini-Mental (MMSE/MEC) y Yesavage (GDS-15)",
            studyTypeBadge = "Estudios de validación, cohorte poblacional y metaanálisis",
            outcome = "Cribado cognitivo y mortalidad asociada a depresión",
            metricsSummary = "Pfeiffer alterado en 39% de los pluripatológicos evaluados (N=1.434). MEC-30 (corte 23/24): sensibilidad 89,8% y especificidad 75,1%. GDS-15 ≥ 5: mortalidad global HR 1,20 (IC 95%: 1,11–1,30) en 16.782 mayores (2026). Depresión en mayores con hipertensión: HR 1,32 (1,23–1,41) en 13 estudios (2025).",
            citation = "Bernabeu-Wittel M, et al. 2017 (doi:10.1016/j.rce.2017.03.004); Lobo A, et al. 1999 (PMID 10422057); Li H, et al. 2026 (doi:10.1136/bmjph-2025-004404); Fang Z, et al. 2025 (doi:10.3389/fpubh.2025.1603785)."
        ),
        OutcomeEvidenceItem(
            scaleOrDomain = "Escala de Gijón, Zarit Reducida y Escala de Braden",
            studyTypeBadge = "Estudios de validación y metaanálisis",
            outcome = "Riesgo social, sobrecarga del cuidador y úlceras por presión (UPP)",
            metricsSummary = "Gijón: fiabilidad entre observadores 0,957 y validez aceptable para detectar riesgo social (N=1.062). Zarit de 7 ítems: AUC 0,98 frente a la escala completa. En demencia, solo las intervenciones multicomponente redujeron la institucionalización. Braden: AUC 0,82 (IC 95%: 0,79–0,85) en adultos; en UCI sensibilidad 0,89 y especificidad 0,28; en cirugía 0,42 y 0,84.",
            citation = "García González JV, et al. 1999 (PMID 10363397); Higginson IJ, et al. 2010 (doi:10.1016/j.jclinepi.2009.06.014); Pinquart M, Sörensen S. 2006 (doi:10.1017/S1041610206003462); Huang C, et al. 2021 (doi:10.1002/nop2.792); Wei M, et al. 2020 (doi:10.1111/nicc.12500); He W, et al. 2012 (PMID 22316631)."
        )
    )

    val references = listOf(
        ClinicalReference(
            title = "Valoración Geriátrica Integral (VGI)",
            citation = listOf(
                "Ellis G, Gardner M, Tsiachristas A, et al. Comprehensive geriatric assessment for older adults admitted to hospital. Cochrane Database Syst Rev. 2017;(9):CD006211. doi:10.1002/14651858.CD006211.pub3.",
                "Xu Y, Ji T, Li X, et al. Int J Nurs Stud. 2024;159:104849. doi:10.1016/j.ijnurstu.2024.104849.",
                "Tan X, Miu X, Wang X, et al. Geriatr Nurs. 2025;64:103374. doi:10.1016/j.gerinurse.2025.05.013."
            ).joinToString("\n\n")
        ),
        ClinicalReference(
            title = "Índice PROFUND: derivación y validaciones",
            citation = listOf(
                "Bernabeu-Wittel M, Ollero-Baturone M, Moreno-Gaviño L, et al. Development of a new predictive model for polypathological patients. The PROFUND index. Eur J Intern Med. 2011;22(3):311–317. doi:10.1016/j.ejim.2010.11.012.",
                "Bohórquez Colombo P, Nieto Martín MD, Pascual de la Pisa B, et al. Estudio PROFUND en atención primaria. Aten Primaria. 2014;46(Supl 3):41–48. doi:10.1016/S0212-6567(14)70064-2.",
                "Díez-Manglano J, Cabrerizo García JL, García-Arilla Calvo E, et al. Intern Emerg Med. 2015;10(8):915–926. doi:10.1007/s11739-015-1252-2.",
                "Bernabeu-Wittel M, Moreno-Gaviño L, Ollero-Baturone M, et al. Validation of PROFUND prognostic index over a four-year follow-up period. Eur J Intern Med. 2016;36:20–24. doi:10.1016/j.ejim.2016.07.022.",
                "Martín-Escalante MD, Quirós-López R, Martos-Pérez F, et al. QJM. 2019;112(11):854–860. doi:10.1093/qjmed/hcz179.",
                "Martins J, Viana S, Chora I, Friões F. J Clin Med. 2026;15(11):4040. doi:10.3390/jcm15114040."
            ).joinToString("\n\n")
        ),
        ClinicalReference(
            title = "PROFUND en insuficiencia cardíaca y programa UMIPIC",
            citation = listOf(
                "Méndez-Bailón M, Iguarán-Bermúdez R, Formiga-Pérez F, et al. J Clin Med. 2022;11(7):1876. doi:10.3390/jcm11071876.",
                "Guzmán-Carreras A, Bernabeu-Wittel M, Sánchez-Del Hoyo R, et al. Med Clin (Barc). 2026;167(1):107667. doi:10.1016/j.medcli.2026.107667.",
                "Méndez-Bailón M, Lorenzo-Villalba N, González-Franco Á, et al. J Clin Med. 2023;12(23):7261. doi:10.3390/jcm12237261.",
                "Llàcer P, Croset F, González Franco Á, et al. Intern Emerg Med. 2026;21(6):2041–2051. doi:10.1007/s11739-026-04371-5."
            ).joinToString("\n\n")
        ),
        ClinicalReference(
            title = "Índice PALIAR",
            citation = listOf(
                "Bernabeu-Wittel M, Murcia-Zaragoza J, Hernández-Quiles C, et al. Development of a six-month prognostic index in patients with advanced chronic medical conditions: the PALIAR score. J Pain Symptom Manage. 2014;47(3):551–565. doi:10.1016/j.jpainsymman.2013.04.011.",
                "Díez-Manglano J, Gómez-Aguirre N, Velilla-Marco J, et al. Med Clin (Barc). 2019;153(5):196–201. doi:10.1016/j.medcli.2019.01.034."
            ).joinToString("\n\n")
        ),
        ClinicalReference(
            title = "Índice PROFUNCTION y Criterios A–H de Ollero",
            citation = listOf(
                "Bernabeu-Wittel M, Ollero-Baturone M, et al. Functional decline over 1-year follow-up in a multicenter cohort of polypathological patients. Int J Gerontol. 2012;6(2):68–74. doi:10.1016/j.ijge.2011.09.038.",
                "Bernabeu-Wittel M, Barón-Franco B, Murcia-Zaragoza J, et al. Arch Gerontol Geriatr. 2011;53(3):284–291. doi:10.1016/j.archger.2010.12.006.",
                "Ollero Baturone M (coord.). Atención a pacientes pluripatológicos: proceso asistencial integrado. Sevilla: Consejería de Salud, Junta de Andalucía; 2018."
            ).joinToString("\n\n")
        ),
        ClinicalReference(
            title = "Nutrición y pronóstico (VGS, MNA-SF)",
            citation = listOf(
                "Moretti D, Buncuga MG, Laudanno CD, et al. Medicina (B Aires). 2020;80(6):622–632. PMID 33254106.",
                "Rubenstein LZ, Harker JO, Salvà A, et al. J Gerontol A Biol Sci Med Sci. 2001;56(6):M366–M372. doi:10.1093/gerona/56.6.m366.",
                "Hu Y, Yang H, Zhou Y, et al. Nutr Metab Cardiovasc Dis. 2022;32(6):1361–1374. doi:10.1016/j.numecd.2022.03.009.",
                "Liu N, Lv L, Jiao J, et al. Eur Rev Med Pharmacol Sci. 2023;27(6):2297–2304. doi:10.26355/eurrev_202303_31763 (con corrección publicada en 2024)."
            ).joinToString("\n\n")
        ),
        ClinicalReference(
            title = "Comorbilidad (Charlson) y fragilidad (CFS)",
            citation = listOf(
                "Charlson ME, Pompei P, Ales KL, MacKenzie CR. J Chronic Dis. 1987;40(5):373–383. doi:10.1016/0021-9681(87)90171-8.",
                "Rockwood K, Song X, MacKnight C, et al. CMAJ. 2005;173(5):489–495. doi:10.1503/cmaj.050051.",
                "Lee JH, Park YS, Kim MJ, et al. Acad Emerg Med. 2022;29(11):1347–1356. doi:10.1111/acem.14493.",
                "Bruno RR, Wernly B, Bagshaw SM, et al. Ann Intensive Care. 2023;13(1):37. doi:10.1186/s13613-023-01132-x.",
                "Sebastian SA, Yehya A. Curr Probl Cardiol. 2026;51(12):103432. doi:10.1016/j.cpcardiol.2026.103432."
            ).joinToString("\n\n")
        ),
        ClinicalReference(
            title = "Funcionalidad (Barthel, Lawton-Brody)",
            citation = listOf(
                "Mahoney FI, Barthel DW. Functional evaluation: the Barthel Index. Md State Med J. 1965;14:61–65. PMID 14258950.",
                "Lawton MP, Brody EM. Gerontologist. 1969;9(3):179–186. PMID 5349366.",
                "Kang Y, Fang XY, Wang D, Wang XJ. BMC Infect Dis. 2021;21(1):314. doi:10.1186/s12879-021-06006-w."
            ).joinToString("\n\n")
        ),
        ClinicalReference(
            title = "Cognición y ánimo (Pfeiffer, MMSE/MEC, Yesavage)",
            citation = listOf(
                "Pfeiffer E. J Am Geriatr Soc. 1975;23(10):433–441. doi:10.1111/j.1532-5415.1975.tb00927.x.",
                "Folstein MF, Folstein SE, McHugh PR. J Psychiatr Res. 1975;12(3):189–198. doi:10.1016/0022-3956(75)90026-6.",
                "Lobo A, Saz P, Marcos G, et al. Med Clin (Barc). 1999;112(20):767–774. PMID 10422057.",
                "Yesavage JA, Brink TL, Rose TL, et al. J Psychiatr Res. 1982;17(1):37–49. doi:10.1016/0022-3956(82)90033-4.",
                "Bernabeu-Wittel M, Nieto Martín D, Moreno-Gaviño L, et al. Rev Clin Esp (Barc). 2017;217(6):320–324. doi:10.1016/j.rce.2017.03.004.",
                "Fang Z, Huang T, Zhang Q, et al. Front Public Health. 2025;13:1603785. doi:10.3389/fpubh.2025.1603785.",
                "Li H, Fong S, Koh WP. BMJ Public Health. 2026;4(3):e004404. doi:10.1136/bmjph-2025-004404."
            ).joinToString("\n\n")
        ),
        ClinicalReference(
            title = "Social, cuidadores y piel (Gijón, Zarit, Braden)",
            citation = listOf(
                "García González JV, Díaz Palacios E, Salamea García A, et al. Aten Primaria. 1999;23(7):434–440. PMID 10363397.",
                "Gort AM, March J, Gómez X, et al. Escala de Zarit reducida en cuidados paliativos. Med Clin (Barc). 2005;124(17):651–653. doi:10.1157/13074742.",
                "Higginson IJ, Gao W, Jackson D, et al. J Clin Epidemiol. 2010;63(5):535–542. doi:10.1016/j.jclinepi.2009.06.014.",
                "Pinquart M, Sörensen S. Int Psychogeriatr. 2006;18(4):577–595. doi:10.1017/S1041610206003462.",
                "Bergstrom N, Braden BJ, Laguzza A, Holman V. Nurs Res. 1987;36(4):205–210. PMID 3299278.",
                "He W, Liu P, Chen HL. Ostomy Wound Manage. 2012;58(2):34–40. PMID 22316631.",
                "Wei M, Wu L, Chen Y, et al. Nurs Crit Care. 2020;25(3):165–170. doi:10.1111/nicc.12500.",
                "Huang C, Ma Y, Wang C, et al. Nurs Open. 2021;8(5):2194–2207. doi:10.1002/nop2.792."
            ).joinToString("\n\n")
        )
    )
}
