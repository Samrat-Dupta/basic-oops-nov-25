package inheritenceexample;

public class Human extends Animal{
    public void talk(){
        System.out.println("Human can talk");
    }
    @Override
    public void see(){
        System.out.println("Human can see");
    }
    @Override
    public void smell(){
        System.out.println("Human can smell");
    }
    @Override
    public void breath(){
        System.out.println("Human can breath");
    }
}
