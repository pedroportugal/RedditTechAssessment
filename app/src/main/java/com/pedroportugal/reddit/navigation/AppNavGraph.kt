package com.pedroportugal.reddit.navigation

import com.pedroportugal.presentation.characters.RickMortyCharactersNavGraph
import com.ramcosta.composedestinations.spec.DestinationSpec
import com.ramcosta.composedestinations.spec.NavGraphSpec
import com.ramcosta.composedestinations.spec.Route

internal object AppNavGraph : NavGraphSpec by NavGraph(
    route = "app",
    startRoute = RickMortyCharactersNavGraph,
    nestedNavGraphs = listOf(RickMortyCharactersNavGraph)
)

internal data class NavGraph(
    override val route: String,
    override val startRoute: Route,
    val destinations: List<DestinationSpec<*>> = emptyList(),
    override val nestedNavGraphs: List<NavGraphSpec> = emptyList()
) : NavGraphSpec {

    override val destinationsByRoute: Map<String, DestinationSpec<*>> =
        destinations.associateBy { it.route }
}