import database.Database;
import enums.Gender;
import enums.Genre;
import exeption.ExceptionsProcessing;
import model.Book;
import model.Library;
import model.Reader;
import service.impl.BookServiceImpl;
import service.impl.LibraryServiceImpl;
import service.impl.ReaderServiceImpl;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final LibraryServiceImpl libraryService = new LibraryServiceImpl();
    private static final BookServiceImpl bookService = new BookServiceImpl();
    private static final ReaderServiceImpl readerService = new ReaderServiceImpl();

    public static void main(String[] args) {
        while (true) {
            try {
                System.out.println("""
                        \n========= ГЛАВНОЕ МЕНЮ =========
                        1. Управление Библиотеками
                        2. Управление Книгами
                        3. Управление Читателями
                        0. Выход
                        """);
                System.out.print("Выберите категорию: ");
                String choice = scanner.nextLine();

                switch (choice) {
                    case "1" -> libraryManagement();
                    case "2" -> bookManagement();
                    case "3" -> readerManagement();
                    case "0" -> {
                        System.out.println("Программа завершена.");
                        return;
                    }
                    default -> System.out.println("Неверный выбор, попробуйте снова.");
                }
            } catch (Exception e) {
                System.err.println("Ошибка в главном меню: " + e.getMessage());
            }
        }
    }

    private static void libraryManagement() {
        System.out.println("""
                --- Меню Библиотек ---
                1. Добавить библиотеки
                2. Показать все библиотеки
                3. Найти по ID
                4. Обновить по ID
                5. Удалить библиотеку
                """);
        System.out.print("Выберите категорию: ");
        String choice = scanner.nextLine();
        try {
            switch (choice) {
                case "1" -> {
                    System.out.print("Сколько библиотек добавить: ");
                    int number = Integer.parseInt(scanner.nextLine()); // Безопасный ввод числа
                    List<Library> libraries = new ArrayList<>();
                    for (int i = 0; i < number; i++) {
                        Library lib = new Library();
                        lib.setId(Database.libraryId());
                        System.out.println("Заполнение библиотеки №" + (i + 1));
                        System.out.print("Название: ");
                        lib.setName(scanner.nextLine());
                        System.out.print("Адрес: ");
                        lib.setAddress(scanner.nextLine());
                        lib.setBooks(new ArrayList<>());
                        lib.setReaders(new ArrayList<>());
                        libraries.add(lib);
                    }
                    libraryService.saveLibrary(libraries);
                    System.out.println("Библиотеки успешно сохранены!");
                }
                case "2" -> libraryService.getAllLibrary().forEach(System.out::println);
                case "3" -> {
                    System.out.print("Введите ID: ");
                    long id = Long.parseLong(scanner.nextLine());
                    System.out.println(libraryService.getLibraryById(id));
                }
                case "4" -> {
                    System.out.print("Введите ID для обновления: ");
                    long id = Long.parseLong(scanner.nextLine());
                    Library lib = new Library();
                    System.out.print("Новое название: ");
                    lib.setName(scanner.nextLine());
                    System.out.print("Новый адрес: ");
                    lib.setAddress(scanner.nextLine());
                    System.out.println(libraryService.updateLibrary(id, lib));
                }
                case "5" -> {
                    System.out.print("ID для удаления: ");
                    long id = Long.parseLong(scanner.nextLine());
                    System.out.println(libraryService.deleteLibrary(id));
                }
            }
        } catch (NumberFormatException e) {
            System.out.println("Ошибка: Нужно вводить только числа!");
        } catch (ExceptionsProcessing e) {
            System.out.println("Ошибка сервиса: " + e.getMessage());
        }
    }

    private static void bookManagement() {
        System.out.println("""
                --- Меню Книг ---
                1. Добавить книгу в библиотеку
                2. Показать все книги библиотеки
                3. Получить книгу по ID
                4. Удалить книгу
                5. Очистить все книги в библиотеке
                """);
        System.out.print("Выберите категорию: ");
        String choice = scanner.nextLine();
        try {
            System.out.print("Введите ID библиотеки: ");
            long libId = Long.parseLong(scanner.nextLine());

            switch (choice) {
                case "1" -> {
                    Book book = new Book();
                    book.setId(Database.bookId());
                    System.out.print("Название книги: ");
                    book.setName(scanner.nextLine());
                    System.out.print("Автор: ");
                    book.setAuthor(scanner.nextLine());
                    book.setGenre(genre()); 
                    bookService.saveBook(libId, book);
                }
                case "2" -> bookService.getAllBook(libId).forEach(System.out::println);
                case "3" -> {
                    System.out.print("Введите ID книги: ");
                    long bookId = Long.parseLong(scanner.nextLine());
                    System.out.println(bookService.getBookById(libId, bookId));
                }
                case "4" -> {
                    System.out.print("Введите ID книги для удаления: ");
                    long bookId = Long.parseLong(scanner.nextLine());
                    System.out.println(bookService.deleteBook(libId, bookId));
                }
                case "5" -> {
                    bookService.cleaBookByLibraryId(libId);
                    System.out.println("Библиотека очищена от книг.");
                }
            }
        } catch (Exception e) {
            System.out.println("Внимание: " + e.getMessage());
        }
    }

    private static void readerManagement() {
        System.out.println("""
                \n--- Меню Читателей ---
                1. Сохранить читателя
                2. Показать всех
                3. Получить по ID
                4. Обновить по ID
                5. Назначить к библиотеке
                """);
        String choice = scanner.nextLine();
        try {
            switch (choice) {
                case "1" -> {
                    Reader r = new Reader();
                    r.setId(Database.readerId());
                    System.out.print("ФИО: ");
                    r.setFullName(scanner.nextLine());
                    System.out.print("Email: ");
                    r.setEmail(scanner.nextLine());
                    System.out.print("Номер телефона: ");
                    r.setPhoneNumber(scanner.nextLine());
                    r.setGender(gender());
                    readerService.saveReader(r);
                }
                case "2" -> readerService.getAllReaders().forEach(System.out::println);
                case "3" -> {
                    System.out.print("ID читателя: ");
                    long id = Long.parseLong(scanner.nextLine());
                    System.out.println(readerService.getReaderById(id));
                }
                case "4" -> {
                    System.out.print("Введите ID для обновления: ");
                    long rId = Long.parseLong(scanner.nextLine());
                    Reader r = new Reader();
                    System.out.print("ФИО: ");
                    r.setFullName(scanner.nextLine());
                    System.out.print("Email: ");
                    r.setEmail(scanner.nextLine());
                    System.out.print("Номер телефона: ");
                    r.setPhoneNumber(scanner.nextLine());
                    r.setGender(gender());
                    System.out.println(readerService.updateReader(rId, r));
                }
                case "5" -> {
                    System.out.print("ID читателя: ");
                    long rId = Long.parseLong(scanner.nextLine());
                    System.out.print("ID библиотеки: ");
                    long lId = Long.parseLong(scanner.nextLine());
                    readerService.assignReaderToLibrary(rId, lId);
                    System.out.println("Готово!");
                }
            }
        } catch (Exception e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    public static Genre genre() {
        while (true) {
            System.out.println("""
                    --- Выберите жанр ---
                    1. Романтика
                    2. Детектив
                    3. Фэнтези
                    4. Драма
                    5. История
                    """);
            String choice = scanner.nextLine();
            switch (choice) {
                case "1" -> { return Genre.ROMANCE; }
                case "2" -> { return Genre.DETECTIVE; }
                case "3" -> { return Genre.FANTASY; }
                case "4" -> { return Genre.DRAMA; }
                case "5" -> { return Genre.HISTORY; }
                default -> System.out.println("Неверный выбор!");
            }
        }
    }

    public static Gender gender() {
        while (true) {
            System.out.println("""
                    --- Выберите пол ---
                    1. Мужской (MALE)
                    2. Женский (FEMALE)
                    """);
            String choice = scanner.nextLine();
            switch (choice) {
                case "1" -> { return Gender.MALE; }
                case "2" -> { return Gender.FEMALE; }
                default -> System.out.println("Неверный выбор!");
            }
        }
    }
}