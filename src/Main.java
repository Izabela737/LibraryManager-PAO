import model.*;
import repository.AuthorRepository;
import repository.SectionRepository;
import service.LibraryService;

import java.util.Scanner;

void main() {

    LibraryService libraryService = new LibraryService();
    Scanner scanner = new Scanner(System.in);

    libraryService.loadInitialData();

    while (true) {

        System.out.println("\n===== MAIN MENU =====");
        System.out.println("1. Users");
        System.out.println("2. Books");
        System.out.println("3. Loans");
        System.out.println("4. Update");
        System.out.println("0. Exit");

        System.out.print("Choose option: ");
        int option = scanner.nextInt();
        scanner.nextLine();

        switch (option) {

            // ================= USERS =================
            case 1 -> {
                while (true) {

                    System.out.println("\n--- USERS MENU ---");
                    System.out.println("1. Add user");
                    System.out.println("2. Show users");
                    System.out.println("3. Delete user");
                    System.out.println("0. Back");

                    System.out.print("Choose: ");
                    int u = scanner.nextInt();
                    scanner.nextLine();

                    switch (u) {

                        case 1 -> {
                            System.out.print("Name: ");
                            String name = scanner.nextLine();

                            System.out.print("Email: ");
                            String email = scanner.nextLine();

                            System.out.print("Phone: ");
                            String phone = scanner.nextLine();

                            System.out.print("Type (student/teacher): ");
                            String type = scanner.nextLine().trim().toLowerCase();

                            if (type.equals("teacher")) {

                                libraryService.addUser(
                                        new model.Teacher(0, name, email, phone, "CS", "Professor")
                                );

                            } else if (type.equals("student")) {

                                libraryService.addUser(
                                        new model.Student(0, name, email, phone, "University", 1)
                                );

                            } else {
                                System.out.println("Invalid type! Use student or teacher.");
                            }
                        }
                        case 2 -> libraryService.showUsers();

                        case 3 -> {
                            System.out.print("User id: ");
                            int id = scanner.nextInt();
                            scanner.nextLine();

                            libraryService.deleteUser(id);
                        }

                        case 0 -> {
                        }
                    }

                    if (u == 0) break;
                }
            }

            // ================= BOOKS =================
            case 2 -> {
                while (true) {

                    System.out.println("\n--- BOOKS MENU ---");
                    System.out.println("1. Add book");
                    System.out.println("2. Show books");
                    System.out.println("3. Show books sorted by title");
                    System.out.println("4. Search by title");
                    System.out.println("5. Delete book");
                    System.out.println("0. Back");

                    System.out.print("Choose: ");
                    int b = scanner.nextInt();
                    scanner.nextLine();

                    switch (b) {

                        case 1 -> {

                            System.out.println("\n--- ADD BOOK ---");

                            // 1. TYPE
                            System.out.println("Type:");
                            System.out.println("1. Physical Book");
                            System.out.println("2. Ebook");

                            int type;

                            try {
                                type = Integer.parseInt(scanner.nextLine());
                            } catch (Exception e) {
                                System.out.println("Invalid input. Please enter 1 or 2.");
                                return;
                            }

                            if (type != 1 && type != 2) {
                                System.out.println("Invalid type selected! Only 1 or 2 allowed.");
                                return;
                            }

                            // 2. AUTHOR
                            System.out.println("\nAuthors:");
                            List<Author> authors = AuthorRepository.getAuthors();

                            for (Author a : authors) {
                                System.out.println(a.getId() + " - " + a.getName());
                            }

                            System.out.println("0 - Add new author");

                            System.out.print("Choose author id: ");
                            int authorId = scanner.nextInt();
                            scanner.nextLine();

                            Author author;

                            if (authorId == 0) {
                                System.out.print("Author name: ");
                                String name = scanner.nextLine();

                                System.out.print("Nationality: ");
                                String nationality = scanner.nextLine();

                                System.out.print("Birth year: ");
                                int year = scanner.nextInt();
                                scanner.nextLine();

                                author = new Author(0, name, nationality, year);
                                AuthorRepository.addAuthor(author);

                                authors = AuthorRepository.getAuthors();
                                author = authors.stream()
                                        .max(Comparator.comparingInt(Author::getId))
                                        .orElse(null);
                            } else {
                                author = authors.stream()
                                        .filter(a -> a.getId() == authorId)
                                        .findFirst()
                                        .orElse(null);
                                if (author == null) {
                                    System.out.println("Invalid author selected!");
                                    return;
                                }
                            }

                            // 3. SECTION
                            System.out.println("\nSections:");
                            List<Section> sections = SectionRepository.getSections();

                            for (Section s : sections) {
                                System.out.println(s.getId() + " - " + s.getName());
                            }

                            System.out.print("Choose section id: ");
                            int sectionId = scanner.nextInt();
                            scanner.nextLine();

                            Section section = sections.stream()
                                    .filter(s -> s.getId() == sectionId)
                                    .findFirst()
                                    .orElse(null);
                            if (section == null) {
                                System.out.println("Invalid section selected!");
                                return;
                            }

                            // 4. TITLE
                            System.out.print("Title: ");
                            String title = scanner.nextLine();

                            // 5. CREATE BOOK
                            Book book;

                            if (type == 1) {

                                System.out.print("Pages: ");
                                int pages = scanner.nextInt();
                                scanner.nextLine();

                                System.out.print("Shelf number: ");
                                String shelf = scanner.nextLine();

                                book = new PhysicalBook(
                                        0,
                                        title,
                                        author,
                                        true,
                                        section,
                                        pages,
                                        shelf
                                );

                            } else {

                                System.out.print("File format: ");
                                String format = scanner.nextLine();

                                System.out.print("File size: ");
                                double size = scanner.nextDouble();
                                scanner.nextLine();

                                book = new EBook(
                                        0,
                                        title,
                                        author,
                                        true,
                                        section,
                                        format,
                                        size
                                );
                            }

                            libraryService.addBook(book);
                        }

                        case 2 -> libraryService.showBooks();

                        case 3 -> libraryService.sortBooksByTitle();

                        case 4 -> {
                            System.out.print("Title: ");
                            String title = scanner.nextLine();

                            libraryService.searchBookByTitle(title);
                        }

                        case 5 -> {
                            System.out.print("Book id: ");
                            int id = scanner.nextInt();
                            scanner.nextLine();

                            libraryService.deleteBook(id);
                        }

                        case 0 -> {
                        }

                        default -> System.out.println("Invalid option.");
                    }

                    if (b == 0) break;
                }
            }
            // ================= LOANS =================
            case 3 -> {
                while (true) {

                    System.out.println("\n--- LOANS MENU ---");
                    System.out.println("1. Show loans");
                    System.out.println("2. Borrow book");
                    System.out.println("3. Return book");
                    System.out.println("0. Back");

                    System.out.print("Choose: ");
                    int l = scanner.nextInt();
                    scanner.nextLine();

                    switch (l) {

                        case 1 -> libraryService.showLoans();

                        case 2 -> {
                            System.out.print("User id: ");
                            int userId = scanner.nextInt();

                            System.out.print("Book id: ");
                            int bookId = scanner.nextInt();

                            libraryService.borrowBook(userId, bookId);
                        }

                        case 3 -> {
                            System.out.print("Loan id: ");
                            int loanId = scanner.nextInt();

                            libraryService.returnBook(loanId);
                        }

                        case 0 -> {
                        }
                    }

                    if (l == 0) break;
                }
            }

            // ================= UPDATE =================
            case 4 -> {
                while (true) {

                    System.out.println("\n--- UPDATE MENU ---");
                    System.out.println("1. Update book title");
                    System.out.println("2. Update author name");
                    System.out.println("3. Update section name");
                    System.out.println("4. Add section");
                    System.out.println("5. Delete section");
                    System.out.println("6. Delete author");
                    System.out.println("7. Delete loan");
                    System.out.println("0. Back");

                    System.out.print("Choose: ");
                    int u = scanner.nextInt();
                    scanner.nextLine();

                    switch (u) {

                        case 1 -> {
                            System.out.print("Book id: ");
                            int id = scanner.nextInt();
                            scanner.nextLine();

                            System.out.print("New title: ");
                            String title = scanner.nextLine();

                            libraryService.updateBookTitle(id, title);
                        }

                        case 2 -> {
                            System.out.print("Author id: ");
                            int id = scanner.nextInt();
                            scanner.nextLine();

                            System.out.print("New name: ");
                            String name = scanner.nextLine();

                            libraryService.updateAuthorName(id, name);
                        }

                        case 3 -> {
                            System.out.print("Section id: ");
                            int id = scanner.nextInt();
                            scanner.nextLine();

                            System.out.print("New name: ");
                            String name = scanner.nextLine();

                            libraryService.updateSectionName(id, name);
                        }
                        case 4 -> {

                            System.out.print("Section name: ");
                            String name = scanner.nextLine();

                            System.out.print("Floor: ");
                            int floor = scanner.nextInt();
                            scanner.nextLine();

                            libraryService.addSection(
                                    new Section(0, name, floor)
                            );
                        }
                        case 5 -> {

                            System.out.print("Section id: ");
                            int id = scanner.nextInt();
                            scanner.nextLine();

                            libraryService.deleteSection(id);
                        }
                        case 6 -> {

                            System.out.print("Author id: ");
                            int id = scanner.nextInt();
                            scanner.nextLine();

                            libraryService.deleteAuthor(id);
                        }
                        case 7 -> {

                            System.out.print("Loan id: ");
                            int id = scanner.nextInt();
                            scanner.nextLine();

                            libraryService.deleteLoan(id);
                        }

                        case 0 -> {
                        }
                    }

                    if (u == 0) break;
                }
            }

            case 0 -> {
                System.out.println("Program closed.");
                return;
            }

            default -> System.out.println("Invalid option.");
        }
    }
}