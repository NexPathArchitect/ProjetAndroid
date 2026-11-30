package com.lismoica.ui.accueil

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

@Composable
fun AccueilEcran(
    onLire: () -> Unit,
    onMesMedicaments: () -> Unit,
    onHistorique: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        Text(text = "Lis-moi ça", style = MaterialTheme.typography.headlineLarge)
        BoutonAccueil(texte = "Lire une étiquette", onClick = onLire)
        BoutonAccueil(texte = "Mes médicaments", onClick = onMesMedicaments)
        BoutonAccueil(texte = "Historique", onClick = onHistorique)
    }
}

/** Gros bouton provisoire ; sera remplacé par GrosBouton (ui.composants). */
@Composable
private fun BoutonAccueil(texte: String, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .height(80.dp)
    ) {
        Text(text = texte, style = MaterialTheme.typography.titleLarge)
    }
}