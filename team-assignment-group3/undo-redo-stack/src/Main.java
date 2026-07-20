import java.util.Scanner;
import utils.ScannerIdentifier;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        TextEditorStack editor = new TextEditorStack();

        int pilihan;

        do {
            //Print Menu
            System.out.println("\n=================================================");
            System.out.println("=================== GROUP 3 =====================");
            System.out.println("=================================================");
            System.out.println("\n============ STACK EDITOR UNDO REDO ============");
            System.out.println("1. Tambah Teks");
            System.out.println("2. Undo");
            System.out.println("3. Redo");
            System.out.println("4. Tampilkan Teks");
            System.out.println("5. Keluar");
            System.out.print("Pilih menu: ");

            //Menerima input menu
            pilihan = ScannerIdentifier.inputInt(scanner, "Pilih menu : ");

            switch (pilihan) {
                case 1 -> {
                    //Penambahan text
                    String teks = ScannerIdentifier.inputString(scanner, "Masukkan Teks : ");

                    //Menambahkan teks sekaligus menghitung waktu tambah teks
                    
                    editor.addText(teks);
                    
                }

                case 2 -> {
                    //proses melakukan undo pada teks sekaligus menghitung waktu undo
                    editor.undo();
                }

                case 3 -> {
                    //proses melakukan redo pada teks sekaligus menghitung waktu undo
                    editor.redo();
                }

                case 4 -> editor.showText(); //Menampilkan text saat ini

                case 5 -> System.out.println("Program selesai.");

                default -> System.out.println("Pilihan tidak valid.");
            }

        } while (pilihan != 5);

        scanner.close();
    }

    //Helper untuk mengubah waktu menjadi second
    private static double toMs(long nanoSeconds) {
        return nanoSeconds / 1_000_000.0;
    }
}