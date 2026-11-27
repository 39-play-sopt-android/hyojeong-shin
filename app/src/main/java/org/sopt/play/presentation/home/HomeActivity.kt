package org.sopt.play.presentation.home

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import org.sopt.play.ui.theme.PlaySoptTheme
import kotlin.getValue


class HomeActivity : ComponentActivity() {
    private val homeViewModel by viewModels<HomeViewModel>()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PlaySoptTheme() {
                val state by homeViewModel.state.collectAsStateWithLifecycle()
                HomeScreen(state = state,
                    onMenuClick = homeViewModel::onMenuClick,
                    onChipClick = homeViewModel::onChipClick,
                    onLikeClick = homeViewModel::onLikeClick
                    )
            }
        }
    }
}

