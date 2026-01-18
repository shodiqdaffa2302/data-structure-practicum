import java.util.Scanner;

public class SistemAntrianQueue {

    static class Node {
        String nama;
        Node next;

        Node(String nama) {
            this.nama = nama;
            this.next = null;
        }
    }

    private Node depan;
    private Node belakang;
    private int jumlah;

    public SistemAntrianQueue() {
        depan = belakang = null;
        jumlah = 0;
    }

    public void tambahAntrian(String nama) {
        Node baru = new Node(nama);

        if (depan == null) {
            depan = belakang = baru;
        } else {
            belakang.next = baru;
            belakang = baru;
        }
        jumlah++;
    }

    public String panggilAntrian() {
        if (depan == null) return null;

        String nama = depan.nama;
        depan = depan.next;

        if (depan == null) {
            belakang = null;
        }

        jumlah--;
        return nama;
    }

    // 🔴 DIUBAH: TEKS OUTPUT LIST
    public void tampilkanAntrian() {
        if (depan == null) {
            System.out.println("Pelanggan dalam antrean:");
            System.out.println("(Kosong)");
            return;
        }

        System.out.println("Pelanggan dalam antrean:");
        Node current = depan;
        int no = 1;

        while (current != null) {
            System.out.println(no + ". " + current.nama);
            current = current.next;
            no++;
        }
    }

    private static void printGap() {
        System.out.println();
        System.out.println("----------------------------------------");
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        SistemAntrianQueue antrian = new SistemAntrianQueue();
        int pilihan;

        do {
            System.out.println("\n=== Sistem Manajemen Antrean (Queue) ===");
            System.out.println("1. Tambah Antrian");
            System.out.println("2. Panggil Antrian");
            System.out.println("3. Lihat Antrian");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");

            while (!sc.hasNextInt()) {
                System.out.print("Input harus angka. Pilih menu: ");
                sc.next();
            }

            pilihan = sc.nextInt();
            sc.nextLine();
            printGap();

            switch (pilihan) {
                case 1:
                    System.out.print("Masukkan nama: ");
                    String nama = sc.nextLine();

                    if (nama.trim().isEmpty()) {
                        System.out.println("Nama tidak boleh kosong.");
                    } else {
                        antrian.tambahAntrian(nama);
                        System.out.println("Berhasil ditambahkan ke antrean.");
                    }
                    break;

                case 2:
                    String dipanggil = antrian.panggilAntrian();
                    if (dipanggil == null) {
                        System.out.println("Antrean kosong.");
                    } else {
                        // 🔴 DIUBAH: TEKS SAAT DEQUEUE
                        System.out.println("Melayani pelanggan: " + dipanggil);
                        antrian.tampilkanAntrian();
                    }
                    break;

                case 3:
                    antrian.tampilkanAntrian();
                    break;

                case 0:
                    System.out.println("Keluar...");
                    break;

                default:
                    System.out.println("Menu tidak valid.");
            }

        } while (pilihan != 0);

        // sc.close();
    }
}
