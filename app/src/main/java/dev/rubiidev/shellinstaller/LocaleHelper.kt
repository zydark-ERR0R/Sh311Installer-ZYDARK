package dev.rubiidev.shellinstaller

import android.content.Context
import android.content.res.Configuration
import android.os.Build
import java.util.Locale

/**
 * Forces the app to use Arabic regardless of the device language.
 * Call from App.onCreate() so it applies to all activities.
 */
object LocaleHelper {
    private const val FORCED_LANGUAGE = "ar"

    fun applyForcedLocale(context: Context) {
        val locale = Locale(FORCED_LANGUAGE)
        Locale.setDefault(locale)

        val config = Configuration(context.resources.configuration)
        config.setLocale(locale)
        config.setLayoutDirection(locale)

        @Suppress("DEPRECATION")
        context.resources.updateConfiguration(config, context.resources.displayMetrics)
    }
}
