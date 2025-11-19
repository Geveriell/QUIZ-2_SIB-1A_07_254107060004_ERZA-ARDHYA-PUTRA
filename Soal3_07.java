//Nama  : ERZA ARDHYA PUTRA
//NIM   : 254107060004
//Kelas : SIB-1A
//Soal  : Soal ke-3

import java.util.Scanner;

public class Soal3_07 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // denah kursiarray 2D
        char[][] kursi = new char[5][6];

        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 6; j++) {
                kursi[i][j] = 'O';
            }
        }

        int pilihan;

        do {
            System.out.println("\n  MENU  ");
            System.out.println("1. Tampilkan denah kursi");
            System.out.println("2. Pesan kursi");
            System.out.println("3. Batalkan pemesanan kursi");
            System.out.println("4. Hitung jumlah kursi kosong dan terisi");
            System.out.println("5. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = input.nextInt();

            switch (pilihan) {

                case 1:
                    // denah kursi
                    System.out.println("\n  DENAH KURSI  ");
                    for (int i = 0; i < 5; i++) {
                        for (int j = 0; j < 6; j++) {
                            System.out.print(kursi[i][j] + " ");
                        }
                        System.out.println();
                    }
                    break;

                case 2:
                    System.out.print("Masukkan baris (0-4): ");
                    int barisPesan = input.nextInt();
                    System.out.print("Masukkan kolom (0-5): ");
                    int kolomPesan = input.nextInt();

                    if (kursi[barisPesan][kolomPesan] == 'O') {
                        kursi[barisPesan][kolomPesan] = 'X';
                        System.out.println("Kursi berhasil dipesan!");
                    } else {
                        System.out.println("Kursi sudah terisi!");
                    }
                    break;

                case 3:
                    System.out.print("Masukkan baris (0-4): ");
                    int barisBatal = input.nextInt();
                    System.out.print("Masukkan kolom (0-5): ");
                    int kolomBatal = input.nextInt();

                    if (kursi[barisBatal][kolomBatal] == 'X') {
                        kursi[barisBatal][kolomBatal] = 'O';
                        System.out.println("Pemesanan kursi dibatalkan.");
                    } else {
                        System.out.println("Kursi memang kosong, tidak bisa dibatalkan.");
                    }
                    break;

                case 4:
                    int kosong = 0;
                    int terisi = 0;

                    for (int i = 0; i < 5; i++) {
                        for (int j = 0; j < 6; j++) {
                            if (kursi[i][j] == 'O') {
                                kosong++;
                            } else {
                                terisi++;
                            }
                        }
                    }

                    System.out.println("Jumlah kursi kosong : " + kosong);
                    System.out.println("Jumlah kursi terisi : " + terisi);
                    break;

                case 5:
                    System.out.println("Keluar");
                    break;

                default:
                    System.out.println("Pilihan tidak valid!");
            }

        } while (pilihan != 5);
    }
}
