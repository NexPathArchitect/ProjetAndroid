package com.lismoica.ui.lire

import android.util.Size
import androidx.camera.core.resolutionselector.ResolutionSelector
import androidx.camera.core.resolutionselector.ResolutionStrategy
import androidx.camera.view.CameraController
import androidx.camera.view.LifecycleCameraController
import androidx.camera.view.PreviewView
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.viewinterop.AndroidView
import androidx.compose.ui.draw.clipToBounds
import androidx.lifecycle.compose.LocalLifecycleOwner
import com.lismoica.camera.AnalyseurEtiquette
import java.util.concurrent.Executors

/**
 * Aperçu caméra (CameraX) + analyse du texte à chaque image.
 * Résolution d'analyse haute : à 640×480, le dosage et l'ingrédient étaient mal lus
 * pendant les tests de faisabilité ; à 1088×1088, ils étaient bien lus.
 */
@Composable
fun ApercuCamera(
    lampeAllumee: Boolean,
    surTexteLu: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current
    val surTexteLuActuel by rememberUpdatedState(surTexteLu)

    val controleur = remember {
        LifecycleCameraController(context).apply {
            setEnabledUseCases(CameraController.IMAGE_ANALYSIS) // la photo fixe viendra plus tard
            imageAnalysisResolutionSelector = ResolutionSelector.Builder()
                .setResolutionStrategy(
                    ResolutionStrategy(
                        Size(1920, 1080),
                        ResolutionStrategy.FALLBACK_RULE_CLOSEST_LOWER_THEN_HIGHER
                    )
                )
                .build()
        }
    }

    DisposableEffect(lifecycleOwner) {
        val executeur = Executors.newSingleThreadExecutor()
        val analyseur = AnalyseurEtiquette { texte -> surTexteLuActuel(texte) }
        controleur.setImageAnalysisAnalyzer(executeur, analyseur)
        controleur.bindToLifecycle(lifecycleOwner)
        onDispose {
            controleur.clearImageAnalysisAnalyzer()
            controleur.unbind()
            analyseur.fermer()
            executeur.shutdown()
        }
    }

    LaunchedEffect(lampeAllumee) {
        controleur.enableTorch(lampeAllumee)
    }

    AndroidView(
        factory = { ctx ->
            PreviewView(ctx).apply {
                // Mode compatible : l'aperçu respecte le découpage de Compose
                implementationMode = PreviewView.ImplementationMode.COMPATIBLE
                controller = controleur
            }
        },
        modifier = modifier.clipToBounds()
    )
}