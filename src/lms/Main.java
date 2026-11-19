
package lms;

import lms.model.*;
import lms.service.Library;

public class Main {

    public static void main(String[] args) {

        Library library = new Library();
        try{
            Book b1 = new Book("B001", "Clean Code", "Robert C. Martin");
            Book b2 = new Book("B002", "Effective Java", "Joshua Bloch");
            DVD d1 = new DVD("D001", "Introduction to Algorithms", 120);

        library.addItem(b1);
        library.addItem(b2);
        library.addItem(d1);

        Member m1 = new Staff("M001", "Nadeesha Perera");

        Member m2 = new Student("M002", "Kasun Silva");

        library.addMember(m1);
        library.addMember(m2);

        library.listItems();
        library.listMembers();
        library.printAllLateFees(3);

        library.streamIfPossible(d1);
        library.streamIfPossible(b1);

        library.addItem(new Book("", "Nobody", "000-0000000000"));

        } catch (IllegalArgumentException e) {
            System.err.println("Rejected invalid book: " + e.getMessage());
        }


    }
}
