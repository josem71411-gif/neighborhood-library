package com.pluralsight;

import java.util.Scanner;

public class LibraryApp {
    public static void main(String[]args){
        Book[] books = new Book[20];

        books[0] = new Book(1,"111","Harry Potter and the Goblet of Fire");
        books[1] = new Book(2, "222", "To Kill a Mockingbird");
        books[2] = new Book(3, "333", "The Hunger Games");
        books[3] = new Book(4, "444", "The Alchemist");
        books[4] = new Book(5, "555", "The Fault in Our Stars");
        books[5] = new Book(6, "666", "The Da Vinci Code");
        books[6] = new Book(7, "777", "Atomic Habits");
        books[7] = new Book(8, "888", "Monsters");
        books[8] = new Book(9, "999", "The Perks Of Being A Wallflower");
        books[9] = new Book(10, "1010", "Animal Farm");
        books[10] = new Book(11, "1111", "A Little Life");
        books[11] = new Book(12, "1212","Bad Feminist");
        books[12] = new Book(13, "1313", "The Book Thief");
        books[13] = new Book(14, "1414", "A Little Life");
        books[14] = new Book(15, "1515", "1984");
        books[15] = new Book(16, "1616", "Looking for Alaska");
        books[16] = new Book(17, "1717", "Lord of the Flies");
        books[17] = new Book(18, "1818", "The Twilight Saga, #1");
        books[18] = new Book(19,"1919", "I'm Glad My Mom Died");
        books[19] = new Book(20, "2020", "The Handmaid's Tale");

        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("\n===Neighborhood Library===");
            System.out.println("1. Show Books Available");
            System.out.println("2. Show Checked Out Books");
            System.out.println("3. Exit");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1: showAvailableBooks(books, scanner);
                    break;
                case 2:
                    showCheckedOutBooks(books, scanner);
                    break;
                case 3:
                    running = false;
                    break;
            }
        }
    }
    public static void showAvailableBooks(Book[] books, Scanner scanner) {
        System.out.println("\n --- Available Books --- ");
        for (Book book : books) {
            if (!book.isCheckedOut()) {
                System.out.println(book.getId() + " | " + book.getIsbn() + " | " + book.getTitle());
            }
        }
        System.out.println("Enter book ID to check out or 0 to exit:");
        int id = scanner.nextInt();
        scanner.nextLine();
        if (id !=0) {
            System.out.print("Enter your name: ");
            String name = scanner.nextLine();

            if(name.trim().isEmpty()) {
                System.out.println("Name cannot be empty.");
                return;
            }

            boolean found = false;

            for (Book book : books) {
                if (book.getId()==id){
                    if(!book.isCheckedOut()) {
                        book.checkOut(name);
                        System.out.println("Book Checked out.");
                    } else {
                        System.out.println("That book is already checked out.");
                    }
                    found = true;
                }
            }
            if(!found) {
                System.out.println("Invalid book ID.");
            }
        }
    }
    public static void showCheckedOutBooks(Book[] books, Scanner scanner) {
        System.out.println("\n --- Checked out books --- ");
        for (Book book : books) {
            if (book.isCheckedOut()){
                System.out.println(book.getId() + " | " + book.getIsbn() + " | " + book.getTitle() + " | " + book.getCheckedOutTo());
            }
        }
        System.out.println("C - Check in a book");
        System.out.println("X - Exit");

        String input = scanner.nextLine();

        if (input.equalsIgnoreCase("c")) {
            checkInBook(books, scanner);
        }
    }
public static void checkInBook(Book[]books, Scanner scanner) {
    System.out.print("Enter book ID to check in: ");
    int id = scanner.nextInt();
    scanner.nextLine();

    boolean found = false;

    for (Book book : books) {
        if (book.getId() == id) {
            if (book.isCheckedOut()) {
                book.checkIn();
                System.out.println("Book checked in");
            } else {
                System.out.println("That book is already available");
            }
            found = true;
        }
    }
            if (!found) {
                System.out.println("Invalid book ID.");
        }
    }
}
