package com.pointcheck.viewmodel

import android.app.Application
import android.net.Uri
import android.util.Patterns
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.pointcheck.data.prefs.UserPreferences
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

data class RegisterUiState(
    val name: String = "",
    val email: String = "",
    val password: String = "",
    val confirm: String = "",
    val avatarUri: String? = null,
    val isValid: Boolean = false
)

class UserViewModel(application: Application) : AndroidViewModel(application) {
    private val prefs = UserPreferences(application.applicationContext)
    private val _state = MutableStateFlow(RegisterUiState())
    val state: StateFlow<RegisterUiState> = _state

    fun onValueChange(field: String, value: String) {
        val s = _state.value
        val n = when(field) {
            "name" -> s.copy(name = value)
            "email" -> s.copy(email = value)
            "password" -> s.copy(password = value)
            "confirm" -> s.copy(confirm = value)
            else -> s
        }
        _state.value = n.copy(isValid = validate(n))
    }
    fun setAvatar(uri: Uri) {
        val s = _state.value
        val n = s.copy(avatarUri = uri.toString())
        _state.value = n.copy(isValid = validate(n))
        viewModelScope.launch { prefs.setAvatar(uri.toString()) }
    }
    private fun validate(s: RegisterUiState) =
        s.name.isNotBlank() && Patterns.EMAIL_ADDRESS.matcher(s.email).matches() &&
        s.password.length >= 6 && s.password == s.confirm
    fun saveProfile(onDone: () -> Unit) {
        val s = _state.value; if (!s.isValid) return
        viewModelScope.launch { prefs.saveUser(s.name, s.email); onDone() }
    }
}
