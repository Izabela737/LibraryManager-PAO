package model;

public class Student extends User {

    private final String university;
    private final int year;

    public Student(int id, String name, String email, String phone,
                   String university, int year) {

        super(id, name, email, phone);
        this.university = university;
        this.year = year;
    }

    @Override
    public String toString() {
        return "Student{" +
                "university='" + university + '\'' +
                ", year=" + year +
                "} " + super.toString();
    }
}