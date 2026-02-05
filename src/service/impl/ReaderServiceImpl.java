package service.impl;

import database.Database;
import model.Library;
import model.Reader;
import service.ReaderService;

import java.util.List;

public class ReaderServiceImpl implements ReaderService {
    @Override
    public void saveReader(Reader reader) {
        Database.readers.add(reader);
    }

    @Override
    public List<Reader> getAllReaders() {
        return Database.readers;
    }

    @Override
    public Reader getReaderById(long id) {
        for (Reader reader: Database.readers) {
            if (reader.getId() == id) {
                return reader;
            }
        }
        return null;
    }

    @Override
    public Reader updateReader(long id, Reader newReader) {
        for (Reader reader: Database.readers) {
            if (reader.getId()==id) {
                reader.setId(id);
                reader.setFullName(newReader.getFullName());
                reader.setEmail(newReader.getEmail());
                reader.setPhoneNumber(newReader.getPhoneNumber());
                reader.setGender(newReader.getGender());
                return reader;
            }
        }
        return null;
    }

    @Override
    public void assignReaderToLibrary(long readerId, long libraryId) {
        for (Library library: Database.libraries) {
            if (library.getId()==libraryId) {
                for (Reader reader: Database.readers) {
                    if (reader.getId()==readerId) {
                        library.getReaders().add(reader);
                    }
                }
            }
        }
    }
}
