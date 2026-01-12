package exception;

public class DemoThrowsException {
    public static void div(int a, int b) throws Exception {
        if(b == 0){
            throw new Exception("Khong the chia cho so 0");
        }
        System.out.println(a/b);
    }

    public static void main(String[] args) throws Exception {
        div(1,2);
    }
//    public static void main(String[] args) {
//        try {
//            div(19,0);
//        } catch (Exception e) {
//            throw new RuntimeException(e);
//        }
//    }
}
