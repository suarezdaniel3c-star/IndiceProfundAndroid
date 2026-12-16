# Firma automática del AAB / APK en GitHub Actions

El workflow [android-build.yml](../.github/workflows/android-build.yml) soporta firma automática en la nube usando **GitHub Secrets**. Si los secretos no están configurados, el workflow sigue compilando correctamente los binarios sin firmar (`unsigned`).

> **Importante:** nunca subas el archivo `.jks` ni tus contraseñas al repositorio Git.

---

## 1. Generar tu clave de firma (una sola vez, en tu Mac)

En la terminal de tu Mac (requiere `keytool`, incluido con JDK o Android Studio), ejecuta fuera de la carpeta del repositorio:

```bash
keytool -genkeypair -v \
  -keystore ~/profund-upload.jks \
  -alias profund-key \
  -keyalg RSA -keysize 2048 -validity 9125
```

Guarda una copia cifrada de `~/profund-upload.jks` y anota la contraseña del almacén, el alias (`profund-key`) y la contraseña de la clave.

---

## 2. Convertir el `.jks` a Base64

```bash
base64 -i ~/profund-upload.jks | pbcopy
```

*(El contenido en Base64 queda copiado en tu portapapeles sin imprimir la clave en pantalla).*

---

## 3. Cargar los 4 Secrets en GitHub

Ve a tu repositorio en GitHub → **Settings → Secrets and variables → Actions → New repository secret** y crea estos 4 secretos:

| Nombre del Secret | Valor |
|---|---|
| `KEYSTORE_BASE64` | El texto Base64 copiado en el paso 2 |
| `KEYSTORE_PASSWORD` | Contraseña del keystore `.jks` |
| `KEY_ALIAS` | `profund-key` (el alias que elegiste en el paso 1) |
| `KEY_PASSWORD` | Contraseña de la clave (puede ser la misma del keystore) |

---

## 4. Ejecutar el workflow y descargar el `.aab` firmado

1. Ve a **Actions → Compilar Android (Tests + Lint + APK + AAB) → Run workflow**.
2. Al finalizar, en el resumen de ejecución verás indicado que los artefactos se compilaron **firmados (signed)**.
3. Descarga **IndiceProfund-release-aab** y sube el archivo `.aab` directamente a **Google Play Console → Pruebas → Prueba cerrada**.
