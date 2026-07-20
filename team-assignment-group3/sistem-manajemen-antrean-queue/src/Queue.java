import utils.NanoToMs;

public class Queue {

    private Node front;
    private Node rear;
    private int jumlah = 0; //Mendeteksi total antrian yang masuk

    // Enqueue
    public void enqueue(String nama) {
        long start = System.nanoTime();

        //Membuat Node untuk antrian
        Node baru = new Node(nama);

        if (front == null) {
            front = rear = baru;
        } else {
            rear.next = baru;
            rear = baru;
        }
        long finish = System.nanoTime() - start;

        //Menambahkan data jumlah menjadi jumlah +1;
        jumlah++;
        System.out.println("Data pelanggan ditambahkan ke antrian!");
        System.out.print("Total waktu eksekusi enqueue: ");
        System.out.printf("%-20s", NanoToMs.toMs(finish));
        System.out.println("");
    }

    // Dequeue
    public void dequeue() {
        long start = System.nanoTime();

        if (front == null) {
            //Print out error message saat jumlah node kosong.
            System.out.println("Antrian kosong.");
            return;
        }

        //Proses membuang antrian paling terakhir
        Node keluar = front;
        front = front.next;

        if (front == null)
            rear = null;

        keluar.next = null;
        long finish = System.nanoTime() - start;

        //Mengurangi data jumlah menjadi jumlah -1;
        jumlah--;

        if (keluar != null) {
                        System.out.println("\nMelayani pelanggan "
                                + keluar.namaPelanggan);
        }

        System.out.print("Total waktu eksekusi dequeue: ");
        System.out.printf("%-20s", NanoToMs.toMs(finish));
        System.out.println("");
    }

    // Menampilkan Antrian
    public void display() {

        if (front == null) {
            //Menampilkan pesan error jika data antrian kosong
            System.out.println("Antrian kosong.");
            return;
        }

        Node temp = front;

        System.out.println("Daftar antrian selanjutnya : ");

        int number = 1;
        while (temp != null) {
            //Menampilkan data Antrian yang ada sampai terakhir
            System.out.println(number + "." + temp.namaPelanggan);
            
            number++;
            temp = temp.next;
        }

        //menampilkan jumlah antrian.
        System.out.println("Jumlah Antrian : " + jumlah);
    }

    public int getJumlah() {
        return jumlah;
    }

}