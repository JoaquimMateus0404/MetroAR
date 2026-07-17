package com.cleansoft.metroar.presentation.screens.settings

import androidx.lifecycle.ViewModel
import com.cleansoft.metroar.util.logging.Logger
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

/**
 * ViewModel para Settings Screen.
 * Gerencia preferências do usuário.
 */
@HiltViewModel
class SettingsViewModel @Inject constructor(
    private val logger: Logger
) : ViewModel() {

    private val _darkThemeEnabled = MutableStateFlow(false)
    val darkThemeEnabled: StateFlow<Boolean> = _darkThemeEnabled.asStateFlow()

    init {
        logger.info("SettingsViewModel", "Inicializado")
    }

    /**
     * Toggle entre tema claro e escuro.
     */
    fun toggleDarkTheme() {
        _darkThemeEnabled.value = !_darkThemeEnabled.value
        logger.debug(
            "SettingsViewModel",
            "Tema escuro: ${_darkThemeEnabled.value}"
        )
    }
}
