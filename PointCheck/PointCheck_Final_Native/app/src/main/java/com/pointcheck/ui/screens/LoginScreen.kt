package com.pointcheck.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.pointcheck.navigation.Screen
import com.pointcheck.viewmodel.LoginViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import kotlinx.coroutines.launch

@Composable
fun LoginScreen(nav: NavController, snackbar: SnackbarHostState, vm: LoginViewModel = viewModel()) {
    val s by vm.uiState.collectAsState()
    val scope = rememberCoroutineScope()
    Scaffold(topBar = { TopAppBar(title = { Text("Iniciar sesión") }) }) { pad ->
        Column(Modifier.padding(pad).padding(16.dp).fillMaxWidth()) {
            OutlinedTextField(value = s.email, onValueChange = { vm.onValueChange("email", it) }, label = { Text("Correo") })
            OutlinedTextField(value = s.password, onValueChange = { vm.onValueChange("password", it) }, label = { Text("Contraseña") })
            Spacer(Modifier.height(12.dp))
            Button(onClick = {
                scope.launch { snackbar.showSnackbar("Sesión iniciada") }
                nav.navigate(Screen.Profile.route)
            }, enabled = s.isValid, modifier = Modifier.fillMaxWidth()) { Text("Entrar") }
            TextButton(onClick = { nav.navigate(Screen.Register.route) }) { Text("Crear cuenta") }
        }
    }
}
