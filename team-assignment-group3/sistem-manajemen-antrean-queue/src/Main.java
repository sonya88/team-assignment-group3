import java.util.Scanner;
import utils.ScannerIdentifier;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Queue antrian = new Queue(); //definisi Queue

        int pilih;

        do {
            //Print menu, yang akan di loop terus menerus jika inputan bukan angka 5.
            System.out.println("\n=================================================");
            System.out.println("=================== GROUP 3 =====================");
            System.out.println("=================================================");
            System.out.println("\n=========== SISTEM MANAJEMEN ANTRIAN ============");
            System.out.println("1. Tambah Antrian");
            System.out.println("2. Layani Pelanggan");
            System.out.println("3. Tampilkan Antrian");
            System.out.println("4. Keluar");

            //Scanner untuk mendapatkan nilai pilih, dicek terlebih dahulu dengan ScannerIdentifier
            pilih = ScannerIdentifier.inputInt(scanner, "Pilih menu : ");

            switch (pilih) {

                case 1 -> {
                    //Validasi data yang dimasukkan dengan ScanIdentifier dan dimasukkan kedalam masing-masing variable.
                    String nama = ScannerIdentifier.inputString(scanner, "Masukkan Nama Pelanggan : ");

                    //proses pemasukan antrian sekaligus menghitung waktu enqueue
                    antrian.enqueue(nama);
                    break;
                }

                case 2 -> {
                    //Proses layani pelangan dengan membuang data dari Queue. sekaligus menghitung waktu untuk dequeue
                    antrian.dequeue();

                    //Menampilkan data Queue yang tersimpan setelah antrian dijalankan
                    antrian.display();
                    break;
                }

                case 3 -> {
                    //Menampilkan data Queue yang tersimpan
                    antrian.display();
                    break;
                }

                case 4 -> {
                    //Menampilkan pesan saat program di close
                    System.out.println("Program akan keluar.");
                    break;
                }

                //print pesan error menu tidak tersedia
                default -> System.out.println("Menu tidak tersedia.");

            }

        } while (pilih != 4);

        scanner.close();

    }

}