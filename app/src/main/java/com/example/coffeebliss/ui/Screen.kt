package com.example.coffeebliss.ui

sealed class Screen(val route: String) {
    object Splash : Screen("splash")
    object Home : Screen("home")
    object Register : Screen("register")
    object MemberCard : Screen("member_card")
    object Transactions : Screen("transactions")
    object AddTransaction : Screen("add_transaction")
    object Rewards : Screen("rewards")
    object Profile : Screen("profile")
}
