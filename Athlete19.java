package task_8;

import java.util.Scanner;

public class Athlete19 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan jumlah Politeknik yang mendaftar: ");
        int jumlahPoltek = sc.nextInt();
        sc.nextLine(); // bersihkan buffer

        for (int i = 1; i <= jumlahPoltek; i++) {
            System.out.println("\n=== Data Politeknik ke-" + i + " ===");
            System.out.print("Nama Politeknik: ");
            String namaPoltek = sc.nextLine();

            // Badminton
            System.out.println("\nMasukkan 5 atlet untuk cabang Badminton:");
            String badminton = "";
            for (int j = 1; j <= 5; j++) {
                System.out.print("Atlet ke-" + j + ": ");
                badminton += "- " + sc.nextLine() + "\n";
            }

            // Tenis Meja
            System.out.println("\nMasukkan 5 atlet untuk cabang Tenis Meja:");
            String tenisMeja = "";
            for (int j = 1; j <= 5; j++) {
                System.out.print("Atlet ke-" + j + ": ");
                tenisMeja += "- " + sc.nextLine() + "\n";
            }

            // Basket
            System.out.println("\nMasukkan 5 atlet untuk cabang Basket:");
            String basket = "";
            for (int j = 1; j <= 5; j++) {
                System.out.print("Atlet ke-" + j + ": ");
                basket += "- " + sc.nextLine() + "\n";
            }

            // Bola Voli
            System.out.println("\nMasukkan 5 atlet untuk cabang Bola Voli:");
            String voli = "";
            for (int j = 1; j <= 5; j++) {
                System.out.print("Atlet ke-" + j + ": ");
                voli += "- " + sc.nextLine() + "\n";
            }

            // Output hasil
            System.out.println("\n===== DATA ATLET PORSEMI 2024 =====");
            System.out.println("Politeknik: " + namaPoltek);
            System.out.println("\nCabang Badminton:\n" + badminton);
            System.out.println("Cabang Tenis Meja:\n" + tenisMeja);
            System.out.println("Cabang Basket:\n" + basket);
            System.out.println("Cabang Bola Voli:\n" + voli);
        }

        sc.close();
    }
}
