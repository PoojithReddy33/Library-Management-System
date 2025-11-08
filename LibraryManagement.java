package libraryManagementSystem;

import java.io.BufferedReader;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Scanner;

public class LibraryManagement {
    private static Scanner input;
    private static StudentManager studentManager;
    private static LibraryManager libraryManager;
    private static FileManager fileManager;
    private static SimpleDateFormat formatter;
    private static Calendar cal;

    public static void main(String[] args) throws Exception {
        input = new Scanner(System.in);
        studentManager = new StudentManager();
        libraryManager = new LibraryManager();
        fileManager = new FileManager();
        formatter = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
        cal = Calendar.getInstance();
        
        // Initialize with some students
        studentManager.addStudent(new Student("Rajvi", 1741078, "B.Tech-ICT"));
        studentManager.addStudent(new Student("Krushna", 1741086, "B.Tech-ICT"));
        studentManager.addStudent(new Student("Kalagee", 1741052, "B.Tech-ICT"));
        
        loadExistingData();
        
        boolean exitSystem = false;

        while (!exitSystem) {
            System.out.println("\n=== LIBRARY MANAGEMENT SYSTEM ===");
            System.out.println("1. Librarian Login");
            System.out.println("2. User Login");
            System.out.println("3. New User Registration");
            System.out.println("4. Exit");
            System.out.println("=================================");

            System.out.println("\nEnter Your choice:");
            int choice = input.nextInt();

            switch (choice) {
                case 1:
                    librarianLogin();
                    break;
                case 2:
                    userLogin();
                    break;
                case 3:
                    newUserRegistration();
                    break;
                case 4:
                    exitSystem = true;
                    System.out.println("Thank you for using Library Management System!");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        }

        fileManager.closeAll();
        input.close();
    }

    private static void loadExistingData() throws Exception {
        BufferedReader reader = fileManager.getBooksReader();
        BufferedReader reader2 = fileManager.getQuantityReader();
        BufferedReader reader3 = fileManager.getAvailableReader();

        // Load existing books from file
        String line;
        int bookCount = 0;
        while ((line = reader.readLine()) != null) {
            if (!line.trim().isEmpty()) {
                libraryManager.getBookBST().insert(line.trim());
                libraryManager.getHashmapping().put(line.trim(), bookCount);
                bookCount++;
            }
        }
        libraryManager.setBookCount(bookCount);

        // Load quantities
        int[][] bookQuantities = libraryManager.getBookQuantities();
        int o = 0;
        String number;
        while ((number = reader2.readLine()) != null && o < bookQuantities.length) {
            if (!number.trim().isEmpty()) {
                bookQuantities[o][0] = Integer.parseInt(number.trim());
                o++;
            }
        }

        // Load available quantities
        int pq = 0;
        String number1;
        while ((number1 = reader3.readLine()) != null && pq < bookQuantities.length) {
            if (!number1.trim().isEmpty()) {
                bookQuantities[pq][1] = Integer.parseInt(number1.trim());
                pq++;
            }
        }

        reader.close();
        reader2.close();
        reader3.close();
    }

    private static void librarianLogin() throws Exception {
        String librarianId = "dsa@1";
        String librarianPassword = "abc123";

        System.out.println("\nEnter UserId:");
        String inputId = input.next();

        System.out.println("\nEnter Password:");
        String inputPassword = input.next();

        if (!librarianId.equals(inputId))
            System.out.println("Invalid Userid.");
        else if (!librarianPassword.equals(inputPassword))
            System.out.println("Invalid Password.");
        else {
            System.out.println("Login successfully.");
            boolean librarianLoggedIn = true;
            while (librarianLoggedIn) {
                System.out.println("\n=== LIBRARIAN DASHBOARD ===");
                System.out.println("1. Add book");
                System.out.println("2. Delete book");
                System.out.println("3. Update book quantity");
                System.out.println("4. Print Books Details");
                System.out.println("5. Print Books in-order");
                System.out.println("6. View All Students");
                System.out.println("7. Search Student");
                System.out.println("8. Logout");

                System.out.println("\nEnter Your choice:");
                int librarianChoice = input.nextInt();

                switch (librarianChoice) {
                    case 1:
                        addBook();
                        break;
                    case 2:
                        deleteBook();
                        break;
                    case 3:
                        updateBookQuantity();
                        break;
                    case 4:
                        libraryManager.printBookDetails();
                        break;
                    case 5:
                        System.out.println("\nBooks in sorted order:");
                        libraryManager.getBookBST().printInorder();
                        break;
                    case 6:
                        System.out.println("\n=== ALL REGISTERED STUDENTS ===");
                        for (Student student : studentManager.getStudents()) {
                            studentManager.displayStudentInfo(student);
                        }
                        break;
                    case 7:
                        System.out.println("\nEnter Student ID to search:");
                        int searchId = input.nextInt();
                        Student foundStudent = studentManager.searchStudent(searchId);
                        studentManager.displayStudentInfo(foundStudent);
                        break;
                    case 8:
                        librarianLoggedIn = false;
                        System.out.println("Librarian logged out successfully.");
                        break;
                    default:
                        System.out.println("Invalid choice.");
                }
            }
        }
    }

    private static void addBook() throws Exception {
        System.out.println("\nEnter name of book:");
        String bookName = input.next();
        boolean bookExists = libraryManager.getBookBST().containsNode(bookName);

        if (bookExists) {
            System.out.println("\nBook already exists:");
        } else {
            System.out.println("\nEnter quantity of book:");
            int quantity = input.nextInt();
            fileManager.writeBook(bookName);
            fileManager.writeQuantity(quantity);
            fileManager.writeAvailable(quantity);

            libraryManager.addBook(bookName, quantity);
            System.out.println("Book added successfully.");
        }
    }

    private static void deleteBook() {
        System.out.println("\nEnter name of book:");
        String deleteBook = input.next();

        boolean bookFound = libraryManager.getBookBST().containsNode(deleteBook);
        if (bookFound) {
            libraryManager.deleteBook(deleteBook);
            System.out.println("Book deleted successfully.");
        } else {
            System.out.println("Book not found.");
        }
    }

    private static void updateBookQuantity() {
        System.out.println("\nEnter name of book:");
        String updateBook = input.next();

        boolean updateBookFound = libraryManager.getBookBST().containsNode(updateBook);
        if (updateBookFound) {
            System.out.println("\nEnter quantity of book to add:");
            int addQuantity = input.nextInt();
            libraryManager.updateBookQuantity(updateBook, addQuantity);
            System.out.println("Quantity updated successfully.");
        } else {
            System.out.println("Book not found.");
        }
    }

    private static void userLogin() throws Exception {
        System.out.println("\nEnter your Student ID:");
        int studentId = input.nextInt();
        
        Student student = studentManager.searchStudent(studentId);
        if (student != null) {
            System.out.println("\nLogin successful! Welcome " + student.name);
            userMenu(student);
        } else {
            System.out.println("Invalid Student ID. Please register first.");
        }
    }

    private static void newUserRegistration() throws Exception {
        System.out.println("\n=== NEW USER REGISTRATION ===");
        System.out.println("Enter your name:");
        input.nextLine(); // Consume newline
        String newName = input.nextLine();
        
        System.out.println("Enter your stream:");
        String newStream = input.nextLine();
        
        Student newStudent = studentManager.registerNewStudent(newName, newStream);
        
        System.out.println("\n🎉 REGISTRATION SUCCESSFUL! 🎉");
        System.out.println("Your Student ID: " + newStudent.id_no);
        System.out.println("Please note this ID for future login.");
        System.out.println("Name: " + newStudent.name);
        System.out.println("Stream: " + newStudent.stream);
        System.out.println("\nYou can now login with your Student ID.");
        
        fileManager.writeStudent(newStudent.id_no, newStudent.name, newStudent.stream);
    }

    private static void userMenu(Student student) throws Exception {
        boolean userLoggedIn = true;
        while (userLoggedIn) {
            System.out.println("\n=== WELCOME " + student.name.toUpperCase() + " ===");
            System.out.println("1. Issue Book");
            System.out.println("2. Return Book");
            System.out.println("3. View All Books");
            System.out.println("4. View My Information");
            System.out.println("5. Logout");
           
            System.out.println("\nEnter Your choice:");
            int choice = input.nextInt();
            
            switch (choice) {
                case 1:
                    issueBookForStudent(student);
                    break;
                case 2:
                    returnBookForStudent(student);
                    break;
                case 3:
                    libraryManager.displayAllBooks();
                    break;
                case 4:
                    studentManager.displayStudentInfo(student);
                    break;
                case 5:
                    userLoggedIn = false;
                    System.out.println("Logged out successfully.");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    private static void issueBookForStudent(Student student) throws Exception {
        if (student.book_no >= 2) {
            System.out.println("\nYou can't issue more than two books.");
            return;
        }
        
        System.out.println("\nEnter name of book:");
        String book = input.next();
        
        if (libraryManager.isBookAvailable(book)) {
            if (student.book1 == null) {
                student.book1 = book;
                student.book1IssueDate = new Date();
            } else {
                student.book2 = book;
                student.book2IssueDate = new Date();
            }
                
            System.out.println("Book issued successfully.");
            libraryManager.issueBook(book);
            Date currentDate = new Date();
            System.out.println("Current Date Time: " + formatter.format(currentDate));
            cal.setTime(currentDate);
            cal.add(Calendar.DAY_OF_MONTH, 14); // 14 days for return
            Date dueDate = cal.getTime();
            System.out.println("Due Date Time: " + formatter.format(dueDate));
            student.book_no++;

            String logEntry = "\nStudent name:    " + student.name +
                            "\nStudent ID  :    " + student.id_no +
                            "\nIssued Book :    " + book +
                            "\nIssued date :    " + formatter.format(currentDate) +
                            "\nReturn date :    " + formatter.format(dueDate) + "\n";
            fileManager.writeLibraryLog(logEntry);
        } else {
            System.out.println("Book is not available.");
        }
    }

    private static void returnBookForStudent(Student student) {
        try {
            System.out.println("\nEnter name of book to return:");
            String returnBook = input.next();
            
            boolean returnBookExists = libraryManager.getBookBST().containsNode(returnBook);
            if (!returnBookExists) {
                System.out.println("Book not found in library.");
                return;
            }

            Date issueDate = null;
            double dueAmount = 0.0;
            Date returnDate = new Date();
            
            if (returnBook.equalsIgnoreCase(student.book1)) {
                issueDate = student.book1IssueDate;
                student.book1 = null;
                student.book1IssueDate = null;
            } else if (returnBook.equalsIgnoreCase(student.book2)) {
                issueDate = student.book2IssueDate;
                student.book2 = null;
                student.book2IssueDate = null;
            } else {
                System.out.println("You haven't issued this book.");
                return;
            }

            // Calculate due date (14 days from issue date)
            Calendar dueCal = Calendar.getInstance();
            dueCal.setTime(issueDate);
            dueCal.add(Calendar.DAY_OF_MONTH, 14);
            Date dueDate = dueCal.getTime();

            if (returnDate.after(dueDate)) {
                long diff = returnDate.getTime() - dueDate.getTime();
                int daysLate = (int) (diff / (1000 * 60 * 60 * 24));
                dueAmount = daysLate * 5; // ₹5 per day late fee
                System.out.println("Book is overdue.");
                System.out.println("Return Date: " + formatter.format(returnDate));
                System.out.println("Due Date: " + formatter.format(dueDate));
                System.out.println("Book is delayed by " + daysLate + " days.");
                System.out.println("Your due amount is: ₹" + dueAmount);
            } else {
                System.out.println("Book returned successfully. Thank you!");
                dueAmount = 0.0;
            }
            
            student.totalFees += dueAmount;
            System.out.println("Due amount to pay: ₹" + dueAmount);

            libraryManager.returnBook(returnBook);
            student.book_no--;
            
        } catch (Exception e) {
            System.out.println("Error returning book: " + e.getMessage());
        }
    }
}