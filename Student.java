package libraryManagementSystem;

import java.util.Date;

public class Student {
    String name;
    int id_no;
    String stream;
    String book1, book2;
    int book_no;
    Date book1IssueDate, book2IssueDate;
    double totalFees;

    public Student(String name, int id_no, String stream) {
        this.name = name;
        this.id_no = id_no;
        this.stream = stream;
        this.book1 = null;
        this.book2 = null;
        this.book_no = 0;
        this.book1IssueDate = null;
        this.book2IssueDate = null;
        this.totalFees = 0.0;
    }
    
    // Constructor for new registrations
    public Student(String name, String stream, int id_no) {
        this.name = name;
        this.id_no = id_no;
        this.stream = stream;
        this.book1 = null;
        this.book2 = null;
        this.book_no = 0;
        this.book1IssueDate = null;
        this.book2IssueDate = null;
        this.totalFees = 0.0;
    }
}