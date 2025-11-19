//Nama  : ERZA ARDHYA PUTRA
//NIM   : 254107060004
//Kelas : SIB-1A
//Soal  : Soal ke-2

import java.util.Scanner;

public class Soal2_07 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Array nama barang dan harga
        String[] nama = {"Pensil", "Pulpen", "Buku", "Penghapus", "Penggaris"};
        int[] harga = {2000, 3000, 5000, 1500, 2500};

        //daftar barang dan harga
        System.out.println(" DAFTAR BARANG ");
        for (int i = 0; i < nama.length; i++) {
            System.out.println((i + 1) + ". " + nama[i] + " - Rp" + harga[i]);
        }

        //Input nama barang
        System.out.print("\nMasukkan nama barang yang ingin dicari: ");
        String cari = input.nextLine();

        boolean ditemukan = false;
        int index = -1;

        for (int i = 0; i < nama.length; i++) {
            if (cari.equalsIgnoreCase(nama[i])) { 
                ditemukan = true;
                index = i;
                break;
            }
        }

        // Hasil pencarian
        if (ditemukan) {
            System.out.println("Barang ditemukan!");
            System.out.println("Harga: Rp" + harga[index]);
        } else {
            System.out.println("Barang tidak tersedia.");
        }
    }
}
