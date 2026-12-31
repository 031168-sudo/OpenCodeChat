package ru.alfanomy.opencodechat

import android.content.Context

class Prefs(context: Context) {
    private val sp = context.getSharedPreferences("opencode_chat", Context.MODE_PRIVATE)

    init {
        // Профили убраны: настройки бывшего активного профиля переходят в общие ключи.
        val legacyId = sp.getString("activeProfileId", "") ?: ""
        if (legacyId.isNotBlank()) {
            val edit = sp.edit()
            listOf(
                "providerId", "modelId", "agent", "variant",
                "lastSessionId", "lastSessionTitle", "directory", "parentDir"
            ).forEach { key ->
                val scopedKey = "${key}_$legacyId"
                sp.getString(scopedKey, null)?.let { edit.putString(key, it) }
                edit.remove(scopedKey)
            }
            val hiddenKey = "hiddenModels_$legacyId"
            sp.getStringSet(hiddenKey, null)?.let { edit.putStringSet("hiddenModels", it.toSet()) }
            edit.remove(hiddenKey).remove("activeProfileId").remove("profiles")
                .remove("profilesSynced").apply()
        }
    }

    var baseUrl: String
        get() = sp.getString("baseUrl", "") ?: ""
        set(v) = sp.edit().putString("baseUrl", v).apply()

    var tailscaleUrl: String
        get() = sp.getString("tailscaleUrl", "") ?: ""
        set(v) = sp.edit().putString("tailscaleUrl", v).apply()

    /** Корень для новых проектов. */
    var defaultRoot: String
        get() = sp.getString("defaultRoot", "") ?: ""
        set(v) = sp.edit().putString("defaultRoot", v.trim().trimEnd('/')).apply()

    var connectionMode: String
        get() = sp.getString("connectionMode", "auto") ?: "auto"
        set(v) = sp.edit().putString("connectionMode", v).apply()

    var speechUrl: String
        get() = sp.getString("speechUrl", "") ?: ""
        set(v) = sp.edit().putString("speechUrl", v).apply()

    var activeBaseUrl: String
        get() = sp.getString("activeBaseUrl", "") ?: ""
        set(v) = sp.edit().putString("activeBaseUrl", v).apply()

    var activeSpeechUrl: String
        get() = sp.getString("activeSpeechUrl", "") ?: ""
        set(v) = sp.edit().putString("activeSpeechUrl", v).apply()

    var activeKind: String
        get() = sp.getString("activeKind", "") ?: ""
        set(v) = sp.edit().putString("activeKind", v).apply()

    var user: String
        get() = sp.getString("user", "opencode") ?: ""
        set(v) = sp.edit().putString("user", v).apply()

    var password: String
        get() = sp.getString("password", "") ?: ""
        set(v) = sp.edit().putString("password", v).apply()

    var providerId: String
        get() = sp.getString("providerId", AUTO_PROVIDER_ID) ?: AUTO_PROVIDER_ID
        set(v) = sp.edit().putString("providerId", v).apply()

    var modelId: String
        get() = sp.getString("modelId", AUTO_MODEL_ID) ?: AUTO_MODEL_ID
        set(v) = sp.edit().putString("modelId", v).apply()

    /** До какого времени бесплатная модель в режиме «Авто!» считается исчерпанной. */
    var autoFreeBlockedUntil: Long
        get() = sp.getLong("autoFreeBlockedUntil", 0L)
        set(v) = sp.edit().putLong("autoFreeBlockedUntil", v).apply()

    /** Сколько раз подряд бесплатная модель упёрлась в лимит (для паузы). */
    var autoFreeStrikes: Int
        get() = sp.getInt("autoFreeStrikes", 0)
        set(v) = sp.edit().putInt("autoFreeStrikes", v).apply()

    var agent: String
        get() = sp.getString("agent", "build") ?: "build"
        set(v) = sp.edit().putString("agent", v).apply()

    var variant: String
        get() = sp.getString("variant", "") ?: ""
        set(v) = sp.edit().putString("variant", v).apply()

    var lastSessionId: String
        get() = sp.getString("lastSessionId", "") ?: ""
        set(v) = sp.edit().putString("lastSessionId", v).apply()

    var lastSessionTitle: String
        get() = sp.getString("lastSessionTitle", "") ?: ""
        set(v) = sp.edit().putString("lastSessionTitle", v).apply()

    var lastScreen: String
        get() = sp.getString("lastScreen", "") ?: ""
        set(v) = sp.edit().putString("lastScreen", v).apply()

    var contextSessionId: String
        get() = sp.getString("contextSessionId", "") ?: ""
        set(v) = sp.edit().putString("contextSessionId", v).apply()

    var contextUsed: Long
        get() = sp.getLong("contextUsed", 0L)
        set(v) = sp.edit().putLong("contextUsed", v).apply()

    /** Последний удачный список моделей (JSON) — на случай 503 от /api/model. */
    var modelsCache: String
        get() = sp.getString("modelsCache", "") ?: ""
        set(v) = sp.edit().putString("modelsCache", v).apply()

    var hiddenModels: Set<String>
        get() = sp.getStringSet("hiddenModels", emptySet()) ?: emptySet()
        set(v) = sp.edit().putStringSet("hiddenModels", v).apply()

    var themeMode: String
        get() = sp.getString("themeMode", "system") ?: "system"
        set(v) = sp.edit().putString("themeMode", v).apply()

    var fontFamily: String
        get() = sp.getString("fontFamily", "system") ?: "system"
        set(v) = sp.edit().putString("fontFamily", v).apply()

    var fontScale: Float
        get() = sp.getFloat("fontScale", 1f)
        set(v) = sp.edit().putFloat("fontScale", v).apply()

    var directory: String
        get() = sp.getString("directory", "") ?: ""
        set(v) = sp.edit().putString("directory", v).apply()

    var parentDir: String
        get() = sp.getString("parentDir", "") ?: ""
        set(v) = sp.edit().putString("parentDir", v).apply()

    fun isConfigured(): Boolean =
        (baseUrl.isNotBlank() || tailscaleUrl.isNotBlank()) && user.isNotBlank()
}
