package com.example.arkamorickmortychallenge.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.arkamorickmortychallenge.ui.components.CharacterRow
import com.example.arkamorickmortychallenge.ui.state.UiState
import com.example.arkamorickmortychallenge.ui.vm.CharactersViewModel


@Composable
fun CharactersScreen(
    vm: CharactersViewModel,
    innerPadding: PaddingValues
) {
    val state by vm.state.collectAsState()

    when (val s = state) {
        UiState.Loading -> {
            Box(
                Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                contentAlignment = Alignment.Center,
                ) {
                CircularProgressIndicator()
            }
        }

        is UiState.Success -> {
            if (s.isRefreshing){
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.TopCenter
                ) {
                    CircularProgressIndicator(modifier = Modifier.padding(top = 8.dp))
                }
            }
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(
                    start = 12.dp,
                    end = 12.dp,
                    top = innerPadding.calculateTopPadding() + 8.dp,
                    bottom = innerPadding.calculateBottomPadding() + 12.dp
                )

            ) {
                items(
                    items = s.data,
                    key = { it.id }
                ) { item ->
                    CharacterRow(character = item)
                    Spacer(modifier = Modifier.height(8.dp))
                }
            }
        }

        is UiState.Error -> {
            Box(
                Modifier
                    .fillMaxSize()
                    .padding(
                        top = innerPadding.calculateTopPadding(),
                        bottom = innerPadding.calculateBottomPadding()
                    ),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center,
                    modifier = Modifier.padding(horizontal = 24.dp)
                    ) {
                    Text(s.message)
                    Spacer(Modifier.height(12.dp))
                    Button(onClick = { vm.load() }) {
                        Text("Retry")
                    }
                }
            }
        }
    }
}
