package com.lismoica.ui.lire

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.lismoica.ui.composants.EcranTemporaire

@Composable
fun ConfirmationEcran(onRetour: () -> Unit, modifier: Modifier = Modifier) {
    EcranTemporaire(titre = "Confirmation", onRetour = onRetour, modifier = modifier)
}