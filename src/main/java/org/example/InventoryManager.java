package org.example;

import java.util.ArrayList;
import java.util.List;

public class InventoryManager {
    List<Book> bookList;

    InventoryManager() {
        bookList = new ArrayList<>();
    }

    public void addBook(Book book) {
        bookList.add(book);
    }

    public void removeBook(Book book) {
        bookList.remove(book);
    }

    public Book getBookByISBN(String ISBN) {
        for (Book book : bookList) {
            if(book.getISBN().equals(ISBN)) {
                return book;
            }
        }
        return null;
    }

    public Book getBookByTitle(String title) {
        for (Book book : bookList) {
            if(book.getTitle().equals(title)) {
                return book;
            }
        }
        return null;
    }
}
