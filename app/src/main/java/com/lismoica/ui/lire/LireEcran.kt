package com.lismoica.ui.lire

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.lismoica.ui.composants.GrosBouton

@Composable
fun LireEcran(
    onNumeroTrouve: () -> Unit,
    onRetour: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        Text(text = "Lire", style = MaterialTheme.typography.headlineLarge)
        Text(text = "Aperçu caméra à venir", style = MaterialTheme.typography.bodyLarge)
        // Provisoire : simule un numéro trouvé, en attendant CameraX (semaine 2)
        GrosBouton(texte = "Simuler un numéro trouvé", onClick = onNumeroTrouve)
        GrosBouton(texte = "Retour", onClick = onRetour)
    }
}