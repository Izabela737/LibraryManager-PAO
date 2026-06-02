package model;

public class EBook extends Book {

    private final String fileFormat;
    private final double fileSize;

    public EBook(int id,
                 String title,
                 Author author,
                 boolean available,
                 Section section,
                 String fileFormat,
                 double fileSize) {

        super(id, title, author, available, section);

        this.fileFormat = fileFormat;
        this.fileSize = fileSize;
    }

    @Override
    public String toString() {
        return "EBook{" +
                "fileFormat='" + fileFormat + '\'' +
                ", fileSize=" + fileSize +
                "} " + super.toString();
    }
}