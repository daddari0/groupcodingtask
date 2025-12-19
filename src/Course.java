public class Course {
    private String title;
    private int capacity;
    private Student[] students;
    private int count;

    public Course(String title, int capacity) {
        this.title = title;
        this.capacity = capacity;
        this.students = new Student[capacity];
        this.count = 0;
    }

    public String getTitle() {
        return title;
    }

    public boolean enroll(Student student) {
        if (count >= capacity) {
            System.out.println("course is full, cannot enroll " + student.getName());
            return false;
        }
        students[count] = student;
        count++;
        System.out.println("enrolled " + student.getName());
        return true;
    }

    public boolean isEnrolled(Student student) {
        for (int i = 0; i < count; i++) {
            if (students[i] == student) {
                return true;
            }
        }
        return false;
    }

    public void printRoster() {
        System.out.println("course: " + title);
        for (int i = 0; i < count; i++) {
            Student s = students[i];
            String g = (s.getGrade() == null) ? "no grade" : s.getGrade().toString();
            System.out.println("- " + s.getName() + ", grade: " + g);
        }
    }
}