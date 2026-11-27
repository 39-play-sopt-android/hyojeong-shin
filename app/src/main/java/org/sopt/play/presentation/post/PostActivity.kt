package org.sopt.play.presentation.post

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.ui.Modifier
import org.sopt.play.ui.theme.PlaySoptTheme

class PostActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PlaySoptTheme() {
                PostScreen(
                    state = PostUiState(),
                    modifier = Modifier
                )
            }
        }
    }
}