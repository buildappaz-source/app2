package com.composecanli.app.logic

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.core.content.ContextCompat

object AppPermissions {
    fun requiredRuntimePermissions(): Array<String> = buildList {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) add(Manifest.permission.POST_NOTIFICATIONS)
    }.toTypedArray()

    fun singleManifestPermission(key: String): String? = when (key) {
        "CAMERA" -> Manifest.permission.CAMERA
        "READ_MEDIA_IMAGES" -> if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) Manifest.permission.READ_MEDIA_IMAGES else null
        "READ_MEDIA_VIDEO" -> if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) Manifest.permission.READ_MEDIA_VIDEO else null
        "READ_MEDIA_AUDIO" -> if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) Manifest.permission.READ_MEDIA_AUDIO else null
        "READ_EXTERNAL_STORAGE" -> Manifest.permission.READ_EXTERNAL_STORAGE
        "WRITE_EXTERNAL_STORAGE" -> Manifest.permission.WRITE_EXTERNAL_STORAGE
        "RECORD_AUDIO" -> Manifest.permission.RECORD_AUDIO
        "ACCESS_FINE_LOCATION" -> Manifest.permission.ACCESS_FINE_LOCATION
        "ACCESS_COARSE_LOCATION" -> Manifest.permission.ACCESS_COARSE_LOCATION
        "ACCESS_BACKGROUND_LOCATION" -> if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) Manifest.permission.ACCESS_BACKGROUND_LOCATION else null
        "BLUETOOTH_CONNECT" -> if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) Manifest.permission.BLUETOOTH_CONNECT else null
        "BLUETOOTH_SCAN" -> if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) Manifest.permission.BLUETOOTH_SCAN else null
        "POST_NOTIFICATIONS" -> if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) Manifest.permission.POST_NOTIFICATIONS else null
        "BODY_SENSORS" -> Manifest.permission.BODY_SENSORS
        "READ_CONTACTS" -> Manifest.permission.READ_CONTACTS
        "READ_CALENDAR" -> Manifest.permission.READ_CALENDAR
        "CALL_PHONE" -> Manifest.permission.CALL_PHONE
        "SEND_SMS" -> Manifest.permission.SEND_SMS
        else -> if (key.startsWith("android.permission.")) key else null
    }
}

@Composable
fun rememberPermissionRequester(
    onResult: (Map<String, Boolean>) -> Unit
): (Array<String>) -> Unit {
    val context = LocalContext.current
    val launcher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestMultiplePermissions(),
        onResult = onResult
    )

    return remember(context, launcher) {
        { permissions ->
            val missing = permissions.filter {
                ContextCompat.checkSelfPermission(context, it) != PackageManager.PERMISSION_GRANTED
            }
            if (missing.isEmpty()) {
                onResult(permissions.associateWith { true })
            } else {
                launcher.launch(missing.toTypedArray())
            }
        }
    }
}
