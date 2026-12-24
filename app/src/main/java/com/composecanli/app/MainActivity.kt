package com.composecanli.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import kotlinx.coroutines.launch
import com.composecanli.app.logic.ApiClient
import com.composecanli.app.logic.AppPermissions
import com.composecanli.app.logic.rememberPermissionRequester
import com.composecanli.app.screens.SplashScreen
import com.composecanli.app.screens.DashboardScreen
import com.composecanli.app.screens.LoginScreen
import com.composecanli.app.screens.ProductDetailScreen
import com.composecanli.app.screens.ProfileScreen
import com.composecanli.app.screens.ProfileScreen
import com.composecanli.app.ui.theme.ComposeCanliTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ComposeCanliTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    AppNavigation()
                }
            }
        }
    }
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    val requestPermissions = rememberPermissionRequester { results ->
        val denied = results.filterValues { !it }.keys
        scope.launch {
            if (denied.isEmpty()) {
                snackbarHostState.showSnackbar("İzin onaylandı")
            } else {
                snackbarHostState.showSnackbar("İzin reddedildi")
            }
        }
    }

    fun handleAction(ruleId: String) {
        when (ruleId) {
            "act-send-money" -> navController.navigate("login-activity")
            "act-login-api" -> scope.launch {
                val res = ApiClient.sendLogin()
                val msg = res.fold(
                    onSuccess = { "sendLogin: " + it.take(90) },
                    onFailure = { "Hata: " + (it.message ?: "bağlantı hatası") }
                )
                snackbarHostState.showSnackbar(msg)
            }
            "act-profile-perm" -> {
                val perm = AppPermissions.singleManifestPermission("CAMERA")
                if (perm != null) {
                    requestPermissions(arrayOf(perm))
                } else {
                    scope.launch { snackbarHostState.showSnackbar("CAMERA izni AndroidManifest.xml içinde tanımlı.") }
                }
            }
            "act-my0worb8" -> navController.navigate("product-detail-activity")
            "act-my0wv30d" -> navController.navigate("dashboard-activity")
            "act-my0x9pyn" -> navController.navigate("login-activity")
            "act-my0ycbh0" -> scope.launch {
                val res = ApiClient.getUser()
                val msg = res.fold(
                    onSuccess = { "getUser: " + it.take(90) },
                    onFailure = { "Hata: " + (it.message ?: "bağlantı hatası") }
                )
                snackbarHostState.showSnackbar(msg)
            }
            "act-my0ychqb" -> scope.launch {
                val res = ApiClient.getUser()
                val msg = res.fold(
                    onSuccess = { "getUser: " + it.take(90) },
                    onFailure = { "Hata: " + (it.message ?: "bağlantı hatası") }
                )
                snackbarHostState.showSnackbar(msg)
            }
        }
    }

    Scaffold(
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            NavHost(
                navController = navController,
                startDestination = "splash"
            ) {
                composable("splash") {
                    SplashScreen(
                        onFinished = {
                            navController.navigate("dashboard-activity") {
                                popUpTo("splash") { inclusive = true }
                            }
                        }
                    )
                }
                composable("dashboard-activity") {
                    DashboardScreen(onRunAction = ::handleAction)
                }
                composable("login-activity") {
                    LoginScreen(onRunAction = ::handleAction)
                }
                composable("product-detail-activity") {
                    ProductDetailScreen(onRunAction = ::handleAction)
                }
                composable("profile-activity") {
                    ProfileScreen(onRunAction = ::handleAction)
                }
                composable("ekran-xfxb9q") {
                    ProfileScreen(onRunAction = ::handleAction)
                }
            }
        }
    }
}
