package exception;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.println("Nhap vao so chia");
            int n = sc.nextInt();
            System.out.println("Nhap vaos so bi chia");
            int m = sc.nextInt();
            System.out.println(n + "/"+ m + "=" +n/m);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        } finally{
            System.out.println("Da xong");
        }
        System.out.println("HIHIH");

    }
}
