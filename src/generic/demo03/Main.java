package generic.demo03;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void printList(List<?> list){
        for(Object o : list){
            System.out.println(o);
        }
    }
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();
        List<Integer> numbers = new ArrayList<>();
        numbers.add(1);
        numbers.add(2);
        List<String> names = new ArrayList<>();
        names.add("A");
        names.add("B");

        Main.printList(numbers);
        Main.printList(names);
    }
}
