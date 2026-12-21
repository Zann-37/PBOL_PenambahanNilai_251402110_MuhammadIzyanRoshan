// Class Soal3: program untuk menghitung biaya parkir motor di kampus
public class Soal3 {
    static final int TARIF_JAM_PERTAMA = 3000;
    static final int TARIF_JAM_BERIKUTNYA = 2000;
    static final int BIAYA_MAKSIMAL = 15000;

    // Method hitungBiaya, menghitung biaya parkir satu motor lalu mengembalikan hasilnya
    // Parameter jam, lama motor parkir (dalam jam)
    static int hitungBiaya(int jam) {
        // jika jam 0 atau kurang, tidak ada biaya
        if (jam <= 0) {
            return 0;
        }

        int biaya = TARIF_JAM_PERTAMA + (jam - 1) * TARIF_JAM_BERIKUTNYA;

        // jika biaya lebih dari batas maksimal, biaya dibatasi Rp15.000
        if (biaya > BIAYA_MAKSIMAL) {
            biaya = BIAYA_MAKSIMAL;
        }

        return biaya;
    }

    // Method main, tempat program mulai dijalankan
    // Parameter args, tempat menerima argumen dari luar
    public static void main(String[] args) {
        int[] lamaParkir = {1, 4, 10};
        int totalPendapatan = 0;

        // panggil method hitungBiaya untuk setiap motor
        for (int i = 0; i < lamaParkir.length; i++) {
            int biaya = hitungBiaya(lamaParkir[i]);

            totalPendapatan += biaya;

            System.out.println("Motor " + (i + 1) + " (" + lamaParkir[i] + " jam) : Rp" + biaya);
        }

        // menampilkan total pendapatan
        System.out.println("Total pendapatan : Rp" + totalPendapatan);
    }
}

// output
Motor 1 (1 jam) : Rp3000
Motor 2 (4 jam) : Rp9000
Motor 3 (10 jam) : Rp15000
Total pendapatan : Rp27000
