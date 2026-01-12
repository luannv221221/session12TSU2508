package colection.comparable;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Emp emp = new Emp("A",10,50);
        Emp emp2 = new Emp("B",9,60);
        Emp emp3 = new Emp("C",11,50);

        List<Emp> list = new ArrayList<>();
        list.add(emp);
        list.add(emp2);
        list.add(emp3);
        // Sap xep
        Collections.sort(list);
       for (Emp e : list) {
           System.out.println(e.toString());
       }
    }
}
