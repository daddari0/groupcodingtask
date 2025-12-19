public class Instructor {
    private String name;

    public Instructor(String name) {
        this.name = name;
    }

    public void grade(Student student, Course course, int score) {
        if (!course.isEnrolled(student)) {
            System.out.println("cannot grade: " + student.getName()
                    + " is not enrolled in " + course.getTitle());
            return;
        }
        student.setGrade(this, score);
    }
}