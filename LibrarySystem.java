import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/*
Team Members and Contributions:
- Aaron Sharp: Designed and implemented the Book class with its attributes and getters/setters.
- Arya Karnik: Designed and implemented the Student class including the borrowedBooks list.
- Jackie Clayton: Implemented the borrowBook and returnBook methods in LibrarySystem.
- Joel: Implemented the searchByTitle and searchByAuthor methods (optional challenge).
- Peyton Douce: Created the test scenario in the main method and verified console output.
- Tim Madden: Wrote the addBook and addStudent helper methods and integrated all classes.
- Tim Sazonov: Performed testing, debugging, and captured the console output screenshot.
*/

public class LibrarySystem {
    private List<Book> books;
    private List<Student> students;

    public LibrarySystem() {
        books = new ArrayList<>();
        students = new ArrayList<>();
    }

    public void addBook(Book book) {
        books.add(book);
        System.out.println("Book added: " + book.getTitle());
    }

    public void addStudent(Student student) {
        students.add(student);
        System.out.println("Student added: " + student.getName());
    }

    public Student findStudent(String studentID) {
        for (Student student : students) {
            if (student.getStudentID().equals(studentID)) {
                return student;
            }
        }
        return null;
    }

    public Book findBookByTitle(String title) {
        for (Book book : books) {
            if (book.getTitle().equalsIgnoreCase(title)) {
                return book;
            }
        }
        return null;
    }

    public void borrowBook(Student student, Book book) {
        if (book.isAvailable()) {
            book.setAvailable(false);
            student.borrowBook(book);
            System.out.println(student.getName() + " borrowed " + book.getTitle() + ".");
        } else {
            System.out.println(book.getTitle() + " is not available.");
        }
    }

    public void returnBook(Student student, Book book) {
        if (student.getBorrowedBooks().contains(book)) {
            book.setAvailable(true);
            student.returnBook(book);
            System.out.println(student.getName() + " returned " + book.getTitle() + ".");
        } else {
            System.out.println(student.getName() + " does not have " + book.getTitle() + ".");
        }
    }

    public void searchByTitle(String title) {
        boolean found = false;
        for (Book book : books) {
            if (book.getTitle().toLowerCase().contains(title.toLowerCase())) {
                System.out.println("Found: " + book.getTitle() + " by " + book.getAuthor()
                        + " (ISBN: " + book.getISBN() + ") - "
                        + (book.isAvailable() ? "Available" : "Not Available"));
                found = true;
            }
        }
        if (!found) {
            System.out.println("No books found with title containing: " + title);
        }
    }

    public void searchByAuthor(String author) {
        boolean found = false;
        for (Book book : books) {
            if (book.getAuthor().toLowerCase().contains(author.toLowerCase())) {
                System.out.println("Found: " + book.getTitle() + " by " + book.getAuthor()
                        + " (ISBN: " + book.getISBN() + ") - "
                        + (book.isAvailable() ? "Available" : "Not Available"));
                found = true;
            }
        }
        if (!found) {
            System.out.println("No books found by author: " + author);
        }
    }

    public void displayBooks() {
        if (books.isEmpty()) {
            System.out.println("No books in the library.");
            return;
        }
        for (Book book : books) {
            System.out.println(book.getTitle() + " by " + book.getAuthor()
                    + " (ISBN: " + book.getISBN() + ") - "
                    + (book.isAvailable() ? "Available" : "Not Available"));
        }
    }

    public void displayStudents() {
        if (students.isEmpty()) {
            System.out.println("No students registered.");
            return;
        }
        for (Student student : students) {
            System.out.println(student.getName() + " (ID: " + student.getStudentID() + ")");
        }
    }

    public static void main(String[] args) {
        LibrarySystem library = new LibrarySystem();
        Scanner scanner = new Scanner(System.in);
        String choice = "";

        System.out.println("=== Library Management System ===");

        while (!choice.equals("9")) {
            System.out.println();
            System.out.println("1. Add a Book");
            System.out.println("2. Add a Student");
            System.out.println("3. Borrow a Book");
            System.out.println("4. Return a Book");
            System.out.println("5. Search by Title");
            System.out.println("6. Search by Author");
            System.out.println("7. Display All Books");
            System.out.println("8. Display All Students");
            System.out.println("9. Exit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextLine();

            if (choice.equals("1")) {
                System.out.print("Enter book title: ");
                String title = scanner.nextLine();
                System.out.print("Enter book author: ");
                String author = scanner.nextLine();
                System.out.print("Enter book ISBN: ");
                String isbn = scanner.nextLine();
                library.addBook(new Book(title, author, isbn));

            } else if (choice.equals("2")) {
                System.out.print("Enter student ID: ");
                String studentID = scanner.nextLine();
                System.out.print("Enter student name: ");
                String name = scanner.nextLine();
                library.addStudent(new Student(studentID, name));

            } else if (choice.equals("3")) {
                System.out.print("Enter student ID: ");
                String studentID = scanner.nextLine();
                Student student = library.findStudent(studentID);
                if (student == null) {
                    System.out.println("Student not found.");
                } else {
                    System.out.print("Enter book title to borrow: ");
                    String title = scanner.nextLine();
                    Book book = library.findBookByTitle(title);
                    if (book == null) {
                        System.out.println("Book not found.");
                    } else {
                        library.borrowBook(student, book);
                    }
                }

            } else if (choice.equals("4")) {
                System.out.print("Enter student ID: ");
                String studentID = scanner.nextLine();
                Student student = library.findStudent(studentID);
                if (student == null) {
                    System.out.println("Student not found.");
                } else {
                    System.out.print("Enter book title to return: ");
                    String title = scanner.nextLine();
                    Book book = library.findBookByTitle(title);
                    if (book == null) {
                        System.out.println("Book not found.");
                    } else {
                        library.returnBook(student, book);
                    }
                }

            } else if (choice.equals("5")) {
                System.out.print("Enter title to search: ");
                String title = scanner.nextLine();
                library.searchByTitle(title);

            } else if (choice.equals("6")) {
                System.out.print("Enter author to search: ");
                String author = scanner.nextLine();
                library.searchByAuthor(author);

            } else if (choice.equals("7")) {
                library.displayBooks();

            } else if (choice.equals("8")) {
                library.displayStudents();

            } else if (choice.equals("9")) {
                System.out.println("Exiting Library System.");

            } else {
                System.out.println("Invalid choice. Please try again.");
            }
        }

        scanner.close();
    }
}