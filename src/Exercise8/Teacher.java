package Exercise8;
import java.util.Arrays;
public class Teacher extends Person {
    private String department;
    private String[] courses;
    public Teacher() {
        super();
    }
    public Teacher(String firstName, String lastName, String gender, String department, String[] courses) {
        super(firstName, lastName, gender);
        this.department = department;
        this.courses = courses;
    }
    public String getDepartment() {
        return department;
    }
    public String[] getCourses() {
        return courses;
    }
    public void setDepartment(String department) {
        this.department = department;
    }
    public void setCourses(String[] courses) {
        this.courses = courses;
    }
    @Override
    public String toString() {
        return "Teacher{" +
                "firstName='" + getFirstName() + '\'' +
                ", lastName='" + getLastName() + '\'' +
                ", gender='" + getGender() + '\'' +
                ", department='" + department + '\'' +
                ", courses=" + Arrays.toString(courses) +
                '}';
    }
    public boolean equals(Teacher t) {
        if (t == null) return false;
        if (!super.equals(t)) return false;
        if (this.department == null) {
            if (t.department != null) return false;
        } else {
            if (!this.department.equals(t.department)) return false;
        }
        if (!Arrays.equals(this.courses, t.courses)) return false;

        return true;
    }
}
