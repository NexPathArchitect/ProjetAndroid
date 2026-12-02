package com.lismoica.ui.accueil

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
        GrosBouton(texte = "Lire une étiquette", onClick = onLire)
        GrosBouton(texte = "Mes médicaments", onClick = onMesMedicaments)
        GrosBouton(texte = "Historique", onClick = onHistorique)
    }
}