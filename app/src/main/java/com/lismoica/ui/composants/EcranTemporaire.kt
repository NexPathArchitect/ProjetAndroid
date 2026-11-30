package com.lismoica.ui.composants

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

/**
 * Écran provisoire du squelette : un titre, un message et un bouton Retour.
 * Chaque écran le remplacera par son vrai contenu.
 */
@Composable
fun EcranTemporaire(
    titre: String,
    onRetour: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        Text(text = titre, style = MaterialTheme.typography.headlineLarge)
        Text(text = "Écran à venir", style = MaterialTheme.typography.bodyLarge)
        Button(
            onClick = onRetour,
            modifier = Modifier
                .fillMaxWidth()
                .height(64.dp)
        ) {
            Text(text = "Retour", style = MaterialTheme.typography.titleLarge)
        }
    }
}