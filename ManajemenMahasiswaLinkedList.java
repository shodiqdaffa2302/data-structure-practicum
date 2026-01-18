import java.util.Scanner;

public class ManajemenMahasiswaLinkedList {

    static class Node {
        String nim;
        String nama;
        int nilai;
        Node next;

        Node(String nim, String nama, int nilai) {
            this.nim = nim;
            this.nama = nama;
            this.nilai = nilai;
            this.next = null;
        }
    }

    private Node head;

    public ManajemenMahasiswaLinkedList() {
        head = null;
    }

    public void tambahMahasiswa(String nim, String nama, int nilai) {
        Node baru = new Node(nim, nama, nilai);

        if (head == null) {
            head = baru;
        } else {
            Node current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = baru;
        }
    }

    public boolean hapusMahasiswa(String nim) {
        if (head == null) return false;

        if (head.nim.equals(nim)) {
            head = head.next;
            return true;
        }

        Node prev = head;
        Node current = head.next;

        while (current != null) {
            if (current.nim.equals(nim)) {
                prev.next = current.next;
                return true;
            }
            prev = current;
            current = current.next;
        }

        return false;
    }

    public boolean updateNilai(String nim, int nilaiBaru) {
        Node current = head;

        while (current != null) {
            if (current.nim.equals(nim)) {
                current.nilai = nilaiBaru;
                return true;
            }
            current = current.next;
        }

        return false;
    }

    public void tampilkanMahasiswa() {
        if (head == null) {
            System.out.println("Data mahasiswa kosong.");
            return;
        }

        Node current = head;
        int no = 1;

        while (current != null) {
            System.out.println(no + ". NIM: " + current.nim +
                    ", Nama: " + current.nama +
                    ", Nilai: " + current.nilai);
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
        ManajemenMahasiswaLinkedList data = new ManajemenMahasiswaLinkedList();
        int pilihan;

        do {
            System.out.println("\n=== Manajemen Data Mahasiswa (Linked List) ===");
            System.out.println("1. Tambah Mahasiswa");
            System.out.println("2. Hapus Mahasiswa");
            System.out.println("3. Update Nilai");
            System.out.println("4. Tampilkan Data");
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
                    System.out.print("NIM: ");
                    String nim = sc.nextLine();
                    System.out.print("Nama: ");
                    String nama = sc.nextLine();
                    System.out.print("Nilai: ");
                    int nilai = sc.nextInt();
                    sc.nextLine();
                    data.tambahMahasiswa(nim, nama, nilai);
                    System.out.println("Data berhasil ditambahkan.");
                    break;

                case 2:
                    System.out.print("Masukkan NIM: ");
                    if (data.hapusMahasiswa(sc.nextLine())) {
                        System.out.println("Data berhasil dihapus.");
                    } else {
                        System.out.println("NIM tidak ditemukan.");
                    }
                    break;

                case 3:
                    System.out.print("Masukkan NIM: ");
                    String nimUpdate = sc.nextLine();
                    System.out.print("Nilai baru: ");
                    int nilaiBaru = sc.nextInt();
                    sc.nextLine();

                    if (data.updateNilai(nimUpdate, nilaiBaru)) {
                        System.out.println("Nilai berhasil diupdate.");
                    } else {
                        System.out.println("NIM tidak ditemukan.");
                    }
                    break;

                case 4:
                    data.tampilkanMahasiswa();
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
