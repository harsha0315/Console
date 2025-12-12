import java.util.ArrayList;
import java.util.List;

public class Course {
    String courseId;
    String courseName;
    Teacher teacher;
    List<Student> students;

    public Course(String courseId, String courseName, Teacher teacher){
        this.courseId = courseId;
        this.courseName = courseName;
        this.teacher = teacher;
        this.students = new ArrayList<>();
    }

    public void addStudent(Student student) {
        students.add(student);
    }

    public String getCourseId() {
        return courseId;
    }

    public String getCourseName() {
        return courseName;
    }

    public Teacher getTeacher() {
        return teacher;
    }

    public List<Student> getStudents() {
        return students;
    }

    @Override
    public String toString() {
        return "Course{" +
                "courseId='" + courseId + '\'' +
                ", courseName='" + courseName + '\'' +
                ", teacher=" + teacher +
                ", students=" + students +
                '}';
    }
}
