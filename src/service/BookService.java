package service;

import model.Book;

import java.util.List;

public interface BookService {

    Book saveBook(long libraryId, Book book);

    List<Book> getAllBook(long libraryId);

    Book getBookById(long libraryId,long bookId);

    String deleteBook(long libraryId,long bookId);

    void cleaBookByLibraryId(long libraryId);

}
