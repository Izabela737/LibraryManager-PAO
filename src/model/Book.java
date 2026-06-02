package model;

public class Book {

    protected int id;
    protected String title;
    protected Author author;
    protected boolean available;
    protected Section section;

    public Book(int id,
                String title,
                Author author,
                boolean available,
                Section section) {

        this.id = id;
        this.title = title;
        this.author = author;
        this.available = available;
        this.section = section;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public Author getAuthor() {
        return author;
    }

    public boolean isAvailable() {
        return available;
    }

    public Section getSection() {
        return section;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    @Override
    public String toString() {
        return "Book{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", author=" + author.getName() +
                ", available=" + available +
                ", section=" + section.getName() +
                '}';
    }
}