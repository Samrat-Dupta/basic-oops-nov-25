package firstmain;

public class Student {
    int studentId;
    String name;
    String dob;
    String email;
    String Gender;
    String Grade;

    public void simplemethod1(){ // without static
        System.out.println("simple Method");
    }

    public static void simplemethod2(){ // with staitc
        System.out.println("simple Method1");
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

    public Student(int studentId, String name, String dob, String email, String gender, String grade) {
        this.studentId = studentId;
        this.name = name;
        this.dob = dob;
        this.email = email;
        Gender = gender;
        Grade = grade;
    }

    public Student() {
    }
}
