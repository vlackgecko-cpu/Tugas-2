package Tugas.Gajikaryawan;

import java.util.Scanner;

public class main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        String golongan;
        int lembur;
        double gaji = 0, bonus = 0, total;

        System.out.print("Masukkan Golongan (A/B/C): ");
        golongan = input.nextLine();

        System.out.print("Masukkan Jam Lembur: ");
        lembur = input.nextInt();

        // Gaji pokok
        if (golongan.equalsIgnoreCase("A")) {
            gaji = 5000000;
        } else if (golongan.equalsIgnoreCase("B")) {
            gaji = 6500000;
        } else if (golongan.equalsIgnoreCase("C")) {
            gaji = 9500000;
        }

        // Bonus lembur
        if (lembur == 1) {
            bonus = gaji * 0.30;
        } else if (lembur == 2) {
            bonus = gaji * 0.32;
        } else if (lembur == 3) {
            bonus = gaji * 0.34;
        } else if (lembur == 4) {
            bonus = gaji * 0.36;
        } else if (lembur >= 5) {
            bonus = gaji * 0.38;
        }

        total = gaji + bonus;

        System.out.println("Total Penghasilan : Rp " + total);

        input.close();
    }
}