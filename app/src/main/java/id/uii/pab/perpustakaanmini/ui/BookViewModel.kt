package id.uii.pab.perpustakaanmini.ui

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import id.uii.pab.perpustakaanmini.data.BookRepository
import id.uii.pab.perpustakaanmini.model.Book
import kotlinx.coroutines.launch

class BookViewModel(
    private val repository: BookRepository = BookRepository()
) : ViewModel() {

    var isLoading by mutableStateOf(false)
        private set

    var books by mutableStateOf<List<Book>>(emptyList())
        private set

    fun loadBooks() {
        if (books.isNotEmpty()) return
        isLoading = true
        viewModelScope.launch {
            books = repository.getBooks()
            isLoading = false
        }
    }

    fun getBookById(id: Int): Book? {
        return books.firstOrNull { it.id == id }
    }
}
