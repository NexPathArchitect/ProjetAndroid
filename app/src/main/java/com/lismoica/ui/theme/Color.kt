package com.lismoica.ui.theme

import androidx.compose.ui.graphics.Color

// Contrastes vérifiés : au moins 7:1 (WCAG AAA) pour chaque texte sur son fond.

// Thème clair : texte presque noir sur blanc, boutons bleu foncé
val BleuFonce = Color(0xFF0B3D91)          // blanc dessus : 10:1
val BleuPale = Color(0xFFD6E2FF)           // noir dessus : 14,6:1
val Noir = Color(0xFF111111)
val Blanc = Color(0xFFFFFFFF)
val GrisClair = Color(0xFFF2F2F2)
val RougeErreur = Color(0xFFB00020)        // blanc dessus : 7,3:1

// Thème sombre : texte blanc sur noir, boutons jaunes
val Jaune = Color(0xFFFFD54F)              // noir dessus : 14,9:1
val JauneFonce = Color(0xFF3A3000)         // blanc dessus : 13,1:1
val NoirFond = Color(0xFF000000)
val GrisFonce = Color(0xFF1E1E1E)
val RougeErreurSombre = Color(0xFFFF8A80)  // noir dessus : 9,2:1