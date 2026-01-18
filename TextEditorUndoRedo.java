import java.util.Scanner;
import java.util.Stack;

public class TextEditorUndoRedo {

    private String currentText;
    private final Stack<String> undoStack;
    private final Stack<String> redoStack;

    public TextEditorUndoRedo() {
        this.currentText = "";
        this.undoStack = new Stack<>();
        this.redoStack = new Stack<>();
    }

    public void appendText(String extraText) {
        undoStack.push(currentText);

        if (currentText.isEmpty()) {
            currentText = extraText;
        } else {
            currentText = currentText + " " + extraText;
        }

        redoStack.clear();
    }

    public boolean undo() {
        if (undoStack.isEmpty()) return false;
        redoStack.push(currentText);
        currentText = undoStack.pop();
        return true;
    }

    public boolean redo() {
        if (redoStack.isEmpty()) return false;
        undoStack.push(currentText);
        currentText = redoStack.pop();
        return true;
    }

    public String getCurrentText() {
        return currentText;
    }

    private static void printGap() {
        System.out.println(); 
        System.out.println("----------------------------------------");
        System.out.println(); 
    }

    private static void pause(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        TextEditorUndoRedo editor = new TextEditorUndoRedo();

        int choice;
        do {
            System.out.println("\n=== Text Editor (Undo/Redo - Stack) ===");
            System.out.println("Teks saat ini: \"" + editor.getCurrentText() + "\"");
            System.out.println("1. Tambah Teks (Append)");
            System.out.println("2. Undo");
            System.out.println("3. Redo");
            System.out.println("4. Tampilkan Teks Saat Ini");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");

            while (!sc.hasNextInt()) {
                System.out.print("Input harus angka. Pilih menu: ");
                sc.next();
            }
            choice = sc.nextInt();
            sc.nextLine(); 

            printGap();

            switch (choice) {
                case 1:
                    System.out.print("Masukkan teks yang ingin ditambahkan: ");
                    String add = sc.nextLine().trim();

                    printGap();

                    if (add.isEmpty()) {
                        System.out.println("Input kosong, tidak ada yang ditambahkan.");
                    } else {
                        editor.appendText(add);
                        System.out.println("Teks saat ini: \"" + editor.getCurrentText() + "\"");
                    }
                    break;

                case 2:
                    if (editor.undo()) {
                        System.out.println("Undo: \"" + editor.getCurrentText() + "\"");
                    } else {
                        System.out.println("Undo gagal: tidak ada histori.");
                    }
                    break;

                case 3:
                    if (editor.redo()) {
                        System.out.println("Redo: \"" + editor.getCurrentText() + "\"");
                    } else {
                        System.out.println("Redo gagal: tidak ada histori.");
                    }
                    break;

                case 4:
                    System.out.println("Teks saat ini: \"" + editor.getCurrentText() + "\"");
                    break;

                case 0:
                    System.out.println("Keluar...");
                    break;

                default:
                    System.out.println("Menu tidak valid.");
            }

        } while (choice != 0);

        // sc.close();
    }
}
