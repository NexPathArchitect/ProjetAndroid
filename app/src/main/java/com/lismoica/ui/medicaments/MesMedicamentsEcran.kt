package com.lismoica.ui.medicaments

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.lismoica.ui.composants.EcranTemporaire

/**
 * Écran de Xuefeng : version vide créée avec la navigation.
 * Xuefeng remplacera le contenu (liste des médicaments, MesMedicamentsViewModel).
 */
@Composable
fun MesMedicamentsEcran(onRetour: () -> Unit, modifier: Modifier = Modifier) {
    EcranTemporaire(titre = "Mes médicaments", onRetour = onRetour, modifier = modifier)
}