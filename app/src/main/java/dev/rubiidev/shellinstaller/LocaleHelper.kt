package dev.rubiidev.shellinstaller

import android.content.Context
import android.content.res.Configuration
import android.os.Build
import java.util.Locale

object LocaleHelper {
    private const val FORCED_LANGUAGE = "ar"

    /**
     * Returns a Context wrapper with the forced locale applied.
     * Call from Activity.attachBaseContext(newBase).
     */
    fun wrap(context: Context): Context {
        val locale = Locale(FORCED_LANGUAGE)
        Locale.setDefault(locale)

        val config = Configuration(context.resources.configuration)
        config.setLocale(locale)
        config.setLayoutDirection(locale)

        return context.createConfigurationContext(config)
    }

    /**
     * Legacy helper — kept for App.onCreate() to set the default locale early.
     */
    fun applyForcedLocale(context: Context) {
        Locale.setDefault(Locale(FORCED_LANGUAGE))
        @Suppress("DEPRECATION")
        val config = Configuration(context.resources.configuration).apply {
            setLocale(Locale(FORCED_LANGUAGE))
            setLayoutDirection(Locale(FORCED_LANGUAGE))
        }
        @Suppress("DEPRECATION")
        context.resources.updateConfiguration(config, context.resources.displayMetrics)
    }
}
