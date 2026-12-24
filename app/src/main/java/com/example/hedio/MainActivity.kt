package com.example.hedio

import android.os.Bundle
import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.os.Build
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import kotlinx.coroutines.launch
import com.example.hedio.logic.ApiClient
import com.example.hedio.logic.AppPermissions
import com.example.hedio.logic.rememberPermissionRequester
import com.example.hedio.screens.SplashScreen
import com.example.hedio.screens.MainScreen
import com.example.hedio.ui.theme.ComposeCanliTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(android.graphics.Color.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.dark(android.graphics.Color.TRANSPARENT)
        )
        createDefaultNotificationChannel()
        setContent {
            ComposeCanliTheme(darkTheme = true, themeId = "kotlin-indigo") {
                Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
                    AppNavigation()
                }
            }
        }
    }

    private fun createDefaultNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                "composecanli_default",
                "Genel Bildirimler",
                NotificationManager.IMPORTANCE_HIGH
            ).apply {
                description = "Hedio Market bildirim kanalı"
            }
            val manager = getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
            manager.createNotificationChannel(channel)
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

    fun resolveRoute(raw: String): String = when (raw.trim().lowercase()) {
        "main-screen" -> "main-screen"
        "ana ekran" -> "main-screen"
        "mainscreen" -> "main-screen"
        else -> raw.trim()
    }

    fun handleAction(ruleId: String) {
        when (ruleId) {
            else -> Unit
        }
    }

    Scaffold(
        containerColor = Color.Transparent,
        contentWindowInsets = WindowInsets(0, 0, 0, 0),
        snackbarHost = {
            SnackbarHost(
                hostState = snackbarHostState,
                modifier = Modifier.navigationBarsPadding()
            )
        }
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
                            navController.navigate("main-screen") {
                                popUpTo("splash") { inclusive = true }
                            }
                        }
                    )
                }
                composable("main-screen") {
                    ComposeCanliTheme(darkTheme = true, themeId = "kotlin-indigo") {
                        Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
                            Box(modifier = Modifier.fillMaxSize().statusBarsPadding().navigationBarsPadding()) {
                                MainScreen(onRunAction = ::handleAction)
                            }
                        }
                    }
                }
            }
        }
    }
}
