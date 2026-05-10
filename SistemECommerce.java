package com.juaracoding;

import java.util.Scanner;

public class SistemECommerce {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // 1. Inisialisasi Data Produk (Array)
        String[] kategori = { "Laptop", "Smartphone", "Tablet", "Aksesori", "Smartwatch" };
        int[] stok = { 10, 15, 20, 50, 25 };
        double[] harga = { 10000000.0, 5000000.0, 3000000.0, 500000.0, 1500000.0 };

        double totalBelanjaAwal = 0;

        System.out.println("=== Selamat Datang di Java-Tech Gadget ===");

        // 2. Proses Pembelian
        System.out.print("Masukkan jumlah jenis produk yang ingin dibeli: ");
        int jumlahJenis = input.nextInt();

        for (int i = 1; i <= jumlahJenis; i++) {
            System.out.println("\nItem " + i + ":");
            System.out.println("Daftar Produk:");
            for (int j = 0; j < kategori.length; j++) {
                System.out.println(j + ": " + kategori[j] + " (Stok: " + stok[j] + " | Harga: Rp " + harga[j] + ")");
            }

            System.out.print("Pilih kategori (0-4): ");
            int pilihan = input.nextInt();

            if (pilihan < 0 || pilihan >= kategori.length) {
                System.out.println("Kategori tidak valid!");
                continue;
            }

            System.out.print("Jumlah yang ingin dibeli: ");
            int jumlahBeli = input.nextInt();

            if (jumlahBeli <= 0) {
                System.out.println("(Jumlah harus lebih dari 0!)");
            } else if (jumlahBeli > stok[pilihan]) {
                System.out.println(
                        "(Stok tidak cukup! Stok " + kategori[pilihan] + " hanya tersisa " + stok[pilihan] + ")");
            } else {
                stok[pilihan] -= jumlahBeli;
                double subtotal = jumlahBeli * harga[pilihan];
                totalBelanjaAwal += subtotal;
                System.out.println("(Berhasil ditambahkan: " + jumlahBeli + " " + kategori[pilihan] + ")");
            }
        }

        // 3. Kategori Member (Switch Case)
        System.out.print("\n--- STATUS PEMBAYARAN ---\nStatus Member (Gold/Silver/Bronze/None): ");
        String statusMember = input.next().toLowerCase();

        double diskonMemberPersen = 0;
        switch (statusMember) {
            case "gold":
                diskonMemberPersen = 0.15;
                break;
            case "silver":
                diskonMemberPersen = 0.10;
                break;
            case "bronze":
                diskonMemberPersen = 0.05;
                break;
            default:
                diskonMemberPersen = 0.0;
                break;
        }

        double nominalDiskonMember = totalBelanjaAwal * diskonMemberPersen;
        double totalSetelahMember = totalBelanjaAwal - nominalDiskonMember;

        // 4. Logika Diskon Progresif (Nested IF)
        double potonganVolume = 0;
        if (totalSetelahMember > 5000000) {
            if (totalSetelahMember > 10000000) {
                potonganVolume = 500000;
            } else {
                potonganVolume = 200000;
            }
        }

        double totalAkhir = totalSetelahMember - potonganVolume;

        // 5. Output Akhir
        System.out.println("\n=======================================");
        System.out.println("          RINGKASAN PESANAN          ");
        System.out.println("=======================================");
        System.out.printf("Total Belanja Awal      : Rp %,.0f\n", totalBelanjaAwal);
        System.out.printf("Diskon Member (%s)    : Rp %,.0f\n", statusMember.toUpperCase(), nominalDiskonMember);
        System.out.printf("Potongan Volume         : Rp %,.0f\n", potonganVolume);
        System.out.println("---------------------------------------");
        System.out.printf("TOTAL AKHIR             : Rp %,.0f\n", totalAkhir);
        System.out.println("=======================================");

        System.out.println("\nSisa Stok Akhir Gudang:");
        for (int k = 0; k < kategori.length; k++) {
            System.out.println("- " + kategori[k] + ": " + stok[k]);
        }

        input.close();
    }
}
