// sebuah program yang digunakan untuk menghitung biaya perjalanan transportasi
// berdasarkan jenis kendaraan dan jarak tempuh. sebelum dapat menggunakan
// aplikasi ini, pengguna harus mengonfirmasi bahwa mereka adalah pengguna.
// terdaftar atau bukan
// kriteria
// 1.jika pengguna menjawab "ya", maka tampian menu pilihan transportasi
// berikut :
// MENU TRANSPORTASI
// 1. mobil
// 2. motor
// 3. sepeda
// 4. exit
// masukin pilihan anda :

// 2.berdasarkan pilihan kendaraan :
// mobil -> biaya = 5000 * jarak
// motor -> biaya = 3000 * jarak
// sepeda -> biaya = 1000 * jarak

// 3.program meminta input jarak tempuh (km) dan menghitung biaya.
// 4.setelah dihitung, tampilkan kategori biaya menggunakan percabangan if else
// if else
// biaya > 50.000 -> "perjalanan jauh"
// biaya 20.000 - 50.000 -> "perjalanan sedang"
// biaya < 20.000 -> "perjalanan dekat"
// jika jarak negatif, tampilkan "jarak tidak valid"
import java.util.Scanner;

public class tugas {
    public static void main(String[] args) {
        Scanner ns = new Scanner(System.in);

        System.out.println("apakah anda pengguna terdaftar : ");
        String confirm = ns.nextLine();

        if (confirm.toLowerCase().equals("ya")) {
            System.out.println("MENU TRANSPORTASI");
            System.out.println("1. mobil");
            System.out.println("2. motor");
            System.out.println("3. sepeda");
            System.out.println("4. exit");
            System.out.println("masukkan pilihan : ");
            int pilihan = ns.nextInt();

            if (pilihan >= 1 && pilihan <= 3) {
                System.out.println("masukkan jarak tempuh (km) : ");
                int jarak = ns.nextInt();
                int biaya = 0;

                switch (pilihan) {
                    case 1:
                        biaya = 5000 * jarak;
                        break;
                    case 2:
                        biaya = 3000 * jarak;
                        break;
                    case 3:
                        biaya = 1000 * jarak;
                        break;
                }

                if (jarak < 0) {
                    System.out.println("jarak tidak valid");
                } else {
                    System.out.println("biaya perjalanan: " + biaya);
                    if (biaya > 50000) {
                        System.out.println("perjalanan jauh");
                    } else if (biaya >= 20000 && biaya <= 50000) {
                        System.out.println("perjalanan sedang");
                    } else {
                        System.out.println("perjalanan dekat");
                    }
                }
            } else if (pilihan == 4) {
                // exit
            } else {
                System.out.println("inputan salah");
            }

        } else {
            System.out.println("tidak ada akses");
        }
        ns.close();
    }
}