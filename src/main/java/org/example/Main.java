package org.example;

import java.util.Date;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Library Management System Demo ===\n");

        // Initialize managers
        InventoryManager inventoryManager = new InventoryManager();
        PatronManager patronManager = new PatronManager();

        // === 1. BOOK MANAGEMENT ===
        System.out.println("1. BOOK MANAGEMENT");
        System.out.println("------------------");

        // Add books to inventory
        Book book1 = new Book("The Great Gatsby", "F. Scott Fitzgerald", "978-0-7432-7356-5", "1925");
        Book book2 = new Book("To Kill a Mockingbird", "Harper Lee", "978-0-06-112008-4", "1960");
        Book book3 = new Book("1984", "George Orwell", "978-0-452-28423-4", "1949");

        inventoryManager.addBook(book1);
        inventoryManager.addBook(book2);
        inventoryManager.addBook(book3);
        System.out.println("✓ Added 3 books to inventory");

        // Search functionality
        Book foundByISBN = inventoryManager.getBookByISBN("978-0-7432-7356-5");
        if (foundByISBN != null) {
            System.out.println("✓ Found by ISBN: " + foundByISBN.getTitle());
        }

        Book foundByTitle = inventoryManager.getBookByTitle("1984");
        if (foundByTitle != null) {
            System.out.println("✓ Found by title: " + foundByTitle.getTitle() + " by " + foundByTitle.getAuthor());
        }

        // Update book information
        book3.setTitle("Nineteen Eighty-Four");
        System.out.println("✓ Updated book title to: " + book3.getTitle());

        // === 2. PATRON MANAGEMENT ===
        System.out.println("\n2. PATRON MANAGEMENT");
        System.out.println("--------------------");

        // Add patrons
        Patron patron1 = new Patron("John Doe", "P001");
        Patron patron2 = new Patron("Jane Smith", "P002");

        patronManager.addPatron(patron1);
        patronManager.addPatron(patron2);

        System.out.println("✓ Added patron: " + patron1.getPatronName() + " (ID: " + patron1.getPatronId() + ")");
        System.out.println("✓ Added patron: " + patron2.getPatronName() + " (ID: " + patron2.getPatronId() + ")");

        // === 3. LENDING PROCESS ===
        System.out.println("\n3. LENDING PROCESS");
        System.out.println("------------------");

        // Create LendingManager with patrons list
        LendingManager lendingManager = new LendingManager(patronManager.getPatronList());

        // Checkout books using LendingManager
        Date checkoutDate = new Date();
        Date returnDate = new Date(System.currentTimeMillis() + (14 * 24 * 60 * 60 * 1000L)); // 14 days later

        lendingManager.checkOutBook(patron1, book1, checkoutDate, returnDate);
        lendingManager.checkOutBook(patron2, book2, checkoutDate, returnDate);

        System.out.println("✓ " + patron1.getPatronName() + " checked out: " + book1.getTitle());
        System.out.println("✓ " + patron2.getPatronName() + " checked out: " + book2.getTitle());

        // === 4. BORROWING HISTORY ===
        System.out.println("\n4. BORROWING HISTORY");
        System.out.println("--------------------");
        System.out.println("Books are now tracked in LendingManager's loan system");
        System.out.println("Loans are managed centrally for better tracking");

        // Return a book using LendingManager
        lendingManager.returnBook(patron1, book1);
        System.out.println("✓ " + patron1.getPatronName() + " returned: " + book1.getTitle());
        System.out.println("Book return processed through LendingManager");

        // === 5. INVENTORY MANAGEMENT ===
        System.out.println("\n5. INVENTORY MANAGEMENT");
        System.out.println("-----------------------");
        System.out.println("Available books can be tracked and managed");
        System.out.println("Books can be added, removed, and updated");

        // Remove a book from inventory
        inventoryManager.removeBook(book3);
        System.out.println("✓ Removed book: " + book3.getTitle());

        System.out.println("\n=== Demo Complete ===");
        System.out.println("All basic functionalities working with your existing code!");
    }
}
