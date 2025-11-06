package com.pointcheck.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import com.pointcheck.notifications.ReminderScheduler
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

data class BookingUiState(
    val name: String = "",
    val epochMillis: Long? = null,
    val isValid: Boolean = false
)

class ReservationViewModel(application: Application) : AndroidViewModel(application) {
    private val _state = MutableStateFlow(BookingUiState())
    val state: StateFlow<BookingUiState> = _state
    private val scheduler = ReminderScheduler(application.applicationContext)

    fun setName(value: String) {
        val s = _state.value
        val n = s.copy(name = value); _state.value = n.copy(isValid = validate(n))
    }
    fun setEpoch(value: Long?) {
        val s = _state.value
        val n = s.copy(epochMillis = value); _state.value = n.copy(isValid = validate(n))
    }
    private fun validate(s: BookingUiState) =
        s.name.isNotBlank() && (s.epochMillis ?: 0L) > System.currentTimeMillis()
    fun confirmAndSchedule() {
        val s = _state.value; if (!s.isValid) return
        scheduler.scheduleAt(s.epochMillis!!, "Recordatorio de reserva", "Hola ${s.name}, no olvides tu cita.")
    }
}
