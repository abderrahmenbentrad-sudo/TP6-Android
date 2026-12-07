
package com.example.patients

import android.app.Application
import com.example.patients.di.AppContainer

class PatientsApplication : Application() {

    // Container créé une seule fois pour toute l'application
    val container by lazy {
        AppContainer(this)
    }
}
