package com.example.arkamorickmortychallenge

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import com.example.arkamorickmortychallenge.data.network.NetworkModule
import com.example.arkamorickmortychallenge.data.repository.CharactersRepository
import com.example.arkamorickmortychallenge.ui.screens.CharactersScreen
import com.example.arkamorickmortychallenge.ui.screens.CharactersScreenScaffold
import com.example.arkamorickmortychallenge.ui.vm.CharactersViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val repo = CharactersRepository(NetworkModule.api)
        val vm = CharactersViewModel(repo, applicationContext)

        setContent {
            MaterialTheme {
                CharactersScreenScaffold(vm)
            }
        }
    }
}
