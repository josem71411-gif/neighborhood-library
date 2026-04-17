package com.pluralsight;

public class LibraryApp {
    private int id;
    private String isbn;
    private String title;
    private boolean isCheckedOut;
    private String checkedOutTo;

    //The constructor
    public Book(int id, String isbn, String title) {
        this.id = id;
        this.isbn = isbn;
        this.title = title;
        this.isCheckedOut = false;
        this.checkedOutTo = "";
    }
    //Getters
    public int getId() {return id; }
    public String getIsbn() {return isbn; }
    public String getTitle() {return title; }
    public boolean isCheckedOut() {return isCheckedOut; }
    public String getCheckedOutTo() {return checkedOutTo; }

    //Methods
    public void checkOut(String name) {
        this.isCheckedOut = true;
        this.checkedOutTo = name;
    }
    public void checkIn() {
        this.isCheckedOut = false;
        this.checkedOutTo = "";
    }
}
