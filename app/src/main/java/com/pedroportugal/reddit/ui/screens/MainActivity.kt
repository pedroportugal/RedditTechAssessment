package com.pedroportugal.reddit.ui.screens

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.animation.ExperimentalAnimationApi
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.captionBar
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.systemBars
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.navigation.compose.rememberNavController
import com.pedroportugal.reddit.navigation.AppNavGraph
import com.pedroportugal.reddit.navigation.navigate
import com.pedroportugal.core.navigation.entities.NavEvent
import com.pedroportugal.core.ui.theme.DemoAppTheme
import com.pedroportugal.core.ui.widgets.TopAppBar
import com.ramcosta.composedestinations.DestinationsNavHost
import com.ramcosta.composedestinations.animations.defaults.RootNavGraphDefaultAnimations
import com.ramcosta.composedestinations.animations.rememberAnimatedNavHostEngine
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch


@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    private val viewModel: MainViewModel by viewModels()

    @OptIn(ExperimentalAnimationApi::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()
        setContent {
            val lifecycleOwner = LocalLifecycleOwner.current

            val navController = rememberNavController()
            val scope = rememberCoroutineScope()

            DisposableEffect(lifecycleOwner) {
                val observer = LifecycleEventObserver { _, event ->
                    when (event) {
                        Lifecycle.Event.ON_CREATE -> {
                            viewModel.navEvent.observe(lifecycleOwner) { navEvent ->
                                scope.launch {
                                    when (navEvent) {
                                        is NavEvent.NavigateToUrl -> {
                                            startActivity(
                                                Intent(
                                                    Intent.ACTION_VIEW,
                                                    Uri.parse(navEvent.url)
                                                )
                                            )
                                        }

                                        is NavEvent.NavigateToCoords -> {
                                            startActivity(
                                                Intent(
                                                    Intent.ACTION_VIEW,
                                                    Uri.parse(viewModel.buildMapsUrl(navEvent))
                                                )
                                            )
                                        }

                                        else ->  navController.navigate(navEvent = navEvent)
                                    }
                                }
                            }
                        }

                        else -> {
                        }
                    }
                }
                lifecycleOwner.lifecycle.addObserver(observer)

                onDispose {
                    lifecycleOwner.lifecycle.removeObserver(observer)
                }
            }

            DemoAppTheme {
                Scaffold(
                    contentWindowInsets = WindowInsets.systemBars,
                    modifier = Modifier.fillMaxSize(),
                    containerColor = MaterialTheme.colorScheme.background,
                    topBar = {
                        TopAppBar()
                    },
                ) { innerPadding ->
                    val navHostEngine = rememberAnimatedNavHostEngine(
                        rootDefaultAnimations = RootNavGraphDefaultAnimations(
                            enterTransition = { fadeIn(animationSpec = tween(300)) },
                            exitTransition = { fadeOut(animationSpec = tween(300)) },
                        )
                    )

                    DestinationsNavHost(
                        navController = navController,
                        navGraph = AppNavGraph,
                        modifier = Modifier
                            .padding(top = innerPadding.calculateTopPadding())
                            .consumeWindowInsets(innerPadding),
                        engine = navHostEngine,
                    )
                }
            }
        }
    }
}