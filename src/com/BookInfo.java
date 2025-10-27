package com;



public class BookInfo {
 private int id;
 private String title;
 private String author;
 private double price;

 public BookInfo(int id, String title, String author, double price) {
     this.id = id;
     this.title = title;
     this.author = author;
     this.price = price;
 }

 public int getId() {
     return id;
 }

 public String getTitle() {
     return title;
 }

 public String getAuthor() {
     return author;
 }

 public double getPrice() {
     return price;
 }

 @Override
 public String toString() {
     return "ID: " + id + " | Title: " + title + " | Author: " + author + " | Price: " + price;
 }
}
