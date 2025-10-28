package Tugas_1;

import java.util.Scanner;

public class NotaRestoran {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== APLIKASI NOTA RESTORAN SEDERHANA ===");
        System.out.print("Masukkan jumlah menu yang dipesan: ");
        int jumlahMenu = input.nextInt();
        input.nextLine(); // buang newline

        String[] namaMenu = new String[jumlahMenu];
        double[] hargaMenu = new double[jumlahMenu];
        int[] jumlahPesanan = new int[jumlahMenu];
        double total = 0;

        // Input menu
        for (int i = 0; i < jumlahMenu; i++) {
            System.out.println("\nMenu ke-" + (i + 1));
            System.out.print("Nama menu: ");
            namaMenu[i] = input.nextLine();

            System.out.print("Harga satuan (Rp): ");
            hargaMenu[i] = input.nextDouble();

            System.out.print("Jumlah dipesan: ");
            jumlahPesanan[i] = input.nextInt();
            input.nextLine(); // buang newline

            total += hargaMenu[i] * jumlahPesanan[i];
        }

        // Tampilkan nota
        System.out.println("\n=== NOTA PEMBELIAN ===");
        System.out.printf("%-15s %-10s %-10s%n", "Nama Menu", "Jumlah", "Subtotal");
        System.out.println("-----------------------------------------");

        for (int i = 0; i < jumlahMenu; i++) {
            double subtotal = hargaMenu[i] * jumlahPesanan[i]; //live template
            System.out.printf("%-15s %-10d Rp%.0f%n", namaMenu[i], jumlahPesanan[i], subtotal);
        }

        System.out.println("-----------------------------------------");
        System.out.println("Total Bayar: Rp" + total);
        System.out.println("Terima kasih sudah makan di sini!");

        input.close();
    }
}
