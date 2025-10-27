package com;


import java.util.List;
import java.util.Scanner;

public class LibraryApp {

 public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);
     LibrarySystem library = new LibrarySystem();

     boolean running = true;
     System.out.println("=== LIBRARY MANAGEMENT SYSTEM ===");

     while (running) {
         System.out.println("\nMenu:");
         System.out.println("1. Add Book");
         System.out.println("2. Remove Book");
         System.out.println("3. Search by Title");
         System.out.println("4. Search by Author");
         System.out.println("5. List All Books");
         System.out.println("0. Exit");

         try {
             int choice = InputHelper.readInt(sc, "Enter your choice: ");

             switch (choice) {
                 case 1:
                     addBookFlow(sc, library);
                     break;
                 case 2:
                     removeBookFlow(sc, library);
                     break;
                 case 3:
                     searchByTitleFlow(sc, library);
                     break;
                 case 4:
                     searchByAuthorFlow(sc, library);
                     break;
                 case 5:
                     listAllBooksFlow(library);
                     break;
                 case 0:
                     System.out.println("Exiting... Goodbye!");
                     running = false;
                     break;
                 default:
                     System.out.println("Invalid option! Try again.");
             }
         } catch (InvalidInputException e) {
             System.out.println("Error: " + e.getMessage());
         } catch (BookNotFoundException e) {
             System.out.println("Error: " + e.getMessage());
         }
     }

     sc.close();
 }

 private static void addBookFlow(Scanner sc, LibrarySystem library) throws InvalidInputException {
     String title = InputHelper.readNonEmptyString(sc, "Enter book title: ");
     String author = InputHelper.readNonEmptyString(sc, "Enter author name: ");
     double price = InputHelper.readPositiveDouble(sc, "Enter price: ");
     BookInfo b = library.addBook(title, author, price);
     System.out.println("Book added successfully: " + b);
 }

 private static void removeBookFlow(Scanner sc, LibrarySystem library)
         throws InvalidInputException, BookNotFoundException {
     int id = InputHelper.readInt(sc, "Enter book ID to remove: ");
     library.removeBook(id);
     System.out.println("Book removed successfully!");
 }

 private static void searchByTitleFlow(Scanner sc, LibrarySystem library) throws InvalidInputException {
     String title = InputHelper.readNonEmptyString(sc, "Enter title keyword: ");
     List<BookInfo> results = library.searchByTitle(title);
     printResults(results);
 }

 private static void searchByAuthorFlow(Scanner sc, LibrarySystem library) throws InvalidInputException {
     String author = InputHelper.readNonEmptyString(sc, "Enter author keyword: ");
     List<BookInfo> results = library.searchByAuthor(author);
     printResults(results);
 }

 private static void listAllBooksFlow(LibrarySystem library) {
     List<BookInfo> allBooks = library.listAllBooks();
     if (allBooks.isEmpty()) {
         System.out.println("No books available in library.");
     } else {
         System.out.println("All Books:");
         for (BookInfo b : allBooks) {
             System.out.println(b);
         }
     }
 }

 private static void printResults(List<BookInfo> list) {
     if (list.isEmpty()) {
         System.out.println("No matching books found.");
     } else {
         for (BookInfo b : list) {
             System.out.println(b);
         }
     }
 }
}

