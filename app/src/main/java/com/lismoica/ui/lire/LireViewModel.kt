package com.lismoica.ui.lire

import androidx.lifecycle.ViewModel
import com.lismoica.lecture.VoteurNumeros
import com.lismoica.lecture.extraireNumeros
import com.lismoica.lecture.preparerPourVoix
import com.lismoica.model.NumeroTrouve
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/** État de la lecture, partagé entre Lire, Saisie et Confirmation. */
data class EtatLecture(
    val numeroConfirme: NumeroTrouve? = null,
    // Fragments lus en tournant le pot ; servira à la concordance dans identifier()
    val texteLu: String = "",
    // true si le numéro a été tapé à la main : pas de texte lu, donc pas de concordance possible
    val saisieManuelle: Boolean = false
)

/**
 * Reçoit le texte lu par la caméra, vote sur le numéro et garde le texte lu.
 * Portée : l'activité (créé dans NavGraph), pour être partagé avec Confirmation.
 */
class LireViewModel : ViewModel() {

    private val voteur = VoteurNumeros()
    private val fragments = ArrayDeque<String>()

    private val _etat = MutableStateFlow(EtatLecture())
    val etat: StateFlow<EtatLecture> = _etat.asStateFlow()

    fun surTexteLu(texte: String) {
        if (_etat.value.numeroConfirme != null) return // numéro déjà confirmé : on ne change plus
        if (texte.isNotBlank()) {
            fragments.addLast(texte)
            if (fragments.size > MAX_FRAGMENTS) fragments.removeFirst()
        }
        voteur.ajouter(extraireNumeros(texte))
        val numero = voteur.numeroConfirme() ?: return
        _etat.value = EtatLecture(numero, fragments.joinToString("\n"))
    }

    /** Numéro tapé à la main (écran Saisie). */
    fun saisirNumero(numero: NumeroTrouve) {
        voteur.reinitialiser()
        fragments.clear()
        _etat.value = EtatLecture(numeroConfirme = numero, saisieManuelle = true)
    }

    /** Texte que la voix doit dire, déjà préparé (DIN chiffre par chiffre). */
    fun texteAPrononcer(): String {
        val numero = _etat.value.numeroConfirme ?: return "Aucun numéro lu."
        return preparerPourVoix("Numéro trouvé. ${numero.type} ${numero.numero}.", "fr")
    }

    fun relire() {
        voteur.reinitialiser()
        fragments.clear()
        _etat.value = EtatLecture()
    }

    private companion object {
        const val MAX_FRAGMENTS = 10
    }
}