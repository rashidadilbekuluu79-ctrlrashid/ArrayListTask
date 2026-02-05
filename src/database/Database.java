package database;

import model.Library;
import model.Reader;

import java.util.ArrayList;
import java.util.List;

public class Database {
    public static long libraryCounter = 0;
    public static long bookCounter = 0;
    public static long readerCounter = 0;

    public static List<Library> libraries = new ArrayList<>();

    public static List<Reader> readers = new ArrayList<>();

    public static long libraryId () {
        return ++libraryCounter;
    }

    public static long bookId () {
        return ++bookCounter;
    }

    public static long readerId () {
        return ++readerCounter;
    }
}
