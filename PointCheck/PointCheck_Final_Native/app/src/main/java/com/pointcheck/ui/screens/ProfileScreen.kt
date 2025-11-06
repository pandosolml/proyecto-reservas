package com.pointcheck.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil.compose.rememberAsyncImagePainter
import com.pointcheck.data.prefs.UserPreferences
import kotlinx.coroutines.flow.collectLatest

@Composable
fun ProfileScreen(snackbar: SnackbarHostState) {
    val ctx = androidx.compose.ui.platform.LocalContext.current
    val prefs = remember { UserPreferences(ctx) }
    var name by remember { mutableStateOf<String?>(null) }
    var email by remember { mutableStateOf<String?>(null) }
    var avatar by remember { mutableStateOf<String?>(null) }
    LaunchedEffect(Unit) { prefs.name.collectLatest { name = it } }
    LaunchedEffect(Unit) { prefs.email.collectLatest { email = it } }
    LaunchedEffect(Unit) { prefs.avatar.collectLatest { avatar = it } }

    Scaffold(topBar = { TopAppBar(title = { Text("Perfil") }) }) { pad ->
        Column(Modifier.padding(pad).padding(16.dp).fillMaxWidth()) {
            if (avatar != null) {
                Image(painter = rememberAsyncImagePainter(avatar), contentDescription = null, modifier = Modifier.size(96.dp), contentScale = ContentScale.Crop)
            }
            Text("Nombre: ${name ?: "-"}")
            Text("Correo: ${email ?: "-"}")
        }
    }
}
