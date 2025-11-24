package inheritenceexample;

public class MainClass {
    public static void main(String[] args) {
        Animal animal = new Animal();
        animal.breath();
        animal.see();
        animal.smell();

        System.out.println("---------------------------Human child class ---------------------");
        Human human = new Human();
        human.talk();
        human.see();
        human.breath();
        human.smell();
        System.out.println("---------------------------Bird ---------------------");

        Bird bird = new Bird();
        bird.fly();
        bird.see();
        bird.breath();
        bird.smell();

        System.out.println("---------------------------Dog ---------------------");
        Dog dog = new Dog();
        dog.bark();
        dog.see();
        dog.breath();
        dog.smell();

        System.out.println("---------------------------Fish ---------------------");
        Fish fish = new Fish();
        fish.swim();
        fish.see();
        fish.breath();
        fish.smell();


    }
}
