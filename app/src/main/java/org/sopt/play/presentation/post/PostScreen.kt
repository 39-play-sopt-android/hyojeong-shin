package org.sopt.play.presentation.post

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import org.sopt.play.R
import org.sopt.play.ui.theme.PlaySoptTheme
import org.sopt.play.ui.theme.SoptColor

@Composable
fun PostScreen(
    state: PostUiState,
    titleState: TextFieldState,
    contentState: TextFieldState,
    onSearchTextChange: (String) -> Unit,
    onAddClick: () -> Unit,
    onDismissBottomSheet: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = SoptColor.White,
        floatingActionButton = {
            Icon(
                painter = painterResource(R.drawable.floatingbutton),
                contentDescription = null,
                modifier = Modifier
                    .size(28.dp)
                    .clickable(onClick = onAddClick)
                )
            }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .padding(horizontal = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            PostSearchTextField(
                value = state.searchText,
                onValueChange = onSearchTextChange
            )

            LazyColumn(
                modifier = Modifier,
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(
                    items = state.posts,
                    key ={it.id}
                ) { post ->
                    PostCard(post = post)
                }
            }

        }
    }
    if (state.isBottomSheetVisible) {
        PostBottomSheet(
            titleState = titleState,
            contentState = contentState,
            onDismissRequest = onDismissBottomSheet,
        )
    }
}

@Preview
@Composable
private fun PostScreenPreview() {
    PlaySoptTheme() {
        PostScreen(
            state = PostUiState(
                isBottomSheetVisible = true
            ),
            titleState = TextFieldState(),
            contentState = TextFieldState(),
            onSearchTextChange = {},
            onAddClick = {},
            onDismissBottomSheet = {},
        )
    }
}
