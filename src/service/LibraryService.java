package service;

import model.Library;

import java.util.List;

public interface LibraryService {

    void saveLibrary(List<Library> libraries);

    List<Library> getAllLibrary();

    Library getLibraryById(long id);

    Library updateLibrary(long id, Library newLibrary);

    String deleteLibrary(long id);


}
