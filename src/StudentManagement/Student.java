package StudentManagement;

public class Student {
    private int studentId;
    private String name;
    private int age;
    private String course;
    private String city;

    public Student() {}

    public Student(int studentId, String name, int age, String course, String city) {
        this.studentId = studentId;
        this.name = name;
        this.age = age;
        this.course = course;
        this.city = city;
    }

    public Student(String name, int age, String course, String city) {
        this.name = name;
        this.age = age;
        this.course = course;
        this.city = city;
    }

    // Getters and setters
    public int getStudentId() { return studentId; }
    public void setStudentId(int studentId) { this.studentId = studentId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public String getCourse() { return course; }
    public void setCourse(String course) { this.course = course; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    @Override
    public String toString() {
        return String.format("%d | %s | %d | %s | %s",
                studentId, name, age, course, city);
    }
}
