import java.util.Scanner;
import utils.ScannerIdentifier;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        LinkedListMahasiswa daftar = new LinkedListMahasiswa();

        int pilihan;

        do {
            //Print Menu
            System.out.println("\n=================================================");
            System.out.println("=================== GROUP 3 =====================");
            System.out.println("=================================================");
            System.out.println("\n=========== MANAJEMEN DATA MAHASISWA ============");
            System.out.println("1. Tambah Mahasiswa");
            System.out.println("2. Hapus Mahasiswa");
            System.out.println("3. Update Nilai Mahasiswa");
            System.out.println("4. Tampilkan Daftar Mahasiswa");
            System.out.println("5. Keluar");
            System.out.print("Pilih menu : ");
            pilihan = ScannerIdentifier.inputInt(scanner, "Pilih menu : ");

            switch (pilihan) {

                case 1 -> {
                    //Ambil data dari scanner untuk proses input
                    String nim = ScannerIdentifier.inputString(scanner, "Masukkan NIM : ");
                    String nama = ScannerIdentifier.inputString(scanner, "Masukkan Nama : ");
                    double nilai = ScannerIdentifier.inputDouble(scanner, "Masukkan Nilai : ");

                    //Proses memasukkan data sekaligus menghitung waktu yang dibutuhkan
                    daftar.tambahMahasiswa(nim, nama, nilai);
                }

                case 2 -> {
                    String nim = ScannerIdentifier.inputString(scanner, "Masukkan NIM yang ingin dihapus : ");

                    //Proses mencari data, menghapus data jika ditemukan sekaligus menghitung waktu yang dibutuhkan
                    daftar.hapusMahasiswa(nim);
                }

                case 3 -> {
                    String nim = ScannerIdentifier.inputString(scanner, "Masukkan NIM : ");
                    double nilai = ScannerIdentifier.inputDouble(scanner, "Masukkan Nilai Baru : ");

                    //Proses mencari data, mengubah data jika ditemukan sekaligus menghitung waktu yang dibutuhkan
                    daftar.updateNilai(nim, nilai);
                }

                case 4 -> daftar.tampilkanMahasiswa();

                case 5 -> System.out.println("Program selesai.");

                default -> System.out.println("Pilihan tidak tersedia.");
            }

        } while (pilihan != 5);

        scanner.close();
    }

}