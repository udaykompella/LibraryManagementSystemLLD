package org.example;

import java.util.Date;

public class Loan {
    Book book;
    Date checkoutDate;
    Date returnDate;

    public Loan(Book book, Date checkoutDate, Date returnDate) {
        this.book = book;
        this.checkoutDate = checkoutDate;
        this.returnDate = returnDate;
    }

    public Book getBook() {
        return book;
    }
    public void setBook(Book book) {
        this.book = book;
    }
}
