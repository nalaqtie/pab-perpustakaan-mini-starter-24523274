package id.uii.pab.perpustakaanmini.data

import id.uii.pab.perpustakaanmini.model.Book
import kotlinx.coroutines.delay

class BookRepository {
    suspend fun getBooks(): List<Book> {
        delay(1000L)
        return dummyBooks
    }
}
