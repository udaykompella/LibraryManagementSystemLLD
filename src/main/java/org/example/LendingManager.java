package org.example;

import java.util.*;

public class LendingManager {
    Map<Patron, List<Loan>> loanMap;

    public LendingManager(List<Patron> patrons) {
        loanMap = new HashMap<Patron, List<Loan>>();
    }

    public void checkOutBook(Patron patron, Book book, Date checkoutDate, Date returnDate) {
        Loan loan = new Loan(book, checkoutDate, returnDate);
        if (loanMap.containsKey(patron)) {
            loanMap.get(patron).add(loan);
        }
        else {
            loanMap.put(patron, new ArrayList<>());
            loanMap.get(patron).add(loan);
        }
    }

    public void returnBook(Patron patron, Book book) {
        loanMap.get(patron).removeIf(bookLoan -> bookLoan.getBook().getISBN().equals(book.getISBN()));
    }
}
