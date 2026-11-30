package com.lismoica.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.lismoica.ui.accueil.AccueilEcran
import com.lismoica.ui.historique.HistoriqueEcran
import com.lismoica.ui.lire.ConfirmationEcran
import com.lismoica.ui.lire.LireEcran
import com.lismoica.ui.medicaments.MesMedicamentsEcran

/**
 * Navigation entre les écrans de l'app (routes : voir Routes).
 */
@Composable
fun NavGraph(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController()
) {
    NavHost(
        navController = navController,
        startDestination = Routes.ACCUEIL,
        modifier = modifier
    ) {
        composable(Routes.ACCUEIL) {
            AccueilEcran(
                onLire = { navController.navigate(Routes.LIRE) },
                onMesMedicaments = { navController.navigate(Routes.MEDICAMENTS) },
                onHistorique = { navController.navigate(Routes.HISTORIQUE) }
            )
        }
        composable(Routes.LIRE) {
            LireEcran(
                onNumeroTrouve = { navController.navigate(Routes.CONFIRMATION) },
                onRetour = { navController.popBackStack() }
            )
        }
        composable(Routes.CONFIRMATION) {
            ConfirmationEcran(onRetour = { navController.popBackStack() })
        }
        composable(Routes.HISTORIQUE) {
            HistoriqueEcran(onRetour = { navController.popBackStack() })
        }
        composable(Routes.MEDICAMENTS) {
            MesMedicamentsEcran(onRetour = { navController.popBackStack() })
        }
    }
}