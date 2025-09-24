package com.example.randomusergenerator.ui.home

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.ExperimentalMaterialApi
import androidx.compose.material3.*
import androidx.compose.material.pullrefresh.PullRefreshIndicator
import androidx.compose.material.pullrefresh.pullRefresh
import androidx.compose.material.pullrefresh.rememberPullRefreshState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.rememberAsyncImagePainter
import com.example.randomusergenerator.R
import com.example.randomusergenerator.data.model.User

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeRoute(
    onUserClick: (User) -> Unit,
    vm: HomeViewModel = hiltViewModel()
) {
    val state by vm.state.collectAsStateWithLifecycle()
    val snackbar = remember { SnackbarHostState() }
    val context = LocalContext.current
    LaunchedEffect(state.errorResId) {
        val resId = state.errorResId
        if (resId != null) {
            val result = snackbar.showSnackbar(
                message = context.getString(resId),
                actionLabel = context.getString(R.string.fetch_another)
            )
            if (result == SnackbarResult.ActionPerformed) {
                vm.fetchAnother()
            }
        }
    }

    Scaffold(
        topBar = { CenterAlignedTopAppBar(title = { Text(stringResource(R.string.home_title)) }) },
        snackbarHost = { SnackbarHost(snackbar) }
    ) { padding ->
        HomeScreen(
            state = state,
            onFetchAnother = vm::fetchAnother,
            onRefreshList = { vm.refreshList() },
            onUserClick = onUserClick,
            modifier = Modifier.padding(padding)
        )
    }
}

@OptIn(ExperimentalMaterialApi::class)
@Composable
fun HomeScreen(
    state: HomeUiState,
    onFetchAnother: () -> Unit,
    onRefreshList: () -> Unit,
    onUserClick: (User) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Top card (persisted/last shown user)
        Card(
            onClick = { state.topUser?.let(onUserClick) },
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier.padding(16.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                val picture = state.topUser?.pictureUrl.orEmpty()
                Image(
                    painter = rememberAsyncImagePainter(picture),
                    contentDescription = null,
                    modifier = Modifier.size(64.dp),
                    contentScale = ContentScale.Crop
                )
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = state.topUser?.fullName ?: stringResource(R.string.no_user),
                        style = MaterialTheme.typography.titleMedium,
                        maxLines = 1, overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        text = state.topUser?.email.orEmpty(),
                        style = MaterialTheme.typography.bodySmall,
                        maxLines = 1, overflow = TextOverflow.Ellipsis
                    )
                }
                Button(enabled = !state.loadingTop, onClick = onFetchAnother) {
                    Text(if (state.loadingTop) stringResource(R.string.loading) else stringResource(R.string.fetch_another))
                }
            }
        }

        val pullRefreshState = rememberPullRefreshState(
            refreshing = state.loadingList,
            onRefresh = onRefreshList
        )

        // List of 10 users with pull-to-refresh
        Text(stringResource(R.string.users_title), style = MaterialTheme.typography.titleMedium)
        Box(
            modifier = Modifier
                .fillMaxSize()
                .pullRefresh(pullRefreshState)
        ) {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(state.users) { user ->
                    UserRow(user = user, onClick = { onUserClick(user) })
                }
            }
            PullRefreshIndicator(
                refreshing = state.loadingList,
                state = pullRefreshState,
                modifier = Modifier.align(Alignment.TopCenter)
            )
        }
    }
}

@Composable
private fun UserRow(user: User, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(12.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Image(
            painter = rememberAsyncImagePainter(user.pictureUrl),
            contentDescription = null,
            modifier = Modifier.size(48.dp),
            contentScale = ContentScale.Crop
        )
        Column(Modifier.weight(1f)) {
            Text(user.fullName, maxLines = 1, overflow = TextOverflow.Ellipsis)
            Text("${user.city}, ${user.country}", style = MaterialTheme.typography.bodySmall)
        }
    }
}