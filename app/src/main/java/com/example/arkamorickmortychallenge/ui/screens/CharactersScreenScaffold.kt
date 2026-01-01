package com.example.arkamorickmortychallenge.ui.screens

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.arkamorickmortychallenge.ui.state.UiState
import com.example.arkamorickmortychallenge.ui.vm.CharactersViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CharactersScreenScaffold(vm: CharactersViewModel) {
    val snackbarHostState = remember { SnackbarHostState() }
    val state by vm.state.collectAsState()

    LaunchedEffect(Unit) {
        vm.events.collect { msg ->
            snackbarHostState.showSnackbar(msg)
        }
    }

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) },
        topBar = {
            TopAppBar(
                title = { Text("Rick & Morty Characters") },
                actions = {
                    if (state is UiState.Success && (state as UiState.Success).isRefreshing){
                        CircularProgressIndicator(
                            strokeWidth = 2.dp,
                            modifier = Modifier.padding(end = 12.dp)
                        )
                    } else {
                        TextButton(onClick = {vm.load()}) {
                            Text("Refresh")
                        }
                    }
                }
            )
        }
    ) { innerPadding ->
        CharactersScreen(
            vm = vm,
            innerPadding = innerPadding
        )
    }
}
