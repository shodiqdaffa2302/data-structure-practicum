import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Benchmark sederhana pakai System.nanoTime() untuk membandingkan:
 * - Queue: SistemAntrianQueue (enqueue/dequeue)
 * - Stack: TextEditorUndoRedo (append/undo/redo)
 * - LinkedList: ManajemenMahasiswaLinkedList (tambah/update/hapus)
 *
 * Catatan:
 * 1) Hindari I/O (println) di dalam loop operasi.
 * 2) Warmup penting supaya JIT tidak bikin hasil palsu.
 * 3) Ini microbenchmark sederhana, bukan pengganti JMH, tapi cukup untuk laporan praktikum.
 */
public class Benchmark {

    private static final int WARMUP_ROUNDS = 3;
    private static final int MEASURE_ROUNDS = 5;

    private static final int N = 1000;

    public static void main(String[] args) {
        System.out.println("=== Benchmark (System.nanoTime) ===");
        System.out.println("N = " + N);
        System.out.println("Warmup rounds = " + WARMUP_ROUNDS + ", Measure rounds = " + MEASURE_ROUNDS);
        System.out.println();

        List<String> queueNames = generateNames(N);
        List<String> extraTexts = generateExtraTexts(N);
        int[] nims = generateUniqueNims(N); // untuk linked list

        for (int i = 0; i < WARMUP_ROUNDS; i++) {
            runQueueRound(queueNames);
            runStackRound(extraTexts);
            runLinkedListRound(nims);
        }

        Stats queueStats = new Stats("Queue enqueue+dequeue");
        Stats stackStats = new Stats("Stack append+undo+redo");
        Stats llStats = new Stats("LinkedList tambah+update+hapus");

        for (int i = 0; i < MEASURE_ROUNDS; i++) {
            queueStats.add(runQueueRound(queueNames));
            stackStats.add(runStackRound(extraTexts));
            llStats.add(runLinkedListRound(nims));
        }

        queueStats.print();
        stackStats.print();
        llStats.print();

        System.out.println("\nInterpretasi cepat:");
        System.out.println("- Queue kamu harusnya sangat cepat untuk enqueue/dequeue karena O(1).");
        System.out.println("- LinkedList mahasiswa akan terlihat lebih lambat di 'tambah' karena tiap insert traverse sampai akhir (O(n) per insert).");
        System.out.println("- Stack undo/redo O(1) di struktur, tapi append membesar biaya karena bikin String baru + snapshot, jadi waktu naik seiring panjang teks.");
    }

    private static long runQueueRound(List<String> names) {
        SistemAntrianQueue q = new SistemAntrianQueue();

        long t0 = System.nanoTime();
        for (int i = 0; i < names.size(); i++) {
            // memakai metode dari kode kamu
            q.tambahAntrian(names.get(i));
        }
        for (int i = 0; i < names.size(); i++) {
            q.panggilAntrian();
        }
        long t1 = System.nanoTime();

        return (t1 - t0);
    }

    private static long runStackRound(List<String> extras) {
        TextEditorUndoRedo editor = new TextEditorUndoRedo();

        int n = extras.size();
        int half = n / 2;

        long t0 = System.nanoTime();
        for (int i = 0; i < n; i++) {
            editor.appendText(extras.get(i));
        }
        for (int i = 0; i < half; i++) {
            editor.undo();
        }
        for (int i = 0; i < half; i++) {
            editor.redo();
        }
        long t1 = System.nanoTime();

        if (editor.getCurrentText().length() == -1) {
            System.out.println("Impossible");
        }

        return (t1 - t0);
    }

    private static long runLinkedListRound(int[] nims) {
        ManajemenMahasiswaLinkedList ll = new ManajemenMahasiswaLinkedList();

        long t0 = System.nanoTime();

        for (int i = 0; i < nims.length; i++) {
            // nama bebas
            ll.tambahMahasiswa(String.valueOf(nims[i]), "Mhs" + i, 0);
        }

        for (int i = 0; i < nims.length; i++) {
            ll.updateNilai(String.valueOf(nims[i]), (i % 101));
        }

        for (int i = 0; i < nims.length; i++) {
            ll.hapusMahasiswa(String.valueOf(nims[i]));
        }

        long t1 = System.nanoTime();
        return (t1 - t0);
    }

    private static List<String> generateNames(int n) {
        List<String> out = new ArrayList<>(n);
        for (int i = 0; i < n; i++) out.add("Orang" + i);
        return out;
    }

    private static List<String> generateExtraTexts(int n) {
        List<String> out = new ArrayList<>(n);
        for (int i = 0; i < n; i++) out.add("t" + i);
        return out;
    }

    private static int[] generateUniqueNims(int n) {
        int base = 100000000;
        int[] out = new int[n];
        for (int i = 0; i < n; i++) out[i] = base + i;
        return out;
    }

    private static class Stats {
        private final String label;
        private final List<Long> samples = new ArrayList<>();

        Stats(String label) { this.label = label; }

        void add(long nanos) { samples.add(nanos); }

        void print() {
            long min = Long.MAX_VALUE, max = Long.MIN_VALUE, sum = 0;
            for (long x : samples) {
                if (x < min) min = x;
                if (x > max) max = x;
                sum += x;
            }
            double avg = sum / (double) samples.size();
            System.out.println(label);
            System.out.printf("  avg: %.3f ms%n", avg / 1_000_000.0);
            System.out.printf("  min: %.3f ms%n", min / 1_000_000.0);
            System.out.printf("  max: %.3f ms%n", max / 1_000_000.0);
            System.out.println();
        }
    }
}
