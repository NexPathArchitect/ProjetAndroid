package com.lismoica.ui.composants

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.lismoica.ui.theme.LisMoiCaTheme

/**
 * Carte d'un médicament (utilisée par l'écran Mes médicaments de Xuefeng).
 * Reçoit de simples textes : ne dépend pas de l'entité Medicament.
 */
@Composable
fun CarteMedicament(
    nom: String,
    posologie: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        onClick = onClick,
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant,
            contentColor = MaterialTheme.colorScheme.onSurfaceVariant
        )
    ) {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(text = nom, style = MaterialTheme.typography.titleLarge)
            Text(text = posologie, style = MaterialTheme.typography.bodyLarge)
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun CarteMedicamentApercu() {
    LisMoiCaTheme {
        CarteMedicament(
            nom = "Dexilant 30 mg",
            posologie = "1 capsule le matin, avant le déjeuner",
            onClick = {}
        )
    }
}