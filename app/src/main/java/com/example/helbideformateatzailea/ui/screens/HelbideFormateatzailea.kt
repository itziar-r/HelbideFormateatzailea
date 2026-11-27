package com.example.helbideformateatzailea.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.width
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.helbideformateatzailea.viewmodel.HelbideFormateatzaileViewModel

@Composable
fun HelbideFormateatzaileaScreen(viewModel: HelbideFormateatzaileViewModel, modifier: Modifier) {

    val helbideFormateatua = viewModel.helbideFormateatua.collectAsState().value
    //var helbideFormateatua by remember { mutableStateOf(helbidea)}
    var aukeratutakoa by remember { mutableStateOf("Original") }

    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Text(
            text = helbideFormateatua
        )

        Aukera(
            viewModel,
            "Original",
            aukeratutakoa == "Original",
            HelbideFormateatzaileViewModel.formatuMota.ORIGINAL
        )
        Aukera(
            viewModel,
            "Lerro bakarra",
            aukeratutakoa == "Lerro bakarra",
            HelbideFormateatzaileViewModel.formatuMota.LERRO_BAKARRA
        )
        Aukera(
            viewModel,
            "Lerro anitza",
            aukeratutakoa == "Lerro anitza",
            HelbideFormateatzaileViewModel.formatuMota.LERRO_ANITZA
        )

    }
}

@Composable
fun Aukera(
    vm : HelbideFormateatzaileViewModel,
    etiketa: String,
    selected: Boolean,
    formatuMota : HelbideFormateatzaileViewModel.formatuMota
) {
    Row {
        RadioButton(
            selected = selected,
            onClick = { vm.testuaFormateatu(formatuMota) }
        )
        Spacer (modifier = Modifier.width(8.dp))
        Text (
            text = etiketa
        )
    }
}

