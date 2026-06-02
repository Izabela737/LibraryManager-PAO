package service;

import model.*;
import repository.*;

import java.util.*;

public class LibraryService {

    private final BookRepository bookRepository = new BookRepository();
    private final UserRepository userRepository = new UserRepository();
    private final LoanRepository loanRepository = new LoanRepository();
    private final SectionRepository sectionRepository = new SectionRepository();

    public void loadInitialData() {
        bookRepository.getBooks();
        userRepository.getUsers();
        loanRepository.getLoans();

        AuditService.logAction("LOAD_INITIAL_DATA");
    }

    public void addBook(Book book) {


        if (AuthorRepository.findById(book.getAuthor().getId()) == null) {
            System.out.println("Author does not exist.");
            return;
        }

        if (SectionRepository.findById(book.getSection().getId()) == null) {
            System.out.println("Section does not exist.");
            return;
        }

        bookRepository.addBook(book);

        System.out.println("Book added successfully.");

        AuditService.logAction("ADD_BOOK");
    }

    public void showBooks() {
        List<Book> books = bookRepository.getBooks();

        if (books.isEmpty()) {
            System.out.println("No books found.");
        }

        for (Book b : books) {
            System.out.println(b);
        }

        AuditService.logAction("SHOW_BOOKS");
    }

    public Book findBookById(int id) {
        AuditService.logAction("FIND_BOOK_BY_ID");
        return bookRepository.findById(id);
    }

    public void searchBookByTitle(String title) {
        List<Book> books = bookRepository.getBooks();
        boolean found = false;

        for (Book b : books) {
            if (b.getTitle().equalsIgnoreCase(title)) {
                System.out.println(b);
                found = true;
            }
        }

        AuditService.logAction("SEARCH_BOOK_BY_TITLE");

        if (!found) {
            System.out.println("Book not found.");
        }
    }

    public void deleteBook(int id) {

        Book book = findBookById(id);

        if (book == null) {
            System.out.println("Book not found.");
            return;
        }

        List<Loan> loans = loanRepository.getLoans();

        for (Loan loan : loans) {

            if (loan.getBook().getId() == id) {

                System.out.println(
                        "Cannot delete book. Book has loans."
                );

                return;
            }
        }

        bookRepository.deleteBook(id);

        System.out.println("Book deleted.");

        AuditService.logAction("DELETE_BOOK");
    }

    public void addUser(User user) {
        userRepository.addUser(user);
        System.out.println("User added successfully.");

        AuditService.logAction("ADD_USER");
    }

    public void showUsers() {
        List<User> users = userRepository.getUsers();

        if (users.isEmpty()) {
            System.out.println("No users found.");
        }

        for (User u : users) {
            System.out.println(u);
        }

        AuditService.logAction("SHOW_USERS");
    }

    public User findUserById(int id) {
        AuditService.logAction("FIND_USER_BY_ID");
        return userRepository.findById(id);
    }

    public void deleteUser(int id) {

        User user = findUserById(id);

        if (user == null) {
            System.out.println("User not found.");
            return;
        }

        List<Loan> loans = loanRepository.getLoans();

        for (Loan loan : loans) {

            if (loan.getUser().getId() == id) {

                System.out.println(
                        "Cannot delete user. User has loans in database."
                );

                return;
            }
        }

        userRepository.deleteUser(id);

        System.out.println("User deleted.");

        AuditService.logAction("DELETE_USER");
    }

    public void borrowBook(int userId, int bookId) {

        User user = findUserById(userId);
        Book book = findBookById(bookId);

        if (user == null) {
            System.out.println("User not found.");
            return;
        }

        if (book == null) {
            System.out.println("Book not found.");
            return;
        }

        if (!book.isAvailable()) {
            System.out.println("Book is not available.");
            return;
        }

        Loan loan = new Loan(
                0,
                user,
                book,
                "2026-05-25",
                "-",
                false
        );

        loanRepository.addLoan(loan);
        book.setAvailable(false);

        System.out.println("Book borrowed successfully.");

        AuditService.logAction("BORROW_BOOK");
    }

    public void returnBook(int loanId) {

        Loan loan = loanRepository.getLoans()
                .stream()
                .filter(l -> l.getId() == loanId)
                .findFirst()
                .orElse(null);

        if (loan == null) {
            System.out.println("Loan not found.");
            return;
        }

        if (loan.isReturned()) {
            System.out.println("Book already returned.");
            return;
        }

        String today = java.time.LocalDate.now().toString();

        loanRepository.returnLoan(loanId, today);

        loan.setReturned(true);
        loan.setReturnDate(today);
        loan.getBook().setAvailable(true);

        System.out.println("Book returned successfully.");

        AuditService.logAction("RETURN_BOOK");
    }

    public void showLoans() {
        List<Loan> loans = loanRepository.getLoans();

        if (loans.isEmpty()) {
            System.out.println("No loans found.");
        }

        for (Loan l : loans) {
            System.out.println(l);
        }

        AuditService.logAction("SHOW_LOANS");
    }

    public void deleteLoan(int loanId) {

        List<Loan> allLoans = loanRepository.getLoans();

        Loan foundLoan = null;

        for (Loan loan : allLoans) {
            if (loan.getId() == loanId) {
                foundLoan = loan;
                break;
            }
        }

        if (foundLoan == null) {
            System.out.println("Loan not found.");
            return;
        }

        if (!foundLoan.isReturned()) {
            System.out.println("Cannot delete loan. Book not returned yet.");
            return;
        }

        loanRepository.deleteLoan(loanId);

        System.out.println("Loan deleted.");

        AuditService.logAction("DELETE_LOAN");
    }

    public void sortBooksByTitle() {

        List<Book> books = bookRepository.getBooks();

        books.sort(Comparator.comparing(Book::getTitle));

        for (Book b : books) {
            System.out.println(b);
        }

        AuditService.logAction("SORT_BOOKS_BY_TITLE");
    }

    public void updateBookTitle(int id, String title) {

        Book book = findBookById(id);

        if (book == null) {
            System.out.println("Book not found.");
            return;
        }

        bookRepository.updateBookTitle(id, title);

        AuditService.logAction("UPDATE_BOOK_TITLE");
    }

    public void updateAuthorName(int id, String name) {

        Author author = AuthorRepository.findById(id);

        if (author == null) {
            System.out.println("Author not found.");
            return;
        }

        AuthorRepository.updateAuthorName(id, name);

        AuditService.logAction("UPDATE_AUTHOR_NAME");
    }

    public void updateSectionName(int id, String name) {

        Section section = SectionRepository.findById(id);

        if (section == null) {
            System.out.println("Section not found.");
            return;
        }

        SectionRepository.updateSectionName(id, name);

        AuditService.logAction("UPDATE_SECTION_NAME");
    }

    public void addSection(Section section) {
        sectionRepository.addSection(section);
        AuditService.logAction("ADD_SECTION");
    }

    public void deleteSection(int sectionId) {

        Section section = SectionRepository.findById(sectionId);

        if (section == null) {
            System.out.println("Section not found.");
            return;
        }

        List<Book> books = bookRepository.getBooks();

        for (Book b : books) {

            if (b.getSection().getId() == sectionId) {

                System.out.println(
                        "Cannot delete section. Books exist in this section."
                );

                return;
            }
        }

        sectionRepository.deleteSection(sectionId);

        System.out.println("Section deleted.");

        AuditService.logAction("DELETE_SECTION");
    }

    public void deleteAuthor(int authorId) {

        Author author = AuthorRepository.findById(authorId);

        if (author == null) {
            System.out.println("Author not found.");
            return;
        }

        List<Book> books = bookRepository.getBooks();

        for (Book b : books) {

            if (b.getAuthor().getId() == authorId) {

                System.out.println(
                        "Cannot delete author. Author has books."
                );

                return;
            }
        }

        AuthorRepository.deleteAuthor(authorId);

        System.out.println("Author deleted.");

        AuditService.logAction("DELETE_AUTHOR");
    }
}