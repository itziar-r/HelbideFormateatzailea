package com.example.helbideformateatzailea.viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class HelbideFormateatzaileViewModel : ViewModel() {

    private val _helbidea = "1234 Calle Falsa, Piso 5, Ciudad Ejemplo, País Ficticio, 12345"
    private var _helbideFormateatua = MutableStateFlow(_helbidea)

    val helbideFormateatua : StateFlow<String> = _helbideFormateatua

    enum class formatuMota {
        ORIGINAL, LERRO_BAKARRA, LERRO_ANITZA
    }

    fun testuaFormateatu (formatua : formatuMota)  {
        /*return when (formatua) {
            formatuMota.ORIGINAL -> helbidea.value
            formatuMota.LERRO_BAKARRA -> helbidea.value.replace(",","-")
            formatuMota.LERRO_ANITZA -> helbidea.value.replace(",","\n")
        }*/
        val helbidea = _helbidea
        if (formatua == formatuMota.ORIGINAL) {
            _helbideFormateatua.value = helbidea
        }
        else if (formatua == formatuMota.LERRO_BAKARRA) {
            _helbideFormateatua.value = helbidea.replace(",","-")
        }
        else {
            _helbideFormateatua.value = helbidea.replace(",","\n")
        }
    }
}