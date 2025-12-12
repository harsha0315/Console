import java.util.ArrayList;
import java.util.List;

public class School {
    String name;
    List<Teacher> teachers;
    List<Student> students;
    List<Course> courses;

    public School(String name) {
        this.name = name;
        this.teachers = new ArrayList<>();
        this.students = new ArrayList<>();
        this.courses = new ArrayList<>();
    }

    public void addTeacher(Teacher teacher) {
        teachers.add(teacher);
    }

    public void addStudent(Student student) {
        students.add(student);
    }

    public void addCourse(Course course) {
        courses.add(course);
    }

    public List<Teacher> getTeachers() {
        return teachers;
    }

    public List<Student> getStudents() {
        return students;
    }
    
    public List<Course> getCourses() {
        return courses;
    }

    @Override
    public String toString() {
        return "School{" +
                "name='" + name + '\'' +
                ", teachers=" + teachers +
                ", students=" + students +
                ", courses=" + courses +
                '}';
    }
}
