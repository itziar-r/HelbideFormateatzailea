package com.example.helbideformateatzailea.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.helbideformateatzailea.viewmodel.HelbideFormateatzaileViewModel
import com.example.helbideformateatzailea.viewmodel.HelbideFormateatzaileViewModel.FormatuMota

@Composable
fun HelbideFormateatzaileaScreen(viewModel: HelbideFormateatzaileViewModel, modifier: Modifier) {

    val formatua by viewModel.hautatutakoFormatua.collectAsState()
    val helbideFormateatua = viewModel.testuaFormateatu(formatua)

    Column(
        modifier = modifier.fillMaxSize()
            .padding(start = 16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Text(
            text = helbideFormateatua
        )

        Aukera(
            etiketa = "Original",
            selected = formatua == FormatuMota.ORIGINAL,
            onClick = { viewModel.formatuaAukeratu(FormatuMota.ORIGINAL) }
        )
        Aukera(
            etiketa = "Lerro bakarra",
            selected = formatua == FormatuMota.LERRO_BAKARRA,
            onClick = { viewModel.formatuaAukeratu(FormatuMota.LERRO_BAKARRA) }
        )
        Aukera(
            etiketa = "Lerro anitza",
            selected = formatua == FormatuMota.LERRO_ANITZA,
            onClick = { viewModel.formatuaAukeratu(FormatuMota.LERRO_ANITZA) }
        )
    }
}

@Composable
fun Aukera(
    etiketa: String,
    selected: Boolean,
    onClick: () -> Unit
) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        RadioButton(
            selected = selected,
            onClick = onClick
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(text = etiketa)
    }
}
