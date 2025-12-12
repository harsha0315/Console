import java.util.Scanner;

public class SchoolManagementSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        School school = new School("ABC School");

        // Sample data
        Teacher teacher1 = new Teacher("T1", "John Doe", "Mathematics");
        Teacher teacher2 = new Teacher("T2", "Jane Smith", "Science");
        school.addTeacher(teacher1);
        school.addTeacher(teacher2);

        Student student1 = new Student("S1", "Alice Johnson", 15);
        Student student2 = new Student("S2", "Bob Brown", 16);
        school.addStudent(student1);
        school.addStudent(student2);

        Course course1 = new Course("C1", "Algebra", teacher1);
        course1.addStudent(student1);
        course1.addStudent(student2);
        school.addCourse(course1);

        Course course2 = new Course("C2", "Physics", teacher2);
        course2.addStudent(student2);
        school.addCourse(course2);

        // Main menu
        while (true) {
            System.out.println("School Management System");
            System.out.println("1. View all students");
            System.out.println("2. View all teachers");
            System.out.println("3. View all courses");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine();  
            switch(choice) {
                case 1 -> {
                    System.out.println("Students:");
                    for (Student student : school.getStudents()) {
                        System.out.println(student);
                    }
                }
                case 2 -> {
                    System.out.println("Teachers:");
                    for (Teacher teacher : school.getTeachers()) {
                        System.out.println(teacher);
                    }
                }
                case 3 -> {
                    System.out.println("Courses:");
                    for (Course course : school.getCourses()) {
                        System.out.println(course);
                    }
                }
                case 4 -> {
                    System.out.println("Exiting...");
                    scanner.close();
                    return;
                }
                default -> System.out.println("Invalid choice. Please try again.");
            }
        }
    }
}
