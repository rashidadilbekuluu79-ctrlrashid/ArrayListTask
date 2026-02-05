package model;

import enums.Genre;

public class Book {
    private long id;
    private String name;
    private String author;
    private Genre genre;

    public Book() {
    }

    public Book(long id, String name, String author, Genre genre) {
        this.id = id;
        this.name = name;
        this.author = author;
        this.genre = genre;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public Genre getGenre() {
        return genre;
    }

    public void setGenre(Genre genre) {
        this.genre = genre;
    }

    @Override
    public String toString() {
        return " Book " +
                "\nid= " + id +
                "\nname= " + name +
                "\nauthor= " + author +
                "\ngenre= " + genre +
                '\n';
    }
}
