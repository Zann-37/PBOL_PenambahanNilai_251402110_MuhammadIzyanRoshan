// Mengimpor Scanner supaya program bisa membaca input dari keyboard
import java.util.Scanner;

// Class Soal1, program kasir sederhana untuk warung kopi Bu Sari
public class Soal1 {
    // Method main, tempat program mulai dijalankan
    // Parameter args, tempat menerima argumen dari luar
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        final int HARGA_KOPI = 5000;
        final int HARGA_TEH = 3000;
        final int BATAS_DISKON = 50000;
        final int PERSEN_DISKON = 10;

        System.out.print("Jumlah kopi : ");
        int jumlahKopi = input.nextInt();

        System.out.print("Jumlah teh : ");
        int jumlahTeh = input.nextInt();

        // jika ada jumlah yang negatif, input salah, jadi program berhenti
        if (jumlahKopi < 0 || jumlahTeh < 0) {
            System.out.println("Jumlah gelas tidak boleh negatif.");
            input.close();
            return;
        }

        int totalHarga = (HARGA_KOPI * jumlahKopi) + (HARGA_TEH * jumlahTeh);

        int diskon = 0;

        // jika total harga minimal Rp50.000, pembeli dapat diskon 10%
        if (totalHarga >= BATAS_DISKON) {
            diskon = totalHarga * PERSEN_DISKON / 100;
        }

        int totalBayar = totalHarga - diskon;

        // menampilkan harga, diskon dan total bayar
        System.out.println("Total harga : Rp" + totalHarga);
        System.out.println("Diskon : Rp" + diskon);
        System.out.println("Total bayar : Rp" + totalBayar);

        input.close();
    }
}

// output
Jumlah kopi : 3
Jumlah teh : 2
Total harga : Rp21000
Diskon : Rp0
Total bayar : Rp21000
