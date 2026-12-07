
package com.example.patients.data.local

import kotlinx.serialization.Serializable

@Serializable
data class ProfilSoignant(
    val nom: String = "",
    val specialite: String = "",
    val numeroOrdre: String = ""
)
