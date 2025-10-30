package com.horizon.androidblogs

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.navigation.compose.rememberNavController
import com.horizon.androidblogs.di.koinMainModule
import com.horizon.androidblogs.domain.model.Blog
import com.horizon.androidblogs.ui.blog_list.BlogListScreen
import com.horizon.androidblogs.ui.blog_list.BlogListState
import com.horizon.androidblogs.ui.navigation.NavGraph
import com.horizon.androidblogs.ui.theme.AndroidBlogsTheme
import com.horizon.androidblogs.ui.viewmodel.BlogListViewModel
import org.koin.androidx.compose.koinViewModel

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        installSplashScreen()
        enableEdgeToEdge()
        setContent {
            AndroidBlogsTheme {
                val viewMode = koinViewModel<BlogListViewModel>()
                val navController = rememberNavController()

                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    NavGraph(navController)
                }
            }
        }
    }
}
