public class Teacher {
    String id;
    String name;
    String subject;

    public Teacher(String id, String name, String subject) {
        this.id = id;
        this.name = name;
        this.subject = subject;
    }
    public String getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public String getSubject() {
        return subject;
    }
    @Override
    public String toString() {
        return "Teacher{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", subject='" + subject + '\'' +
                '}';
    }
}
