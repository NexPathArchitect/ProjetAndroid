package com.lismoica.ui.composants

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

/**
 * Liste défilante (LazyColumn), espacée et compatible TalkBack.
 * Affiche MessageVide quand il n'y a aucun élément.
 */
@Composable
fun <T> ListeAccessible(
    elements: List<T>,
    messageVide: String,
    modifier: Modifier = Modifier,
    cle: ((T) -> Any)? = null,
    contenu: @Composable (T) -> Unit
) {
    if (elements.isEmpty()) {
        MessageVide(texte = messageVide, modifier = modifier)
    } else {
        LazyColumn(
            modifier = modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            contentPadding = PaddingValues(vertical = 8.dp)
        ) {
            items(items = elements, key = cle) { element ->
                contenu(element)
            }
        }
    }
}