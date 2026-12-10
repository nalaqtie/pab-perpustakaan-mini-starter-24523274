package id.uii.pab.perpustakaanmini

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import id.uii.pab.perpustakaanmini.ui.BookDetailScreen
import id.uii.pab.perpustakaanmini.ui.BookListScreen
import id.uii.pab.perpustakaanmini.ui.BookViewModel
import id.uii.pab.perpustakaanmini.ui.theme.AppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AppTheme {
                PerpustakaanApp()
            }
        }
    }
}

@Composable
fun PerpustakaanApp() {
    val navController = rememberNavController()
    val viewModel: BookViewModel = viewModel()

    NavHost(navController = navController, startDestination = "list") {
        composable("list") {
            LaunchedEffect(Unit) {
                viewModel.loadBooks()
            }

            BookListScreen(
                books = viewModel.books,
                isLoading = viewModel.isLoading,
                onBookClick = { id ->
                    navController.navigate("detail/$id")
                }
            )
        }

        composable("detail/{bookId}") { backStackEntry ->
            val bookId = backStackEntry.arguments
                ?.getString("bookId")
                ?.toIntOrNull() ?: 0

            BookDetailScreen(
                book = viewModel.getBookById(bookId),
                onBack = { navController.popBackStack() }
            )
        }
    }
}
