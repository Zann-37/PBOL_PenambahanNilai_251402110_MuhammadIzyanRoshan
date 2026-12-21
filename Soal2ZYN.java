// Class Soal2, program untuk menghitung nilai kuis Andi
public class Soal2 {
    // Method main, tempat program mulai dijalankan
    // Parameter args, tempat menerima argumen dari luar
    public static void main(String[] args) {
        int[] nilai = {70, 85, 90, 60, 75};

        final double BATAS_LULUS = 70;

        int jumlah = 0;
        int tertinggi = nilai[0];
        int terendah = nilai[0];

        // cek nilai satu per satu dari awal sampai akhir array
        for (int i = 0; i < nilai.length; i++) {
            jumlah += nilai[i];

            // jika nilai ini lebih besar dari yang tertinggi, ganti nilai tertinggi
            if (nilai[i] > tertinggi) {
                tertinggi = nilai[i];
            }

            // jika nilai ini lebih kecil dari yang terendah, ganti nilai terendah
            if (nilai[i] < terendah) {
                terendah = nilai[i];
            }
        }

        double rataRata = (double) jumlah / nilai.length;

        String status;
        // jika rata-rata minimal 70, Andi Lulus. kalau tidak, Remedial
        if (rataRata >= BATAS_LULUS) {
            status = "Lulus";
        } else {
            status = "Remedial";
        }

        // menampilkan rata-rata, tertinggi, terendah dan status
        System.out.println("Rata-rata : " + rataRata);
        System.out.println("Nilai tertinggi: " + tertinggi);
        System.out.println("Nilai terendah : " + terendah);
        System.out.println("Status : " + status);
    }
}

// output
Rata-rata : 76.0
Nilai tertinggi: 90
Nilai terendah : 60
Status : Lulus
