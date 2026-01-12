package generic.demo02;

public class DemoGenericMethod {
    public static <T> T getValueFirstElementInArray(T[] array){
        return array[0];
    }
}
