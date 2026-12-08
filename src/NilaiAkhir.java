import java.util.Scanner;

public class NilaiAkhir {

    public static void main(String[] args) {
        // Bobot penilaian disimpan sebagai konstanta, bukan diketik langsung di rumus
        final double BOBOT_PRAKTIKUM = 0.30;
        final double BOBOT_TUGAS = 0.20;
        final double BOBOT_MID = 0.20;
        final double BOBOT_FINAL = 0.30;

        Scanner input = new Scanner(System.in);

        System.out.print("Nilai praktikum : ");
        double praktikum = input.nextDouble();

        System.out.print("Nilai tugas     : ");
        double tugas = input.nextDouble();

        System.out.print("Nilai MID       : ");
        double mid = input.nextDouble();

        System.out.print("Nilai final     : ");
        double finalNilai = input.nextDouble();

        // Tanpa kurung pun sudah benar: operator * dikerjakan lebih dulu daripada +
        double akhir = praktikum * BOBOT_PRAKTIKUM + tugas * BOBOT_TUGAS + mid * BOBOT_MID;

        // Augmented assignment: komponen Final ditambahkan ke hasil sebelumnya
        akhir += finalNilai * BOBOT_FINAL;

        /*
         * Percobaan versi bilangan bulat (sementara, semua variabel bertipe int):
         *
         *   int praktikum = 85;
         *   int tugas = 78;
         *   int mid = 70;
         *   int finalNilai = 80;
         *   int akhir = praktikum * 30 / 100 + tugas * 20 / 100 + mid * 20 / 100 + finalNilai * 30 / 100;
         *
         * Hasilnya 78, bukan 79.1. Sebabnya pembagian int dengan int menghasilkan int,
         * sehingga pecahannya dibuang (dipotong) di setiap suku:
         *   85 * 30 / 100 = 2550 / 100 = 25   (seharusnya 25.5)
         *   78 * 20 / 100 = 1560 / 100 = 15   (seharusnya 15.6)
         *   70 * 20 / 100 = 1400 / 100 = 14
         *   80 * 30 / 100 = 2400 / 100 = 24
         *   total = 25 + 15 + 14 + 24 = 78
         * Jebakan yang sama dengan 1024 vs 1024.0: yang menentukan hasil adalah tipe
         * operandnya, bukan angka yang tampak. Dengan double, 85 * 0.30 tetap 25.5.
         */

        // Pembulatan ditulis eksplisit dengan casting (int)
        int dibulatkan = (int) (akhir + 0.5);
        double selisih = akhir - dibulatkan;

        // Status kelulusan sebagai boolean, tanpa if
        boolean lulus = akhir >= 60;

        System.out.println();
        System.out.println("===== NILAI AKHIR =====");
        System.out.println("Praktikum : " + praktikum + "  (30%)");
        System.out.println("Tugas     : " + tugas + "  (20%)");
        System.out.println("MID       : " + mid + "  (20%)");
        System.out.println("Final     : " + finalNilai + "  (30%)");
        System.out.println();
        System.out.println("Nilai akhir  : " + akhir);
        System.out.println("Dibulatkan   : " + dibulatkan);
        System.out.println("Selisih      : " + selisih);
        System.out.println("Lulus (>=60) : " + lulus);

        input.close();
    }
}