package com.example.coroutinedemo

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import com.example.coroutinedemo.data.NotificationHelper

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {

            MaterialTheme {

                var message by remember { mutableStateOf("Klik tombol untuk mulai proses 🚀") }

                // Permission launcher
                val requestPermissionLauncher =
                    rememberLauncherForActivityResult(
                        ActivityResultContracts.RequestPermission()
                    ) { granted ->
                        message = if (granted) "Izin diberikan 👍" else "Izin ditolak ❌"
                    }

                fun checkPermissionAndNotify() {
                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {

                        val permissionCheck = ContextCompat.checkSelfPermission(
                            this,
                            Manifest.permission.POST_NOTIFICATIONS
                        )

                        if (permissionCheck == PackageManager.PERMISSION_GRANTED) {
                            NotificationHelper.showNotification(this, "Proses selesai!")
                        } else {
                            requestPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
                        }
                    } else {
                        NotificationHelper.showNotification(this, "Proses selesai!")
                    }
                }

                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(24.dp),
                    verticalArrangement = Arrangement.Top
                ) {

                    Button(
                        onClick = {
                            message = "Memproses..."
                            checkPermissionAndNotify()
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Mulai Proses")
                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    Text(message)
                }
            }
        }
    }
}
