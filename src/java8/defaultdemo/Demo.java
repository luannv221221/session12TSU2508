package java8.defaultdemo;

public interface Demo {

    void demo();

    default void demo2(){
        System.out.println("hello");
    }
    static void demo3(){
        System.out.println("Static");
    }
}
