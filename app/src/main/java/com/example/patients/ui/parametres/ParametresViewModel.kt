
package com.example.patients.ui.parametres

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import androidx.lifecycle.viewmodel.CreationExtras
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY
import com.example.patients.PatientsApplication
import com.example.patients.data.local.Parametres
import com.example.patients.data.local.Tri
import com.example.patients.data.local.UserPreferencesRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class ParametresViewModel(
    private val repository: UserPreferencesRepository
) : ViewModel() {

    val parametres: StateFlow<Parametres> =
        repository.parametres.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = Parametres()
        )

    fun choisirTri(tri: Tri) {
        viewModelScope.launch {
            repository.setTri(tri)
        }
    }

    fun basculerTheme(actif: Boolean) {
        viewModelScope.launch {
            repository.setThemeSombre(actif)
        }
    }

    companion object {
        val Factory = viewModelFactory {
            initializer {
                val app = this[APPLICATION_KEY] as PatientsApplication

                ParametresViewModel(
                    app.container.userPreferencesRepository
                )
            }
        }
    }
}
