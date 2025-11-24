package firstmain;

import javax.sound.midi.SysexMessage;

public class FirstClass {
    public static void main(String[] args) {
        System.out.println("Hello spring 1");

        Student s1 = new Student(); //default constructior
        System.out.println("s1 is :" + s1);

        s1.studentId = 123;
        s1.name = "Sam";
        s1.dob = "12/23/2002";
        s1.Gender = "Male";
        s1.email = "sam123@gmail.com";
        s1.Grade = "10th";

        System.out.println(s1);

        Student s2 = new Student(321,"Sai","11/2/2000","sai1@gmail.com","male","10th");
        System.out.println("Parameterized constructor" + s2);

        Student s3 = new Student(); // without static
        s3.simplemethod1();
        Student.simplemethod2(); // with static
    }
}
