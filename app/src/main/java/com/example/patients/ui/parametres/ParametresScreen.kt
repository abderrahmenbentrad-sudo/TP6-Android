
package com.example.patients.ui.parametres

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.weight
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.patients.data.local.Tri

@Composable
fun ParametresScreen(
    vm: ParametresViewModel = viewModel(
        factory = ParametresViewModel.Factory
    )
) {
    val p by vm.parametres.collectAsStateWithLifecycle()

    Column(
        modifier = Modifier.padding(16.dp)
    ) {
        Text("Trier les patients par")

        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Tri.values().forEach { t ->
                FilterChip(
                    selected = p.tri == t,
                    onClick = {
                        vm.choisirTri(t)
                    },
                    label = {
                        Text(t.name)
                    }
                )
            }
        }

        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Thème sombre",
                modifier = Modifier.weight(1f)
            )

            Switch(
                checked = p.themeSombre,
                onCheckedChange = vm::basculerTheme
            )
        }
    }
}
