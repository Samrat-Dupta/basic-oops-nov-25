package encapsulationexample;

public class Student {
        private int studentId;
        private String name;
        private String dob;
        private String email;
        private String Gender;
        private String Grade;


    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDob() {
        return dob;
    }

    public void setDob(String dob) {
        this.dob = dob;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getGender() {
        return Gender;
    }

    public void setGender(String gender) {
        Gender = gender;
    }

    public String getGrade() {
        return Grade;
    }

    public void setGrade(String grade) {
        Grade = grade;
    }
        @Override
        public String toString() {
            return "Student{" +
                    "studentId=" + studentId +
                    ", name='" + name + '\'' +
                    ", dob='" + dob + '\'' +
                    ", email='" + email + '\'' +
                    ", Gender='" + Gender + '\'' +
                    ", Grade='" + Grade + '\'' +
                    '}';
        }
    }
