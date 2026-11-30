package com.example.helbideformateatzailea.viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class HelbideFormateatzaileViewModel : ViewModel() {

    private val helbidea = "1234 Calle Falsa, Piso 5, Ciudad Ejemplo, País Ficticio, 12345"

    enum class FormatuMota {
        ORIGINAL, LERRO_BAKARRA, LERRO_ANITZA
    }

    private val _hautatutakoFormatua = MutableStateFlow(FormatuMota.ORIGINAL)
    val hautatutakoFormatua: StateFlow<FormatuMota> = _hautatutakoFormatua.asStateFlow()

    fun formatuaAukeratu(formatua: FormatuMota) {
        _hautatutakoFormatua.value = formatua
    }

    fun testuaFormateatu(formatua: FormatuMota): String =
        when (formatua) {
            FormatuMota.ORIGINAL -> helbidea
            FormatuMota.LERRO_BAKARRA -> helbidea.replace(", ", " - ")
            FormatuMota.LERRO_ANITZA -> helbidea.replace(", ", "\n")
        }
}