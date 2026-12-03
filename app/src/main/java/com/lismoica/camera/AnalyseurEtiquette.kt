package com.lismoica.camera

import androidx.annotation.OptIn
import androidx.camera.core.ExperimentalGetImage
import androidx.camera.core.ImageAnalysis
import androidx.camera.core.ImageProxy
import com.google.mlkit.vision.common.InputImage
import com.google.mlkit.vision.text.TextRecognition
import com.google.mlkit.vision.text.latin.TextRecognizerOptions

/**
 * Analyse chaque image de la caméra avec ML Kit et transmet le texte lu.
 * Une image à la fois : CameraX jette les images qui arrivent pendant l'analyse
 * (stratégie KEEP_ONLY_LATEST par défaut).
 * Le code-barres est une amélioration future (contrat v1.4).
 */
class AnalyseurEtiquette(
    private val surTexteLu: (String) -> Unit
) : ImageAnalysis.Analyzer {

    private val reconnaisseur = TextRecognition.getClient(TextRecognizerOptions.DEFAULT_OPTIONS)

    @OptIn(ExperimentalGetImage::class)
    override fun analyze(imageProxy: ImageProxy) {
        val mediaImage = imageProxy.image
        if (mediaImage == null) {
            imageProxy.close()
            return
        }
        val image = InputImage.fromMediaImage(mediaImage, imageProxy.imageInfo.rotationDegrees)
        reconnaisseur.process(image)
            .addOnSuccessListener { resultat -> surTexteLu(resultat.text) }
            .addOnCompleteListener { imageProxy.close() } // toujours fermer, sinon la caméra se bloque
    }

    fun fermer() = reconnaisseur.close()
}