package org.sopt.play.presentation.home.component

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import org.sopt.play.R
import org.sopt.play.presentation.HomeCategory
import org.sopt.play.presentation.home.products
import org.sopt.play.ui.theme.SoptColor
import org.sopt.play.ui.theme.SoptTypography

@Composable
fun HomeProductGrid(
    selectedChip: String,
    onChipClick: (String) -> Unit,
    likedProducts: Set<Int>,
    onLikeClick: (Int) -> Unit
) {


    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(15.dp)
    ) {
        item (span = { GridItemSpan(maxLineSpan)}) {
            HomeBanner()
        }

        item (span = { GridItemSpan(maxLineSpan)}) {
            HomeCategory(
                selectedChip = selectedChip,
                onChipClick = onChipClick
            )
        }

        items(products.size) { index ->
            val isLiked = index in likedProducts

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(176f / 315f)
            ) {
                Box(
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Image(
                        painter = painterResource(products[index].image),
                        contentDescription = null,
                        modifier = Modifier
                            .fillMaxWidth()
                            .aspectRatio(176f / 220f),
                        contentScale = ContentScale.FillBounds
                    )
                    IconButton(
                        onClick = { onLikeClick(index) },
                        modifier = Modifier
                            .align(Alignment.BottomEnd)
                            .padding(8.dp)
                    ) {
                        Icon(
                            painter = painterResource(
                                if (isLiked) R.drawable.ic_favorite_fill
                                else R.drawable.ic_favorite
                            ),
                            contentDescription = if (isLiked) "좋아요 취소" else "좋아요",
                            tint = Color.Unspecified
                        )
                    }
                }
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 8.dp)
                        .padding(top=12.dp, bottom=20.dp)
                ) {
                    Text(
                        products[index].shop,
                        color = SoptColor.Black,
                        style = SoptTypography.m14)
                    Text(
                        products[index].name,
                        color = SoptColor.Black,
                        style = SoptTypography.r14,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis)
                }

            }
        }
    }
}