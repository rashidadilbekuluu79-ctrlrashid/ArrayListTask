package service.impl;

import database.Database;
import model.Library;
import service.LibraryService;

import java.util.List;

public class LibraryServiceImpl implements LibraryService {
    @Override
    public void saveLibrary(List<Library> libraries) {
        Database.libraries.addAll(libraries);
    }

    @Override
    public List<Library> getAllLibrary() {
        return Database.libraries;
    }

    @Override
    public Library getLibraryById(long id) {
        for (Library library: Database.libraries) {
            if (library.getId()==id) {
                return library;
            }
        }
        return null;
    }

    @Override
    public Library updateLibrary(long id, Library newLibrary) {
        for (Library l: Database.libraries) {
            if (l.getId()==id) {
                l.setId(id);
                l.setName(newLibrary.getName());
                l.setAddress(newLibrary.getAddress());
                l.setBooks(newLibrary.getBooks());
                l.setReaders(newLibrary.getReaders());
                return newLibrary;
            }
        }
        return null;
    }

    @Override
    public String deleteLibrary(long id) {
        for (Library library: Database.libraries) {
            if (library.getId() == id) {
                Database.libraries.remove(library);
                return "Успешно удалено";
            }
        }
        return "";
    }
}
