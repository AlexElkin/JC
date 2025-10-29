package com.example.jc.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.jc.data.Contact
import com.example.jc.ui.screens.AddContactScreen
import com.example.jc.ui.screens.ContactScreen
import com.example.jc.ui.screens.HomeScreen
import com.example.jc.ui.view_model.HomeViewModel
import org.koin.androidx.compose.koinViewModel

object Routes {
    const val HOME = "home"
    const val CONTACT = "contact/{contactId}"
    const val ADDCONTACT = "add_contact"
}

@Composable
fun NavigationGraph(viewModel: HomeViewModel = koinViewModel()) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Routes.HOME
    ) {
        composable(Routes.HOME) {
            HomeScreen(navController = navController)
        }

        composable(Routes.ADDCONTACT) {
            AddContactScreen(navController = navController)
        }

        composable(
            route = Routes.CONTACT,
            arguments = listOf(
                navArgument("contactId") {
                    type = NavType.LongType
                }
            )
        ) { backStackEntry ->
            val contactId = backStackEntry.arguments?.getLong("contactId") ?: 0L
            LaunchedEffect(contactId) {
                if (contactId != 0L) {
                    viewModel.selectContacts(listOf(contactId))
                }
            }

            val contacts by viewModel.selectedContacts.collectAsState()
            val contact = contacts.find { it.id == contactId }

            if (contact != null) {
                ContactScreen(
                    contact = contact,
                    onFavoriteToggle = { isFavorite ->
                        viewModel.updateContactFavoriteStatus(contactId, isFavorite)
                    },
                    onBack = { navController.popBackStack() }
                )
            } else {
                LaunchedEffect(Unit) {
                    viewModel.selectContacts()
                }

                val allContacts by viewModel.selectedContacts.collectAsState()
                val fallbackContact = allContacts.find { it.id == contactId }

                if (fallbackContact != null) {
                    ContactScreen(
                        contact = fallbackContact,
                        onFavoriteToggle = { isFavorite ->
                            viewModel.updateContactFavoriteStatus(contactId, isFavorite)
                        },
                        onBack = { navController.popBackStack() }
                    )
                } else {
                    ContactScreen(
                        contact = Contact(
                            id = contactId,
                            name = "Загрузка...",
                            familyName = "ID: $contactId",
                            phone = "Обновляю данные",
                            address = "Пожалуйста, подождите",
                            isFavorite = false
                        ),
                        onBack = { navController.popBackStack() }
                    )
                }
            }
        }
    }
}