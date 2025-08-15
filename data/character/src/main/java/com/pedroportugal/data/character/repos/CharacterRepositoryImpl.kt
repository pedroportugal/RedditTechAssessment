package com.pedroportugal.data.character.repos

import androidx.paging.Pager
import androidx.paging.PagingConfig
import com.pedroportugal.data.character.repos.paging.CharactersPagingSource
import com.pedroportugal.domain.character.abstractions.CharacterDataSource
import com.pedroportugal.domain.character.abstractions.CharacterRepository
import javax.inject.Inject

internal class CharacterRepositoryImpl @Inject constructor(
    private val characterDataSource: CharacterDataSource,
) : CharacterRepository {

    companion object {
        private const val DEFAULT_PAGE_SIZE = 20
    }

    override fun getAll() = Pager(
        config = PagingConfig(pageSize = DEFAULT_PAGE_SIZE, prefetchDistance = 1),
        pagingSourceFactory = {
            CharactersPagingSource(
                characterDataSource = characterDataSource,
            )
        }
    ).flow
}