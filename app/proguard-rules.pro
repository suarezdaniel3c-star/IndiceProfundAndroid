# Reglas ProGuard/R8 para Índice PROFUND
# No se utilizan librerías de reflexión ni serialización remota.
-keepclassmembers class * extends androidx.lifecycle.ViewModel {
    public <init>();
}
