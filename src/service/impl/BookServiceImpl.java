package service.impl;

import database.Database;
import model.Book;
import model.Library;
import service.BookService;

import java.util.List;

public class BookServiceImpl implements BookService {
    @Override
    public Book saveBook(long libraryId, Book book) {
        for (Library library: Database.libraries) {
            if (library.getId()==libraryId) {
                 library.getBooks().add(book);
                 return book;
            }
        }
        return null;
    }

    @Override
    public List<Book> getAllBook(long libraryId) {
        for (Library library: Database.libraries) {
            if (library.getId()==libraryId) {
                return library.getBooks();
            }
        }
        return List.of();
    }

    @Override
    public Book getBookById(long libraryId, long bookId) {
        for (Library library: Database.libraries) {
            if (library.getId()==libraryId) {
                for (Book book: library.getBooks()) {
                    if (book.getId()==bookId) {
                        return book;
                    }
                }
            }
        }
        return null;
    }

    @Override
    public String deleteBook(long libraryId, long bookId) {
       for (Library library: Database.libraries) {
           if (library.getId()==libraryId) {
               for (Book book: library.getBooks()) {
                   library.getBooks().remove(book);
                   return "Успешно удалено";
               }
           }
       }
        return "";
    }

    @Override
    public void cleaBookByLibraryId(long libraryId) {
        for (Library library: Database.libraries) {
            if (library.getId()==libraryId) {
                library.getBooks().clear();
            }
        }
    }
}
