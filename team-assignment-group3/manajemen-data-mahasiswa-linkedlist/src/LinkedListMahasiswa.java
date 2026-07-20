import utils.NanoToMs;

public class LinkedListMahasiswa {
    private Node head;

    // Tambah mahasiswa
    public void tambahMahasiswa(String nim, String nama, double nilai) {
        long start = System.nanoTime();

        Mahasiswa mhs = new Mahasiswa(nim, nama, nilai);
        Node baru = new Node(mhs);

        if (head == null) {
            head = baru; //membuat data baru di awal head
        } else {
            //Menambahkan data baru di tempat yang kosong
            Node bantu = head;
            while (bantu.next != null) {
                bantu = bantu.next;
            }
            bantu.next = baru;
        }
        long finish = System.nanoTime() - start;

        System.out.println("Data mahasiswa berhasil ditambahkan.");
        System.out.print("Total waktu eksekusi tambah data: ");
        System.out.printf("%-20s", NanoToMs.toMs(finish));
        System.out.println("");
    }

    // Hapus mahasiswa berdasarkan NIM
    public void hapusMahasiswa(String nim) {
        long start = System.nanoTime();

        if (head == null) {
            //Print out error message jika data kosong
            System.out.println("Daftar mahasiswa masih kosong.");
            return;
        }

        if (head.data.nim.equals(nim)) {
            //Menghapus data dengan kode 'nim'
            head = head.next;
            System.out.println("Data mahasiswa berhasil dihapus.");
            return;
        }

        Node bantu = head;

        while (bantu.next != null && !bantu.next.data.nim.equals(nim)) {
            bantu = bantu.next;
        }

        if (bantu.next == null) {
            //Print message jika data mahasiswa tidak ditemukan
            System.out.println("Mahasiswa tidak ditemukan.");
        } else {
            //Data mahasiswa yang ditemukan di hapus
            bantu.next = bantu.next.next;
            long finish = System.nanoTime() - start;

            System.out.println("Data mahasiswa berhasil dihapus.");

            System.out.print("Total waktu eksekusi hapus data: ");
            System.out.printf("%-20s", NanoToMs.toMs(finish));
            System.out.println("");
        }
    }

    // Update nilai mahasiswa
    public void updateNilai(String nim, double nilaiBaru) {
        long start = System.nanoTime();

        Node bantu = head;

        while (bantu != null) {
            //Mencari data Mahasiwa dengan NIM
            if (bantu.data.nim.equals(nim)) {
                //Data Mahasiswa yang ditemukan di edit
                bantu.data.nilai = nilaiBaru;
                System.out.println("Nilai berhasil diperbarui.");
                long finish = System.nanoTime() - start;

                System.out.print("Total waktu eksekusi update data: ");
                System.out.printf("%-20s", NanoToMs.toMs(finish));
                System.out.println("");
                return;
            }
            bantu = bantu.next;
        }

        //Error message jika data mahasiwa tidak ditemukan
        System.out.println("Mahasiswa tidak ditemukan.");
    }

    // Tampilkan daftar mahasiswa
    public void tampilkanMahasiswa() {
        if (head == null) {
            //Error message jika data kosong
            System.out.println("Daftar mahasiswa masih kosong.");
            return;
        }

        Node bantu = head;

        System.out.println("\n=================================================");
        System.out.printf("%-12s %-20s %-8s\n", "NIM", "Nama", "Nilai");
        System.out.println("=================================================");

        while (bantu != null) {
            //Print out data mahasiswa
            System.out.printf("%-12s %-20s %-8.2f\n",
                    bantu.data.nim,
                    bantu.data.nama,
                    bantu.data.nilai);
            bantu = bantu.next;
        }

        System.out.println("=================================================");
    }
}