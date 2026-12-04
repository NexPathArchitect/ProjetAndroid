package com.lismoica.ui.composants

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.lismoica.ui.theme.LisMoiCaTheme

/**
 * Carte d'une lecture dans l'historique.
 * L'étoile est cachée à TalkBack, qui annonce plutôt « Favori ».
 */
@Composable
fun CarteLecture(
    titre: String,
    date: String,
    favori: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        onClick = onClick,
        modifier = modifier
            .fillMaxWidth()
            .semantics { if (favori) stateDescription = "Favori" },
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant,
            contentColor = MaterialTheme.colorScheme.onSurfaceVariant
        )
    ) {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                if (favori) {
                    Text(
                        text = "★",
                        style = MaterialTheme.typography.titleLarge,
                        modifier = Modifier.clearAndSetSemantics { }
                    )
                }
                Text(text = titre, style = MaterialTheme.typography.titleLarge)
            }
            Text(text = date, style = MaterialTheme.typography.bodyMedium)
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun CarteLectureApercu() {
    LisMoiCaTheme {
        CarteLecture(
            titre = "Dexilant 30 mg",
            date = "2 déc., 10 h 20",
            favori = true,
            onClick = {}
        )
    }
}