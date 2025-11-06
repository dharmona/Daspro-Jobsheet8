package practice_8;

import java.util.Scanner;

public class RataNilai19 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int i, j;
        float nilai = 0, totalNilai = 0, rataNilai = 0;

        i = 1;

        while (i<=5) {
            totalNilai = 0;
            j = 1;

            while (j<=5) {
                System.out.print("Masukan nilai mahasiswa ke " + i + ", mata pelajaran " + j + ":");
                nilai = sc.nextFloat();
                totalNilai += nilai;
                j++;
            }

            System.out.println();
            rataNilai = totalNilai / 5;
            i++;
        }

        System.out.println(rataNilai);
    }
}
