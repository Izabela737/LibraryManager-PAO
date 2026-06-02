package model;

public class PhysicalBook extends Book {

    private final int pages;
    private final String shelfNumber;

    public PhysicalBook(int id,
                        String title,
                        Author author,
                        boolean available,
                        Section section,
                        int pages,
                        String shelfNumber) {

        super(id, title, author, available, section);

        this.pages = pages;
        this.shelfNumber = shelfNumber;
    }
    @Override
    public String toString() {
        return "PhysicalBook{" +
                "pages=" + pages +
                ", shelfNumber='" + shelfNumber + '\'' +
                "} " + super.toString();
    }
}