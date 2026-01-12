package java8.lambda;

public class Main {
    public static void main(String[] args) {
        IDemo iDemo = new IDemo() {
            @Override
            public void hello(String name) {
                System.out.println("hello" + name);
            }
        };
        iDemo.hello("Nguyen Van A");

        IDemo iDemo2 = (name)-> System.out.println("hello"+name);
        iDemo2.hello("Nguyen Van B");

    }
}
