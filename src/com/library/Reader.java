package com.library;

public class Reader {
    private String fullName;
    private String faculty;
    private String birthDate;
    private String phoneNumber;
    private int identifier;

    public Reader(String fullName, String faculty, String birthDate, String phoneNumber, int identifier) {
        this.fullName = fullName;
        this.faculty = faculty;
        this.birthDate = birthDate;
        this.phoneNumber = phoneNumber;
        this.identifier = identifier;
    }

    public void takeBook(int takenBooksAmount) {
        System.out.println(fullName + " взял(а) " + takenBooksAmount + " книг(и)");
    }

    public void takeBook(String[] books) {
        String out = fullName + " взял(а) книги: ";
        for (String title : books) {
            out = out.concat(title + ", ");
        }
        System.out.println(out.substring(0, out.length() - 2) + ".");
    }

    public void takeBook(Book[] books) {
        String out = fullName + " взял(а) книги: ";
        for (Book book : books) {
            out = out.concat(book.getTitle() + ", ");
        }
        System.out.println(out.substring(0, out.length() - 2) + ".");
    }

    public void returnBook(int booksAmount) {
        System.out.println(fullName + " вернул(а) " + booksAmount + " книг(и)");
    }

    public void returnBook(String[] books) {
        String out = fullName + " вернул(а) книги: ";
        for (String title : books) {
            out = out.concat(title + ", ");
        }
        System.out.println(out.substring(0, out.length() - 2) + ".");
    }

    public void returnBook(Book[] books) {
        String out = fullName + " вернул(а) книги: ";
        for (Book book : books) {
            out = out.concat(book.getTitle() + ", ");
        }
        System.out.println(out.substring(0, out.length() - 2) + ".");
    }
}
