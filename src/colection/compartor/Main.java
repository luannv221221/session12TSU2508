package colection.compartor;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Emp emp = new Emp("A",19,50);
        Emp emp2 = new Emp("B",20,80);
        Emp emp3 = new Emp("C",18,20);

        List<Emp> list = new ArrayList<>();
        list.add(emp);
        list.add(emp2);
        list.add(emp3);

        for(Emp e:list){
            System.out.println(e.toString());
        }
        // sap xep theo luong tang dang
        list.sort(((o1, o2) -> (int) (o1.getSalary() - o2.getSalary())));
        System.out.println("Sap xep theo luong tang dang");
        for(Emp e:list){
            System.out.println(e.toString());
        }

        // sap xep theo luong giam dan
        list.sort(((o1, o2) -> (int) (o2.getSalary() - o1.getSalary())));
        System.out.println("Sap xep theo luong giam dan");
        for(Emp e:list){
            System.out.println(e.toString());
        }
        // sap xep theo tuoi tang dan

        list.sort(((o1, o2) -> (int) (o1.getAge() - o2.getAge())));
        System.out.println("Sap xep theo tuoi tang dan");
        for(Emp e:list){
            System.out.println(e.toString());
        }
    }
}
