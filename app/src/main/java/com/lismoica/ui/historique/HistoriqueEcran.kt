package com.lismoica.ui.historique

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.lismoica.ui.composants.EcranTemporaire

@Composable
fun HistoriqueEcran(onRetour: () -> Unit, modifier: Modifier = Modifier) {
    EcranTemporaire(titre = "Historique", onRetour = onRetour, modifier = modifier)
}