package abstractionexample;

public class MainClass {
    public static void main(String[] args) {
        //AbstractClass abstractClass = new AbstractClass() { cannot creat for abstract class
        ConcreteClass concreteClass = new ConcreteClass();
        concreteClass.demo();
        concreteClass.demo2();
    }
}
