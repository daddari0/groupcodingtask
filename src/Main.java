public class Main {
    public static void main(String[] args) {
        Instructor instructor = new Instructor("Ms. Traxel");
        Course course = new Course("OOP", 2);

        Student s1 = new Student(1, "Abdullakh");
        Student s2 = new Student(2, "Abay");
        Student s3 = new Student(3, "Shyrailym");

        course.enroll(s1);
        course.enroll(s2);
        course.enroll(s3);

        instructor.grade(s1, course, 90);
        instructor.grade(s2, course, 75);
        instructor.grade(s3, course, 85);

        System.out.println();
        course.printRoster();
    }
}