package com.maheswara660.infostream

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.animation.Crossfade
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.maheswara660.infostream.data.model.Article
import com.maheswara660.infostream.ui.screens.DetailScreen
import com.maheswara660.infostream.ui.screens.HomeScreen
import com.maheswara660.infostream.ui.theme.InfoStreamTheme
import com.maheswara660.infostream.ui.viewmodel.NewsViewModel

sealed interface Screen {
    object Home : Screen
    data class Detail(val article: Article) : Screen
}

class MainActivity : ComponentActivity() {
    private val viewModel: NewsViewModel by viewModels { NewsViewModel.Factory }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            InfoStreamTheme {
                var currentScreen by remember { mutableStateOf<Screen>(Screen.Home) }

                Crossfade(targetState = currentScreen, label = "ScreenTransition") { screen ->
                    when (screen) {
                        is Screen.Home -> {
                            HomeScreen(
                                viewModel = viewModel,
                                onArticleClick = { article ->
                                    currentScreen = Screen.Detail(article)
                                }
                            )
                        }
                        is Screen.Detail -> {
                            DetailScreen(
                                article = screen.article,
                                onBackClick = {
                                    currentScreen = Screen.Home
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}