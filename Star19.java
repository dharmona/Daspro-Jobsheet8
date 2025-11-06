package practice_8;

import java.util.Scanner;

public class Star19 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Masukan nilai n: ");
        int n = scan.nextInt();

        for (int i = 0; i < n; i++) {
            System.out.print("*");
        }
    }
}
