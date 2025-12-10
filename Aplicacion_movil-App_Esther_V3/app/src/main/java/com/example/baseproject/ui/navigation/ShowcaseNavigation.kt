package com.example.baseproject.ui.navigation

import android.net.Uri
import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.annotation.RequiresApi
import androidx.compose.runtime.*
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.baseproject.ui.screens.MainScreen
import com.example.baseproject.ui.screens.index.IndexScreen
import com.example.baseproject.ui.screens.inicio.InicioScreen
import com.example.baseproject.ui.screens.login.LoginScreen
import com.example.baseproject.ui.screens.products.*
import com.example.baseproject.ui.screens.profile.ProfileScreen
import com.example.baseproject.ui.screens.profile.mockPet
import com.example.baseproject.ui.screens.profile.mockUser
import com.example.baseproject.ui.screens.reviews.AddReviewScreen
import com.example.baseproject.ui.screens.reviews.VerResenasScreen
import com.example.baseproject.ui.screens.veterinariodet.VeterinarioDetalleScreen
import com.example.baseproject.ui.screens.veterinarios.VeterinarioScreen

// MOCKS DE DATOS
val mockUserForNav = mockUser
val mockPetForNav = mockPet

object ShowcaseRoutes {
    // --- RUTAS PRINCIPALES ---
    const val MAIN = "main"
    const val LOGIN = "login"
    const val INDEX = "index"
    const val INICIO = "inicio"
    const val REGISTER = "register_route"

    // --- RUTAS DE PRODUCTOS ---
    const val PRODUCTS = "products_route"
    const val DETALLE_PRODUCTO = "detalle_producto/{productId}"

    // --- RUTAS DE VETERINARIOS ---
    const val VETERINARIOS = "veterinarios"
    const val VETERINARIO_DETALLE = "veterinarios/{vetId}"

    // --- OTRAS RUTAS ---
    const val PROFILE = "profile_route"
    const val EDIT_PROFILE = "edit_profile_route"
    const val ADD_REVIEW = "add_review_route"
    const val VIEW_REVIEW = "view_review"

    // --- RUTAS DE COMPONENTES ---
    const val BUTTONS = "buttons"
    const val TEXT_FIELDS = "textfields"
    const val CARDS = "cards"
    const val LISTS = "lists"
    const val DIALOGS = "dialogs"
    const val NAVIGATION = "navigation"
    const val BOTTOM_SHEETS = "bottomsheets"
    const val APP_BARS = "appbars"
    const val SELECTION_CONTROLS = "selectioncontrols"
    const val ICONS = "icons"
    const val THEMING = "theming"
}

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun ShowcaseNavigation(
    navController: NavHostController = rememberNavController(),
    onBackClick: () -> Unit
) {
    var selectedImageUri by remember { mutableStateOf<Uri?>(null) }
    val imagePickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        selectedImageUri = uri
    }

    NavHost(
        navController = navController,
        startDestination = ShowcaseRoutes.INDEX
    ) {
        // --- NAVEGACIÓN DE PRODUCTOS ---
        composable(ShowcaseRoutes.PRODUCTS) {
            ProductsScreen(
                onProductClick = { product ->
                    navController.navigate("detalle_producto/${product.id}")
                },
                onBackClick = { navController.popBackStack() }
            )
        }

        composable(
            route = ShowcaseRoutes.DETALLE_PRODUCTO,
            arguments = listOf(navArgument("productId") { type = NavType.StringType })
        ) { backStackEntry ->
            val productId = backStackEntry.arguments?.getString("productId")
            if (productId != null) {
                DetalleProductoScreen(
                    productId = productId,
                    onBackClick = { navController.popBackStack() }
                )
            }
        }

        // --- NAVEGACIÓN DE VETERINARIOS (CORREGIDA PARA FIREBASE) ---
        composable(route = ShowcaseRoutes.VETERINARIOS) {
            VeterinarioScreen(
                onBackClick = { navController.popBackStack() },
                // Aquí vetId ya es String, así que esto funciona bien
                onVetClick = { vetId ->
                    navController.navigate("veterinarios/$vetId")
                }
            )
        }

        composable(
            route = ShowcaseRoutes.VETERINARIO_DETALLE,
            // CORRECCIÓN IMPORTANTE: Cambiamos IntType por StringType
            arguments = listOf(navArgument("vetId") { type = NavType.StringType })
        ) { backStackEntry ->
            // CORRECCIÓN IMPORTANTE: Obtenemos getString en lugar de getInt
            val vetId = backStackEntry.arguments?.getString("vetId")

            if (vetId != null) {
                VeterinarioDetalleScreen(
                    vetId = vetId,
                    onBackClick = { navController.popBackStack() }
                )
            }
        }

        // --- RESTO DE PANTALLAS ---

        composable(ShowcaseRoutes.INDEX) {
            IndexScreen(
                onLoginClick = { navController.navigate(ShowcaseRoutes.LOGIN) }
            )
        }

        composable(ShowcaseRoutes.LOGIN) {
            LoginScreen(
                onBackClick = { navController.popBackStack() },
                onRegisterClick = {
                    navController.navigate(ShowcaseRoutes.INICIO) {
                        popUpTo(ShowcaseRoutes.LOGIN) { inclusive = true }
                    }
                }
            )
        }

        composable(ShowcaseRoutes.INICIO) {
            InicioScreen(
                onLoginClick = { navController.navigate(ShowcaseRoutes.LOGIN) },
                onReviewsClick = { navController.navigate(ShowcaseRoutes.ADD_REVIEW) },
                onVetsClick = { navController.navigate(ShowcaseRoutes.VETERINARIOS) },
                onProductsClick = { navController.navigate(ShowcaseRoutes.PRODUCTS) }
            )
        }

        composable(ShowcaseRoutes.PROFILE) {
            ProfileScreen(
                user = mockUserForNav,
                pet = mockPetForNav,
                onLogoutClick = {
                    navController.navigate(ShowcaseRoutes.LOGIN) {
                        popUpTo(navController.graph.startDestinationId) { inclusive = true }
                    }
                },
                onEditProfileClick = { navController.navigate(ShowcaseRoutes.EDIT_PROFILE) }
            )
        }

        composable(ShowcaseRoutes.ADD_REVIEW) {
            AddReviewScreen(
                onSubmitReview = { _, _, _, _, _ -> },
                onCancel = { navController.popBackStack() },
                onLogoutClick = { },
                onOpenDrawer = { },
                onSelectFile = { imagePickerLauncher.launch("image/*") }
            )
        }

        composable(ShowcaseRoutes.VIEW_REVIEW){
            VerResenasScreen()
        }

        composable(ShowcaseRoutes.EDIT_PROFILE) { }
        composable(ShowcaseRoutes.MAIN) { MainScreen(onCategoryClick = { route -> navController.navigate(route) }) }
    }
}