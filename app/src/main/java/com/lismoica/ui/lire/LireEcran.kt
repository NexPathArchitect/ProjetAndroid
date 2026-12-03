package com.lismoica.ui.lire

import android.Manifest
import android.content.pm.PackageManager
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import com.lismoica.lecture.VoteurNumeros
import com.lismoica.lecture.extraireNumeros
import com.lismoica.model.NumeroTrouve
import com.lismoica.ui.composants.GrosBouton

/**
 * Écran Lire : aperçu caméra, recherche du DIN/NPN, vote sur 3 images.
 * Étape suivante : LireViewModel partagé avec Confirmation (numéro + texte lu).
 */
@Composable
fun LireEcran(
    onNumeroTrouve: () -> Unit,
    onRetour: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    var permissionAccordee by remember {
        mutableStateOf(
            ContextCompat.checkSelfPermission(context, Manifest.permission.CAMERA) ==
                    PackageManager.PERMISSION_GRANTED
        )
    }
    val demanderPermission = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { accordee -> permissionAccordee = accordee }

    LaunchedEffect(Unit) {
        if (!permissionAccordee) demanderPermission.launch(Manifest.permission.CAMERA)
    }

    val voteur = remember { VoteurNumeros() }
    var numeroConfirme by remember { mutableStateOf<NumeroTrouve?>(null) }
    var lampeAllumee by remember { mutableStateOf(false) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        if (permissionAccordee) {
            ApercuCamera(
                lampeAllumee = lampeAllumee,
                surTexteLu = { texte ->
                    if (numeroConfirme == null) {
                        voteur.ajouter(extraireNumeros(texte))
                        numeroConfirme = voteur.numeroConfirme()
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
            )
        } else {
            Text(
                text = "Lis-moi ça a besoin de la caméra pour lire l'étiquette.",
                style = MaterialTheme.typography.bodyLarge,
                modifier = Modifier.weight(1f)
            )
            GrosBouton(
                texte = "Autoriser la caméra",
                onClick = { demanderPermission.launch(Manifest.permission.CAMERA) }
            )
        }

        val numero = numeroConfirme
        Text(
            text = if (numero == null) "Approchez le pot et tournez-le lentement."
            else "${numero.type} ${numero.numero}",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.semantics { liveRegion = LiveRegionMode.Polite } // TalkBack l'annonce
        )

        if (numero != null) {
            GrosBouton(texte = "Continuer", onClick = onNumeroTrouve)
            GrosBouton(
                texte = "Relire",
                onClick = {
                    voteur.reinitialiser()
                    numeroConfirme = null
                }
            )
        } else if (permissionAccordee) {
            GrosBouton(
                texte = if (lampeAllumee) "Éteindre la lampe" else "Allumer la lampe",
                onClick = { lampeAllumee = !lampeAllumee }
            )
        }
        GrosBouton(texte = "Retour", onClick = onRetour)
    }
}