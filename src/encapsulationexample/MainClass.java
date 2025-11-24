package encapsulationexample;

public class MainClass {
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.setStudentId(123);
        s1.setName("sam");
        s1.setDob("2/3/2002");
        s1.setGender("Male");
        s1.setEmail("sam2@gmail.com");
        s1.setGrade("9th");

        System.out.println(s1);
    }
}
