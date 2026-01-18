
// Stack - TextEditorUndoRedo 
// Queue - 
// Single Linked List 

import java.util.Scanner;

public class MainMenu {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int pilihan;

        do {
            System.out.println("\n=== PRAKTIKUM STRUKTUR DATA ===");
            System.out.println("1. Stack - Undo / Redo Editor Teks");
            System.out.println("2. Queue - Sistem Manajemen Antrean");
            System.out.println("3. Linked List - Manajemen Data Mahasiswa");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");

            while (!sc.hasNextInt()) {
                System.out.print("Input harus angka. Pilih menu: ");
                sc.next();
            }

            pilihan = sc.nextInt();

            switch (pilihan) {
                case 1:
                    TextEditorUndoRedo.main(null);
                    break;
                case 2:
                    SistemAntrianQueue.main(null);
                    break;
                case 3:
                    ManajemenMahasiswaLinkedList.main(null);
                    break;
                case 0:
                    System.out.println("Keluar...");
                    break;
                default:
                    System.out.println("Menu tidak valid.");
            }

        } while (pilihan != 0);

        sc.close();
    }
}
