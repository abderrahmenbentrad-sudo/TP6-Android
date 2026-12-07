
package com.example.patients.data.local

import androidx.datastore.core.DataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class ProfilRepository(
    private val dataStore: DataStore<ProfilSoignant>
) {

    val profil: Flow<ProfilSoignant> = dataStore.data

    suspend fun changerSpecialite(s: String) {
        dataStore.updateData { profil ->
            profil.copy(specialite = s)
        }
    }

    suspend fun changerNom(nom: String) {
        dataStore.updateData { profil ->
            profil.copy(nom = nom)
        }
    }

    suspend fun changerNumeroOrdre(numero: String) {
        dataStore.updateData { profil ->
            profil.copy(numeroOrdre = numero)
        }
    }
}
