package com.example.randomusergenerator.ui.detail

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil.compose.rememberAsyncImagePainter
import com.example.randomusergenerator.data.model.User

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailRoute(user: User) {
    Scaffold(
        topBar = { CenterAlignedTopAppBar(title = { Text(user.fullName) }) }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Image(
                painter = rememberAsyncImagePainter(user.pictureUrl),
                contentDescription = null,
                modifier = Modifier.size(160.dp),
                contentScale = ContentScale.Crop
            )
            Text(user.email)
            Text(user.phone)
            Text("${user.city}, ${user.country}")
        }
    }
}
