package generic.demo02;

public class Main {
    public static void main(String[] args) {
        Integer[] numbers = {1,2,3,4,5,6,7,8,9,10};
        String[] names = {"A","B","C","D","E","F","G"};
        Double[] values = {1.2,10.6};

        System.out.println(DemoGenericMethod.getValueFirstElementInArray(numbers));
        System.out.println(DemoGenericMethod.getValueFirstElementInArray(names));
    }
}
