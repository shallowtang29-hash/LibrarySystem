package model;

import java.util.List;

public interface bookOperation {
    void addBook(Book book);
    void deleteBook(Book book);
    void changeBook(Book book);
    void searchBook(Book book);

    void loadFromDB(Book book);
    void saveToDB(Book book);

    List<Book> getAllBooks();
}
