package interfaceexample;

public class SampleClass implements SampleInterface {
    @Override
    public void demo1() {
        System.out.println("abc is implementation" + SampleClass.abc);
        System.out.println("demo1 implementation inside the SampleClass");
    }

    @Override
    public void demo2() {
        System.out.println("abc is implementation" + SampleClass.xyz);
        System.out.println("demo2 implementation inside the SampleClass");
    }
}
