package model;

public class Teacher extends User {

    private final String department;
    private final String academicTitle;

    public Teacher(int id,
                   String name,
                   String email,
                   String phone,
                   String department,
                   String academicTitle) {

        super(id, name, email, phone);

        this.department = department;
        this.academicTitle = academicTitle;
    }

    @Override
    public String toString() {
        return "Teacher{" +
                "department='" + department + '\'' +
                ", academicTitle='" + academicTitle + '\'' +
                "} " + super.toString();
    }
}