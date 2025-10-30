package com.horizon.androidblogs.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import com.horizon.androidblogs.ui.blog_content.BlogContentScreen
import com.horizon.androidblogs.ui.blog_list.BlogListScreen
import com.horizon.androidblogs.ui.viewmodel.BlogContentViewModel
import com.horizon.androidblogs.ui.viewmodel.BlogListViewModel
import org.koin.androidx.compose.koinViewModel

@Composable
fun NavGraph(navController: NavHostController) {

    NavHost(
        navController = navController,
        startDestination = Route.BlogListScreen
    ) {
        composable<Route.BlogListScreen> {
            val viewModel = koinViewModel<BlogListViewModel>()
            val state by viewModel.state.collectAsStateWithLifecycle()
            BlogListScreen(
                state,
                viewModel.events,
                onBlogCardClick = { id ->
                    navController.navigate(Route.BlogContentScreen(id))
                }
            )
        }
        composable<Route.BlogContentScreen> {
            val vm = koinViewModel<BlogContentViewModel>()
            val state by vm.state.collectAsStateWithLifecycle()
            BlogContentScreen(
                state = state,
                onBackClick = { navController.navigateUp() },
                onAction = vm::onAction
            )
        }
    }

}