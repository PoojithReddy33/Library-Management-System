package libraryManagementSystem;

import java.io.*;

public class FileManager {
    private BufferedWriter libraryLogWriter;
    private BufferedWriter booksWriter;
    private BufferedWriter quantityWriter;
    private BufferedWriter availableWriter;
    private BufferedWriter studentWriter;

    public FileManager() throws IOException {
        this.libraryLogWriter = new BufferedWriter(new FileWriter("library_log.txt", true));
        this.booksWriter = new BufferedWriter(new FileWriter("books.txt", true));
        this.quantityWriter = new BufferedWriter(new FileWriter("quantity.txt", true));
        this.availableWriter = new BufferedWriter(new FileWriter("available.txt", true));
        this.studentWriter = new BufferedWriter(new FileWriter("students.txt", true));
    }

    public void writeLibraryLog(String logEntry) throws IOException {
        libraryLogWriter.write(logEntry);
        libraryLogWriter.flush();
    }

    public void writeBook(String bookName) throws IOException {
        booksWriter.write(bookName + "\n");
        booksWriter.flush();
    }

    public void writeQuantity(int quantity) throws IOException {
        quantityWriter.write(quantity + "\n");
        quantityWriter.flush();
    }

    public void writeAvailable(int quantity) throws IOException {
        availableWriter.write(quantity + "\n");
        availableWriter.flush();
    }

    public void writeStudent(int id, String name, String stream) throws IOException {
        studentWriter.write(id + "," + name + "," + stream + "\n");
        studentWriter.flush();
    }

    public BufferedReader getBooksReader() throws FileNotFoundException {
        return new BufferedReader(new FileReader("books.txt"));
    }

    public BufferedReader getQuantityReader() throws FileNotFoundException {
        return new BufferedReader(new FileReader("quantity.txt"));
    }

    public BufferedReader getAvailableReader() throws FileNotFoundException {
        return new BufferedReader(new FileReader("available.txt"));
    }

    public void closeAll() throws IOException {
        libraryLogWriter.close();
        booksWriter.close();
        quantityWriter.close();
        availableWriter.close();
        studentWriter.close();
    }
}