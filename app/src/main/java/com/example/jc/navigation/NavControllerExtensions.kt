package com.example.jc.navigation

import androidx.navigation.NavController
import androidx.navigation.NavOptions

sealed class Screen(
    val route: String,
    val title: String
) {
    object Home : Screen("home", "Главная")
    object Contact : Screen("contact/{contactId}", "Контакт")
    object AddContact : Screen("add_contact", "Добавить контакт")
}

fun Screen.Contact.createRoute(contactId: Long) = "contact/$contactId"

fun NavController.navigateTo(
    route: String,
    popUpToRoute: String? = null,
    inclusive: Boolean = false,
    singleTop: Boolean = true,
    saveState: Boolean = false,
    restoreState: Boolean = false
) {
    val builder = NavOptions.Builder()
        .setLaunchSingleTop(singleTop)
        .setRestoreState(restoreState)

    if (popUpToRoute != null) {
        builder.setPopUpTo(popUpToRoute, inclusive, saveState)
    }

    navigate(route, builder.build())
}

fun NavController.navigateToContact(contactId: Long) {
    navigateTo(Screen.Contact.createRoute(contactId))
}

fun NavController.navigateAddToContact() {
    navigateTo(Screen.AddContact.route)
}

fun NavController.navigateToHome() {
    navigateTo(Screen.Home.route)
}

fun NavController.navigateBack() {
    popBackStack()
}

fun NavController.navigateHomeWithClearStack() {
    navigateTo(
        route = Screen.Home.route,
        popUpToRoute = Screen.Home.route,
        inclusive = true
    )
}