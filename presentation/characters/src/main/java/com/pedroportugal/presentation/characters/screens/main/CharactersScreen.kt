package com.pedroportugal.presentation.characters.screens.main

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.paging.LoadState
import androidx.paging.compose.LazyPagingItems
import androidx.paging.compose.collectAsLazyPagingItems
import coil3.compose.SubcomposeAsyncImage
import com.pedroportugal.core.network.entities.ErrorReason
import com.pedroportugal.core.network.entities.parseMessage
import com.pedroportugal.core.ui.widgets.RetryButton
import com.pedroportugal.domain.character.entities.Character
import com.ramcosta.composedestinations.annotation.Destination
import com.ramcosta.composedestinations.annotation.RootNavGraph

@RootNavGraph(true)
@Destination
@Composable
fun CharactersScreen(
    viewModel: CharactersScreenViewModel = hiltViewModel()
) {
    val context = LocalContext.current
    val state: LazyPagingItems<Character> = viewModel.state.collectAsLazyPagingItems()

    LaunchedEffect(Unit) {
        viewModel.setupTopAppBar()
    }

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn{
            item { Spacer(modifier = Modifier.height(8.dp)) }
            items(state.itemCount) { index ->
                CharacterItem(
                    item = state[index],
                    onItemClicked = viewModel::onItemClicked
                )
                Spacer(modifier = Modifier.height(8.dp))
            }
            state.apply {
                when {
                    loadState.refresh is LoadState.Loading -> {
                        item {
                            Box(
                                modifier = Modifier.fillParentMaxSize(),
                                contentAlignment = Alignment.Center,
                            ) {
                                CircularProgressIndicator(
                                    modifier = Modifier.padding(top = 10.dp),
                                    color = MaterialTheme.colorScheme.tertiary
                                )
                            }
                        }
                    }

                    loadState.refresh is LoadState.Error -> {
                        val error = (state.loadState.refresh as LoadState.Error).error as? ErrorReason
                        item {
                            RetryButton(
                                modifier = Modifier.fillParentMaxSize(),
                                message = error?.parseMessage(context).orEmpty(),
                                onClickRetry = { retry() })
                        }
                    }

                    loadState.append is LoadState.Loading -> {
                        item {
                            CircularProgressIndicator(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(top = 10.dp, bottom = 20.dp)
                                    .wrapContentWidth(Alignment.CenterHorizontally),
                                color = MaterialTheme.colorScheme.tertiary
                            )
                        }
                    }

                    loadState.append is LoadState.Error -> {
                        val error = (state.loadState.append as LoadState.Error).error as? ErrorReason
                        item {
                            RetryButton(
                                modifier = Modifier.fillMaxWidth(),
                                message = error?.parseMessage(context).orEmpty(),
                                onClickRetry = { retry() },
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun CharacterItem(
    item: Character?,
    onItemClicked: (Character) -> Unit
) {
    Row(
        modifier = Modifier
            .height(80.dp)
            .fillMaxWidth()
            .padding(horizontal = 8.dp)
            .background(
                color = MaterialTheme.colorScheme.tertiary,
                shape = RoundedCornerShape(8.dp),
            )
            .clickable {
                item?.let {
                    onItemClicked(it)
                }
            },
        verticalAlignment = Alignment.CenterVertically,
    ) {
        item?.image?.let {
            SubcomposeAsyncImage(
                model = it,
                contentDescription = "${item.name} image",
                loading = {
                    Box(
                        modifier = Modifier.size(80.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator(
                            modifier = Modifier.size(40.dp),
                            color = MaterialTheme.colorScheme.secondary
                        )
                    }
                },
                error = {

                },
                success = { state ->
                    Image(
                        modifier = Modifier
                            .clip(
                                shape = RoundedCornerShape(
                                    topStart = 8.dp,
                                    bottomStart = 8.dp,
                                    topEnd = 0.dp,
                                    bottomEnd = 0.dp
                                ),
                            )
                            .size(80.dp),
                        painter = state.painter,
                        contentDescription = "${item.name} image",
                        contentScale = ContentScale.Crop,
                    )
                }
            )
        }

        Column(
            modifier = Modifier
                .weight(1f)
                .padding(10.dp),
        ) {
            Text(
                text = item?.name.orEmpty(),
                modifier = Modifier.padding(bottom = 10.dp),
                color = MaterialTheme.colorScheme.secondary,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = FontWeight.Bold
            )

            Row (
                verticalAlignment = Alignment.CenterVertically
            ){
                item?.species?.let {
                    Text(
                        text = it,
                        color = MaterialTheme.colorScheme.secondary,
                        style = MaterialTheme.typography.bodyLarge,
                        fontWeight = FontWeight.Bold
                    )
                }

                item?.status?.let {
                    Text(
                        text = " ($it)",
                        color = MaterialTheme.colorScheme.primary,
                        style = MaterialTheme.typography.bodyLarge,
                        fontWeight = FontWeight.ExtraBold
                    )
                }
            }
        }
    }
}