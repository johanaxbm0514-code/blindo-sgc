package com.example.blindo.data.remote

import android.os.Build

object ApiConfig {
    private val isEmulator: Boolean
        get() = (Build.BRAND.startsWith("generic") && Build.DEVICE.startsWith("generic"))
                || Build.FINGERPRINT.startsWith("generic")
                || Build.FINGERPRINT.startsWith("unknown")
                || Build.HARDWARE.contains("goldfish")
                || Build.HARDWARE.contains("ranchu")
                || Build.MODEL.contains("google_sdk")
                || Build.MODEL.contains("Emulator")
                || Build.MODEL.contains("Android SDK built for x86")
                || Build.MANUFACTURER.contains("Genymotion")
                || Build.PRODUCT.contains("sdk_gphone")
                || Build.PRODUCT.contains("emulator")
                || Build.PRODUCT.contains("simulator")

    /**
     * Detecta automáticamente si corre en Emulador (Device Manager) o en celular real por USB:
     * - Emulador: http://10.0.2.2:8000/api/
     * - Dispositivo real (con `adb reverse tcp:8000 tcp:8000`): http://127.0.0.1:8000/api/
     */
    val BASE_URL: String
        get() = if (isEmulator) {
            "http://10.0.2.2:8000/api/"
        } else {
            "http://127.0.0.1:8000/api/"
        }
}
