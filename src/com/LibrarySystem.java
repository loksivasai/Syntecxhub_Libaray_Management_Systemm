package com;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class LibrarySystem 
{

 private List<BookInfo> books = new ArrayList<>();
 private int nextId = 1;

 public BookInfo addBook(String title, String author, double price) 
 {
     BookInfo book = new BookInfo(nextId++, title, author, price);
     books.add(book);
     return book;
 }

 public void removeBook(int id) throws BookNotFoundException 
 {
     Iterator<BookInfo> it = books.iterator();
     while (it.hasNext()) {
         BookInfo b = it.next();
         if (b.getId() == id) {
             it.remove();
             return;
         }
     }
     throw new BookNotFoundException("Book with ID " + id + " not found!");
 }

 public List<BookInfo> searchByTitle(String keyword) 
 {
     List<BookInfo> result = new ArrayList<>();
     for (BookInfo b : books) {
         if (b.getTitle().toLowerCase().contains(keyword.toLowerCase())) 
         {
             result.add(b);
         }
     }
     return result;
 }

 public List<BookInfo> searchByAuthor(String keyword) 
 {
     List<BookInfo> result = new ArrayList<>();
     for (BookInfo b : books) {
         if (b.getAuthor().toLowerCase().contains(keyword.toLowerCase())) {
             result.add(b);
         }
     }
     return result;
 }

 public List<BookInfo> listAllBooks() {
     return books;
 }
}
