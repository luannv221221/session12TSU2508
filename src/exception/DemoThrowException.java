package exception;

public class DemoThrowException {
    public static void main(String[] args) {
        check(10);
    }
    public static void check(int number){
       if(number != 0){
           throw new ArithmeticException("So phai khac 0");
       }
    }
}
