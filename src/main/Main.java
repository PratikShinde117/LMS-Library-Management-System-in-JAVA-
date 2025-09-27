package main;

import dao.*;
import java.util.List;
import java.util.Scanner;
import model.*;

public class Main {
    public static void main(String[] args) {
        StudentDAO studentDAO = new StudentDAO();
        BookDAO bookDAO = new BookDAO();
        BorrowDAO borrowDAO = new BorrowDAO();

        Scanner sc = new Scanner(System.in);
        System.out.println("1. Register Student\n2. Add Book\n3. Borrow Book\n4. List Books\n\5. List Borrowed Books\\n6.Return Book");
        int choice = sc.nextInt();
        sc.nextLine(); // consume newline

        switch (choice) {
            case 1:
                System.out.print("Name: "); String name = sc.nextLine();
                System.out.print("Email: "); String email = sc.nextLine();
                System.out.print("Password: "); String pwd = sc.nextLine();
                Student s = new Student(name, email, pwd);
                if (studentDAO.registerStudent(s)) System.out.println("Student Registered!");
                else System.out.println("Error!");
                break;

            case 2:
                System.out.print("Title: "); String title = sc.nextLine();
                System.out.print("Author: "); String author = sc.nextLine();
                System.out.print("Quantity: "); int qty = sc.nextInt();
                Book b = new Book(title, author, qty);
                if (bookDAO.addBook(b)) System.out.println("Book Added!");
                else System.out.println("Error!");
                break;

            case 3:
                System.out.print("Student ID: "); int sid = sc.nextInt();
                System.out.print("Book ID: "); int bid = sc.nextInt();
                if (borrowDAO.borrowBook(sid, bid)) System.out.println("Book Borrowed!");
                else System.out.println("Cannot Borrow!");
                break;

            case 4:
                List<Book> books = bookDAO.getAllBooks();
                for (Book book : books) {
                    System.out.println(book.getId() + " | " + book.getTitle() + " | " + book.getAuthor() + " | Qty: " + book.getQuantity());
                }
                break;

                   case 5:
                       System.out.print("Enter your Student ID: ");
                       int studentId = sc.nextInt();
                       BorrowTransactionDAO.listBorrowedBooks(studentId);
                       break;

                   case 6:
                       System.out.print("Enter Transaction ID to return: ");
                       int transId = sc.nextInt();
                       if (BorrowTransactionDAO.returnBook(transId)) {
                           System.out.println("Book returned successfully!");
                       } else {
                           System.out.println("Failed to return book. Check transaction ID.");
                       }
                       break;



            default:
                System.out.println("Invalid Choice");
        }

        sc.close();
    }
}
