package com.pointcheck.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.pointcheck.viewmodel.ReservationViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import kotlinx.coroutines.launch

@Composable
fun BookingScreen(nav: NavController, snackbar: SnackbarHostState, vm: ReservationViewModel = viewModel()) {
    val s by vm.state.collectAsState()
    val scope = rememberCoroutineScope()
    var millis by remember { mutableStateOf("") }

    Scaffold(topBar = { TopAppBar(title = { Text("Reserva") }) }) { pad ->
        Column(Modifier.padding(pad).padding(16.dp).fillMaxWidth()) {
            OutlinedTextField(value = s.name, onValueChange = vm::setName, label = { Text("Nombre") })
            OutlinedTextField(value = millis, onValueChange = {
                millis = it; vm.setEpoch(it.toLongOrNull())
            }, label = { Text("Fecha (epoch ms)") })
            Spacer(Modifier.height(12.dp))
            Button(onClick = {
                vm.confirmAndSchedule()
                scope.launch { snackbar.showSnackbar("Notificación programada") }
            }, enabled = s.isValid, modifier = Modifier.fillMaxWidth()) {
                Text("Confirmar")
            }
        }
    }
}
