//Nama  : ERZA ARDHYA PUTRA
//NIM   : 254107060004
//Kelas : SIB-1A
//Soal  : Soal ke-1

import java.util.Scanner;

public class Soal1_07 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        //jumlah elemen array
        System.out.print("Masukkan jumlah elemen array: ");
        int n = input.nextInt();

        int[] array = new int[n];

        // Input elemen
        System.out.println("Masukkan " + n + " bilangan bulat:");
        for (int i = 0; i < n; i++) {
            System.out.print("Bilangan ke-" + (i + 1) + ": "); // ⬅ tambahan tampilan
            array[i] = input.nextInt();
        }

        int jumlahGenap = 0;
        int jumlahGanjil = 0;

        // Menghitung banyaknya bilangan ganjil gnap
        for (int angka : array) {
            if (angka % 2 == 0) {
                jumlahGenap++;
            } else {
                jumlahGanjil++;
            }
        }

        //hasil
        System.out.println("Jumlah bilangan genap : " + jumlahGenap);
        System.out.println("Jumlah bilangan ganjil: " + jumlahGanjil);

        // Menampilkan bilangan genap
        System.out.print("Daftar bilangan genap : ");
        for (int angka : array) {
            if (angka % 2 == 0) {
                System.out.print(angka + " ");
            }
        }

        // Menampilkan bilangan ganjil
        System.out.print("\nDaftar bilangan ganjil: ");
        for (int angka : array) {
            if (angka % 2 != 0) {
                System.out.print(angka + " ");
            }
        }

        System.out.println();
    }
}
