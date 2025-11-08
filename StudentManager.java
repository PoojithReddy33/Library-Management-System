package libraryManagementSystem;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Random;
import java.util.Set;

public class StudentManager {
    private ArrayList<Student> students;
    private Set<Integer> usedIds;
    private Random random;

    public StudentManager() {
        this.students = new ArrayList<>();
        this.usedIds = new HashSet<>();
        this.random = new Random();
    }

    // Generate unique ID
    private int generateUniqueId() {
        int id;
        do {
            id = 1700000 + random.nextInt(10000); // Generates ID between 1700000-1709999
        } while (usedIds.contains(id));
        usedIds.add(id);
        return id;
    }

    public void selectionSort(ArrayList<Student> studentList) {
        int n = studentList.size();

        for (int i = 0; i < n - 1; i++) {
            int min_idx = i;
            for (int j = i + 1; j < n; j++)
                if (studentList.get(j).id_no < studentList.get(min_idx).id_no)
                    min_idx = j;

            Student temp = studentList.get(min_idx);
            studentList.set(min_idx, studentList.get(i));
            studentList.set(i, temp);
        }
    }

    public void displayStudents(ArrayList<Student> studentList) {
        for (Student student : studentList) {
            System.out.println("\nName of Student: " + student.name);
            System.out.println("ID of Student: " + student.id_no);
            System.out.println("Stream of Student: " + student.stream);
            System.out.println("Books Issued: " + student.book_no);
            System.out.println("Total Fees Paid: ₹" + student.totalFees);
        }
    }

    // Search student by ID
    public Student searchStudent(int id) {
        for (Student student : students) {
            if (student.id_no == id) {
                return student;
            }
        }
        return null;
    }

    // Display student information
    public void displayStudentInfo(Student student) {
        if (student == null) {
            System.out.println("Student not found!");
            return;
        }
        
        System.out.println("\n=== STUDENT INFORMATION ===");
        System.out.println("Name: " + student.name);
        System.out.println("ID: " + student.id_no);
        System.out.println("Stream: " + student.stream);
        System.out.println("Books Issued: " + student.book_no + "/2");
        
        if (student.book1 != null) {
            System.out.println("Book 1: " + student.book1);
        }
        if (student.book2 != null) {
            System.out.println("Book 2: " + student.book2);
        }
    }

    public Student registerNewStudent(String name, String stream) {
        int newId = generateUniqueId();
        Student newStudent = new Student(name, stream, newId);
        students.add(newStudent);
        return newStudent;
    }

    public ArrayList<Student> getStudents() {
        return students;
    }

    public void addStudent(Student student) {
        students.add(student);
        usedIds.add(student.id_no);
    }
}