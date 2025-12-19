 public class Student {
        private String name;
        private int id;
        private Integer grade;

        public Student(int id, String name) {
            this.id = id;
            this.name = name;
            this.grade = null;
        }

        public String getName() {
            return name;
        }

        public Integer getGrade() {
            return grade;
        }

        public void setGrade(Instructor instructor, int score) {
            if (score < 0 || score > 100) {
                System.out.println("invalid score for " + name);
                return;
            }
            this.grade = score;
        }
    }
