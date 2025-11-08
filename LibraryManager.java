package libraryManagementSystem;

import java.util.HashMap;
import java.util.Map.Entry;
import java.util.Set;

public class LibraryManager {
    private BookBST bookBST;
    private HashMap<String, Integer> hashmapping;
    private int[][] bookQuantities;
    private int bookCount;

    public LibraryManager() {
        this.bookBST = new BookBST();
        this.hashmapping = new HashMap<>();
        this.bookQuantities = new int[100][2];
        this.bookCount = 0;
    }

    // Display all available books
    public void displayAllBooks() {
        System.out.println("\n=== ALL AVAILABLE BOOKS IN LIBRARY ===");
        System.out.println("Book Title\t\tTotal Qty\tAvailable Qty");
        System.out.println("-----------------------------------------------");
        
        Set<Entry<String, Integer>> setOfEntries = hashmapping.entrySet();
        for (Entry<String, Integer> entry : setOfEntries) {
            int index = entry.getValue();
            System.out.printf("%-20s\t%d\t\t%d\n", 
                entry.getKey(), 
                bookQuantities[index][0], 
                bookQuantities[index][1]);
        }
    }

    public void addBook(String bookName, int quantity) {
        bookBST.insert(bookName);
        hashmapping.put(bookName, bookCount);
        bookQuantities[bookCount][0] = quantity;
        bookQuantities[bookCount][1] = quantity;
        bookCount++;
    }

    public void deleteBook(String bookName) {
        bookBST.deleteKey(bookName);
        hashmapping.remove(bookName);
    }

    public void updateBookQuantity(String bookName, int addQuantity) {
        if (hashmapping.containsKey(bookName)) {
            int index = hashmapping.get(bookName);
            bookQuantities[index][0] += addQuantity;
            bookQuantities[index][1] += addQuantity;
        }
    }

    public void printBookDetails() {
        Set<Entry<String, Integer>> bookEntries = hashmapping.entrySet();
        for (Entry<String, Integer> entry : bookEntries) {
            int index = entry.getValue();
            System.out.println("Name of book: " + entry.getKey());
            System.out.println("Total Quantity: " + bookQuantities[index][0]);
            System.out.println("Available Quantity: " + bookQuantities[index][1]);
            System.out.println();
        }
    }

    public boolean isBookAvailable(String bookName) {
        return bookBST.containsNode(bookName) && 
               hashmapping.containsKey(bookName) && 
               bookQuantities[hashmapping.get(bookName)][1] > 0;
    }

    public void issueBook(String bookName) {
        if (hashmapping.containsKey(bookName)) {
            int index = hashmapping.get(bookName);
            bookQuantities[index][1]--;
        }
    }

    public void returnBook(String bookName) {
        if (hashmapping.containsKey(bookName)) {
            int index = hashmapping.get(bookName);
            bookQuantities[index][1]++;
        }
    }

    public BookBST getBookBST() {
        return bookBST;
    }

    public HashMap<String, Integer> getHashmapping() {
        return hashmapping;
    }

    public int[][] getBookQuantities() {
        return bookQuantities;
    }

    public int getBookCount() {
        return bookCount;
    }

    public void setBookCount(int bookCount) {
        this.bookCount = bookCount;
    }
}