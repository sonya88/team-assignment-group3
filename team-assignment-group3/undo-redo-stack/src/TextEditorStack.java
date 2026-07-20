import java.util.Stack;
import utils.NanoToMs;

public class TextEditorStack {
    private String text;
    private Stack<String> undoStack;
    private Stack<String> redoStack;

    // Constructor
    public TextEditorStack() {
        text = "";
        undoStack = new Stack<>();
        redoStack = new Stack<>();
    }

    // Menambahkan teks
    public void addText(String newText) {
        long start = System.nanoTime();

        undoStack.push(text); // Simpan kondisi sebelumnya

        if (text.isEmpty()) { //Cek apakah data kosong atau tidak
            text = newText;
        } else {
            text += " " + newText; // Tambahkan spasi antar teks
        }

        redoStack.clear(); // Redo dihapus jika ada perubahan baru
        long finish = System.nanoTime() - start;

        System.out.println("Teks berhasil ditambahkan.");
        System.out.print("Total waktu penambahan teks : ");
                    System.out.printf("%-20s", NanoToMs.toMs(finish));
                    System.out.println("");
    }

    // proses Undo
    public void undo() {
        long start = System.nanoTime();

        if (!undoStack.isEmpty()) { //Cek jika history undo ada
            redoStack.push(text);
            text = undoStack.pop();

            long finish = System.nanoTime() - start;
            System.out.println("Undo berhasil.");
            
            System.out.print("Total waktu undo teks : ");
            System.out.printf("%-20s", NanoToMs.toMs(finish));
            System.out.println("");

            showText(); //Menampilkan kondisi text saat ini
        } else {
            System.out.println("Tidak ada histori untuk Undo.");
        }
    }

    // Redo
    public void redo() {
        long start = System.nanoTime();

        if (!redoStack.isEmpty()) { //Cek jika history redo ada
            undoStack.push(text);
            text = redoStack.pop();
            long finish = System.nanoTime() - start;

            System.out.println("Redo berhasil.");

            System.out.print("Total waktu redo teks : ");
            System.out.printf("%-20s", NanoToMs.toMs(finish));
            System.out.println("");
            showText(); //Menampilkan kondisi text saat ini
        } else {
            System.out.println("Tidak ada histori untuk Redo.");
        }
    }

    // Menampilkan teks
    public void showText() {
        System.out.println("Isi Teks Saat Ini: " + text);
    }
}