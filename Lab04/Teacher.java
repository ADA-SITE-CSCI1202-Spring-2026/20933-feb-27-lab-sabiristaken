import java.util.ArrayList;
import java.util.Objects;

public class Teacher extends Person {
    private String department;
    private ArrayList<String> courses;

    public Teacher() {
        super(); 
        this.courses = new ArrayList<>();
    }

    public Teacher(String firstName, String lastName, String gender, String department, ArrayList<String> courses) {
        super(firstName, lastName, gender);
        this.department = department;
        this.courses = courses;
    }

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    public ArrayList<String> getCourses() { return courses; }
    public void setCourses(ArrayList<String> courses) { this.courses = courses; }

    @Override
    public String toString() {
        return super.toString() + " | Teacher [Dept: " + department + ", Courses: " + courses + "]";
    }

    public boolean equals(Teacher t) {
        if (t == null) return false;
        if (this == t) return true;
        if (!super.equals(t)) return false;
        return Objects.equals(this.department, t.department) &&
               Objects.equals(this.courses, t.courses);
    }
}