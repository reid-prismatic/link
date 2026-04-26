package com.lightweave.link.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.ListItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.lightweave.link.data.AppDependencies
import com.lightweave.link.model.AppEntry
import com.lightweave.link.model.Environment
import com.lightweave.link.viewmodel.HomeViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(onAppSelected: (String) -> Unit) {
    val vm: HomeViewModel = viewModel { HomeViewModel(AppDependencies.repository) }
    val apps by vm.apps.collectAsStateWithLifecycle()

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("LightWeave Link") })
        }
    ) { innerPadding ->
        if (apps.isEmpty()) {
            Box(
                modifier = Modifier.fillMaxSize().padding(innerPadding),
                contentAlignment = Alignment.Center
            ) {
                Text("No apps registered.", style = MaterialTheme.typography.bodyMedium)
            }
        } else {
            LazyColumn(
                contentPadding = PaddingValues(
                    top = innerPadding.calculateTopPadding(),
                    bottom = innerPadding.calculateBottomPadding()
                )
            ) {
                items(apps, key = { it.packageId }) { app ->
                    AppListItem(app = app, onClick = { onAppSelected(app.packageId) })
                }
            }
        }
    }
}

@Composable
private fun AppListItem(app: AppEntry, onClick: () -> Unit) {
    ListItem(
        headlineContent = { Text(app.name) },
        supportingContent = { Text(app.packageId, style = MaterialTheme.typography.bodySmall) },
        trailingContent = { EnvironmentBadge(app.environment) },
        modifier = Modifier.clickable(onClick = onClick),
    )
    HorizontalDivider()
}

@Composable
private fun EnvironmentBadge(environment: Environment) {
    val color = when (environment) {
        Environment.Staging -> MaterialTheme.colorScheme.tertiary
        Environment.Production -> MaterialTheme.colorScheme.outline
    }
    Surface(
        shape = RoundedCornerShape(4.dp),
        color = color.copy(alpha = 0.12f),
        border = androidx.compose.foundation.BorderStroke(1.dp, color),
    ) {
        Text(
            text = environment.name,
            style = MaterialTheme.typography.labelSmall,
            color = color,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
        )
    }
}
