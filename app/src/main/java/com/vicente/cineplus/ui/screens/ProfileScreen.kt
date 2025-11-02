package com.vicente.cineplus.ui.screens

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.google.accompanist.permissions.ExperimentalPermissionsApi
import com.google.accompanist.permissions.rememberPermissionState
import com.vicente.cineplus.viewmodel.ProfileViewModel

@OptIn(ExperimentalPermissionsApi::class)
@Composable
fun ProfileScreen(viewModel: ProfileViewModel) {
    val user by viewModel.user.collectAsState()
    val permissionState = rememberPermissionState(android.Manifest.permission.READ_EXTERNAL_STORAGE)

    val launcher = rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { uri ->
        uri?.let { viewModel.updateAvatar(it.toString()) }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        if (user?.avatarUri != null) {
            AsyncImage(
                model = user!!.avatarUri,
                contentDescription = "Avatar",
                modifier = Modifier
                    .size(120.dp)
                    .clip(CircleShape)
            )
        } else {
            Icon(
                Icons.Default.Person,
                contentDescription = "Avatar",
                modifier = Modifier.size(120.dp)
            )
        }

        Spacer(Modifier.height(16.dp))
        Text(user?.name ?: "Usuario", style = MaterialTheme.typography.headlineSmall)
        Text(user?.email ?: "", style = MaterialTheme.typography.bodyMedium)

        Spacer(Modifier.height(24.dp))
        Button(onClick = {
            if (permissionState.status.isGranted) {
                launcher.launch("image/*")
            } else {
                permissionState.launchPermissionRequest()
            }
        }) {
            Text("Cambiar Foto de Perfil")
        }
    }
}