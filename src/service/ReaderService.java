package service;

import model.Reader;

import java.util.List;

public interface ReaderService {

    void saveReader(Reader reader);

    List<Reader> getAllReaders();

    Reader getReaderById(long id);

    Reader updateReader(long id,Reader newReader);

    void assignReaderToLibrary(long readerId,long libraryId);

}
