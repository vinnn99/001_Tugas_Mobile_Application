package com.example.tugasmobileapps

sealed class NavRoutes(val route: String) {
    object Page1 : NavRoutes("page1")
    object Page2 : NavRoutes("page2")
    object Page3 : NavRoutes("page3")
}
