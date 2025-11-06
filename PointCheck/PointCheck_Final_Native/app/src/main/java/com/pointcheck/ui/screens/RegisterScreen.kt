package com.pointcheck.ui.screens

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.pointcheck.viewmodel.UserViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.rememberAsyncImagePainter
import kotlinx.coroutines.launch
import com.pointcheck.navigation.Screen

@Composable
fun RegisterScreen(nav: NavController, snackbar: SnackbarHostState, vm: UserViewModel = viewModel()) {
    val s by vm.state.collectAsState()
    val scope = rememberCoroutineScope()
    val picker = rememberLauncherForActivityResult(ActivityResultContracts.PickVisualMedia()) { uri ->
        if (uri != null) vm.setAvatar(uri)
    }
    Scaffold(topBar = { TopAppBar(title = { Text("Registro") }) }) { pad ->
        Column(Modifier.padding(pad).padding(16.dp).fillMaxWidth()) {
            OutlinedTextField(value = s.name, onValueChange = { vm.onValueChange("name", it) }, label = { Text("Nombre") })
            OutlinedTextField(value = s.email, onValueChange = { vm.onValueChange("email", it) }, label = { Text("Correo") })
            OutlinedTextField(value = s.password, onValueChange = { vm.onValueChange("password", it) }, label = { Text("Contraseña") })
            OutlinedTextField(value = s.confirm, onValueChange = { vm.onValueChange("confirm", it) }, label = { Text("Confirmar contraseña") })
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Button(onClick = { picker.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)) }) { Text("Elegir foto") }
                if (s.avatarUri != null) {
                    Image(painter = rememberAsyncImagePainter(s.avatarUri), contentDescription = null, modifier = Modifier.size(56.dp), contentScale = ContentScale.Crop)
                }
            }
            Spacer(Modifier.height(12.dp))
            Button(onClick = {
                vm.saveProfile {
                    scope.launch { snackbar.showSnackbar("Registro guardado") }
                    nav.navigate(Screen.Login.route)
                }
            }, enabled = s.isValid, modifier = Modifier.fillMaxWidth()) { Text("Registrar") }
        }
    }
}
