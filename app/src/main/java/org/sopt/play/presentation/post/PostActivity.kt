package org.sopt.play.presentation.post

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import org.sopt.play.ui.theme.PlaySoptTheme

class PostActivity : ComponentActivity() {
    private val postViewModel: PostViewModel by viewModels()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PlaySoptTheme() {
                val state by postViewModel.state.collectAsStateWithLifecycle()
                PostScreen(
                    state = state,
                    titleState = postViewModel.titleState,
                    contentState = postViewModel.contentState,
                    onSearchTextChange = postViewModel::onSearchTextChange,
                    onAddClick = postViewModel::showBottomSheet,
                    onDismissBottomSheet = postViewModel::hideBottomSheet,
                )
            }
        }
    }
}