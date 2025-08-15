package com.pedroportugal.data.character.repos.paging

import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.pedroportugal.core.network.entities.ErrorReason
import com.pedroportugal.domain.character.abstractions.CharacterDataSource
import com.pedroportugal.domain.character.entities.Character
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.withContext

class CharactersPagingSource(
    private val characterDataSource: CharacterDataSource,
) : PagingSource<Int, Character>() {

    override fun getRefreshKey(state: PagingState<Int, Character>): Int? {
        return state.anchorPosition
    }

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, Character> {
        val currentPage = params.key ?: 1

        try {
            val response = withContext(Dispatchers.IO) {
                characterDataSource.getAll(page = currentPage)
            }

            val body = response.body()
            return when {
                // All good, return success with transformed body
                response.isSuccessful && body != null -> {
                    LoadResult.Page(
                        data = body.items.orEmpty(),
                        prevKey = if (currentPage == 1) {
                            null
                        } else {
                            currentPage - 1
                        },
                        nextKey = if (body.items?.isNotEmpty() == true) {
                            currentPage + 1
                        } else {
                            null
                        }
                    )
                }

                // Any other error, return error with unspecified reason
                else -> {
                    LoadResult.Error(ErrorReason.LoadFailed)
                }
            }
        } catch (e: Exception) {
            e.printStackTrace()
            return LoadResult.Error(ErrorReason.NetworkConnection)
        }
    }
}
