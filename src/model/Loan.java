package model;

public class Loan {

    private final int id;
    private final User user;
    private final Book book;
    private final String loanDate;
    private String returnDate;
    private boolean returned;

    public Loan(int id,
                User user,
                Book book,
                String loanDate,
                String returnDate,
                boolean returned) {

        this.id = id;
        this.user = user;
        this.book = book;
        this.loanDate = loanDate;
        this.returnDate = returnDate;
        this.returned = returned;
    }

    public int getId() { return id; }
    public User getUser() { return user; }
    public Book getBook() { return book; }
    public boolean isReturned() { return returned; }
    public String getLoanDate() {
        return loanDate;
    }

    public String getReturnDate() {
        return returnDate;
    }
    public void setReturned(boolean returned) {
        this.returned = returned;
    }

    @Override
    public String toString() {
        return "Loan{" +
                "id=" + id +
                ", user=" + user.getName() +
                ", book=" + book.getTitle() +
                ", returned=" + returned +
                '}';
    }

    public void setReturnDate(String returnDate) {
        this.returnDate = returnDate;
    }
}