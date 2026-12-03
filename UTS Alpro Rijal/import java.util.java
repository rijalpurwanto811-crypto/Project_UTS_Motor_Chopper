import java.
public class MotorChopper {

    // ===== Konstanta =====
    static final double BATAS_BOROS = 15.0;   // km/L < 15  -> BOROS
    static final double BATAS_IRIT  = 25.0;   // km/L > 25  -> IRIT
    static final double BATAS_PELAN = 40.0;   // km/jam < 40 -> PELAN
    static final double BATAS_AMAN  = 80.0;   // km/jam > 80 -> KENCANG (melewati batas aman)
    static final int MIN_DATA = 1;
    static final int MAX_DATA = 20;

    static final Scanner sc = new Scanner(System.in);

    // ================= PROGRAM UTAMA =================
    public static void main(String[] args) {
        int pilihan;

        do {
            tampilkanMenuUtama();
            pilihan = bacaInt("Pilih menu: ");

            // Percabangan switch-case untuk memilih menu
            switch (pilihan) {
                case 1:
                    menuPerformaBBM();
                    break;
                case 2:
                    menuAnalisisKecepatan();
                    break;
                case 3:
                    menuBiayaModifikasi();
                    break;
                case 4:
                    tampilkanInfo();
                    break;
                case 5:
                    System.out.println("\nProgram selesai. Ride safe!");
                    break;
                default:
                    System.out.println("\n[ERROR] Pilihan menu tidak valid! Pilih angka 1 - 5.");
            }

            if (pilihan != 5) {
                System.out.print("\nTekan Enter untuk kembali ke menu utama...");
                sc.nextLine();
            }
        } while (pilihan != 5); // perulangan menu sampai pengguna memilih keluar
    }

    // ================= TAMPILAN MENU =================
    static void tampilkanMenuUtama() {
        System.out.println();
        System.out.println("====================================");
        System.out.println("  ANALISIS MOTOR CHOPPER");
        System.out.println("====================================");
        System.out.println("1. Hitung performa BBM");
        System.out.println("2. Analisis data kecepatan perjalanan");
        System.out.println("3. Estimasi biaya modifikasi");
        System.out.println("4. Tampilkan informasi program");
        System.out.println("5. Keluar");
    }

    // ================= MENU 1 : PERFORMA BBM =================
    static void menuPerformaBBM() {
        System.out.println("\n--- HITUNG PERFORMA BBM ---");
        double jarak    = bacaPositif("Jarak tempuh (km)            : ");
        double bbm      = bacaPositif("BBM terpakai (liter)         : "); // pembagi, tidak boleh nol
        double harga    = bacaNonNegatif("Harga BBM per liter (Rp)     : ");
        double tangki   = bacaPositif("Kapasitas tangki (liter)     : ");

        double konsumsi = jarak / bbm;             // km per liter
        double biaya    = bbm * harga;             // total biaya BBM
        double biayaKm  = biaya / jarak;           // biaya per km
        double jarakMax = konsumsi * tangki;       // jarak tempuh satu tangki penuh

        System.out.println("\n=========== HASIL ===========");
        System.out.printf("Konsumsi BBM      : %.2f km/L%n", konsumsi);
        System.out.printf("Total biaya BBM   : Rp %,.0f%n", biaya);
        System.out.printf("Biaya per km      : Rp %,.0f/km%n", biayaKm);
        System.out.printf("Jarak 1 tangki    : %.1f km%n", jarakMax);
        System.out.println("Kategori efisiensi: " + klasifikasiBBM(konsumsi));

        if (konsumsi < BATAS_BOROS) {
            System.out.println("Saran             : Cek karburator/injeksi, busi, dan tekanan ban.");
        } else if (konsumsi > BATAS_IRIT) {
            System.out.println("Saran             : Performa BBM sangat baik, pertahankan perawatan.");
        } else {
            System.out.println("Saran             : Konsumsi BBM wajar untuk motor chopper.");
        }
    }

    // ================= MENU 2 : ANALISIS KECEPATAN =================
    static void menuAnalisisKecepatan() {
        System.out.println("\n--- ANALISIS DATA KECEPATAN ---");

        int n;
        while (true) {
            n = bacaInt("Jumlah data kecepatan (" + MIN_DATA + " - " + MAX_DATA + "): ");
            if (n >= MIN_DATA && n <= MAX_DATA) break;
            System.out.println("[ERROR] Jumlah data harus antara " + MIN_DATA + " dan " + MAX_DATA + "!");
        }

        double[] kec = new double[n];
        double total = 0;
        int jmlPelan = 0, jmlSedang = 0, jmlKencang = 0;
        int idxMax = 0;

        // Perulangan for untuk input data
        for (int k = 0; k < n; k++) {
            kec[k] = bacaNonNegatif("Kecepatan ke-" + (k + 1) + " (km/jam): ");
            total += kec[k];
            if (kec[k] > kec[idxMax]) idxMax = k;

            if (kec[k] < BATAS_PELAN) {
                jmlPelan++;
            } else if (kec[k] <= BATAS_AMAN) {
                jmlSedang++;
            } else {
                jmlKencang++;
            }
        }

        double min = kec[0];
        for (int k = 1; k < n; k++) {
            if (kec[k] < min) min = kec[k];
        }
        double rata = total / n;

        System.out.println("\n=========== HASIL ANALISIS ===========");
        System.out.println("No   Kecepatan (km/jam)  Kategori");
        System.out.println("--------------------------------------");
        for (int k = 0; k < n; k++) {
            System.out.printf("%-4d %-19.1f %s%n", (k + 1), kec[k], klasifikasiKecepatan(kec[k]));
        }
        System.out.println("--------------------------------------");
        System.out.printf("Kecepatan minimum  : %.1f km/jam%n", min);
        System.out.printf("Kecepatan maksimum : %.1f km/jam (data ke-%d)%n", kec[idxMax], idxMax + 1);
        System.out.printf("Kecepatan rata-rata: %.1f km/jam%n", rata);
        System.out.println("Jumlah PELAN       : " + jmlPelan + " data");
        System.out.println("Jumlah SEDANG      : " + jmlSedang + " data");
        System.out.println("Jumlah KENCANG     : " + jmlKencang + " data");

        // Operator logika pada status keselamatan
        if (jmlKencang > 0 && rata > BATAS_AMAN) {
            System.out.println("Status             : BAHAYA, rata-rata melewati batas aman!");
        } else if (jmlKencang > 0) {
            System.out.println("Status             : WASPADA, ada data melewati " + BATAS_AMAN + " km/jam.");
        } else {
            System.out.println("Status             : AMAN, kecepatan terkendali.");
        }
    }

    // ================= MENU 3 : BIAYA MODIFIKASI =================
    static void menuBiayaModifikasi() {
        System.out.println("\n--- ESTIMASI BIAYA MODIFIKASI CHOPPER ---");

        int n;
        while (true) {
            n = bacaInt("Jumlah komponen (1 - 10): ");
            if (n >= 1 && n <= 10) break;
            System.out.println("[ERROR] Jumlah komponen harus antara 1 dan 10!");
        }

        String[] nama = new String[n];
        double[] harga = new double[n];
        double total = 0;
        int idxMahal = 0;

        int k = 0;
        while (k < n) { // perulangan while untuk input komponen
            System.out.print("Nama komponen ke-" + (k + 1) + "      : ");
            nama[k] = sc.nextLine().trim();
            if (nama[k].isEmpty()) {
                System.out.println("[ERROR] Nama komponen tidak boleh kosong!");
                continue;
            }
            harga[k] = bacaNonNegatif("Harga " + nama[k] + " (Rp): ");
            total += harga[k];
            if (harga[k] > harga[idxMahal]) idxMahal = k;
            k++;
        }

        double anggaran = bacaNonNegatif("\nAnggaran Anda (Rp): ");

        System.out.println("\n=========== RINCIAN BIAYA ===========");
        for (int i = 0; i < n; i++) {
            System.out.printf("%-2d. %-18s Rp %,.0f%n", (i + 1), nama[i], harga[i]);
        }
        System.out.println("-------------------------------------");
        System.out.printf("Total biaya      : Rp %,.0f%n", total);
        System.out.printf("Komponen termahal: %s (Rp %,.0f)%n", nama[idxMahal], harga[idxMahal]);
        System.out.printf("Rata-rata/komp.  : Rp %,.0f%n", total / n);

        if (anggaran >= total) {
            System.out.printf("Status           : CUKUP, sisa anggaran Rp %,.0f%n", anggaran - total);
        } else {
            System.out.printf("Status           : KURANG Rp %,.0f%n", total - anggaran);
        }
    }

    // ================= MENU 4 : INFORMASI =================
    static void tampilkanInfo() {
        System.out.println("\n--- INFORMASI PROGRAM ---");
        System.out.println("Nama   : Program Analisis Motor Chopper Berbasis Menu");
        System.out.println("Bahasa : Java");
        System.out.println("Rumus  : km/L = jarak / BBM | biaya = BBM x harga");
        System.out.println("Efisiensi BBM:");
        System.out.println("  BOROS  : < " + BATAS_BOROS + " km/L");
        System.out.println("  NORMAL : " + BATAS_BOROS + " - " + BATAS_IRIT + " km/L");
        System.out.println("  IRIT   : > " + BATAS_IRIT + " km/L");
        System.out.println("Kecepatan:");
        System.out.println("  PELAN   : < " + BATAS_PELAN + " km/jam");
        System.out.println("  SEDANG  : " + BATAS_PELAN + " - " + BATAS_AMAN + " km/jam");
        System.out.println("  KENCANG : > " + BATAS_AMAN + " km/jam");
    }

    // ================= FUNGSI BANTU =================

    /** Klasifikasi efisiensi BBM. Parameter: km per liter. Nilai balik: kategori. */
    static String klasifikasiBBM(double kmPerLiter) {
        if (kmPerLiter < BATAS_BOROS) {
            return "BOROS";
        } else if (kmPerLiter <= BATAS_IRIT) {
            return "NORMAL";
        } else {
            return "IRIT";
        }
    }

    /** Klasifikasi kecepatan. Parameter: km/jam. Nilai balik: kategori. */
    static String klasifikasiKecepatan(double kecepatan) {
        if (kecepatan < BATAS_PELAN) {
            return "PELAN";
        } else if (kecepatan <= BATAS_AMAN) {
            return "SEDANG";
        } else {
            return "KENCANG";
        }
    }

    /** Membaca bilangan bulat; mengulang sampai input benar. */
    static int bacaInt(String pesan) {
        while (true) {
            System.out.print(pesan);
            String s = sc.nextLine().trim();
            try {
                return Integer.parseInt(s);
            } catch (NumberFormatException e) {
                System.out.println("[ERROR] Input harus berupa bilangan bulat!");
            }
        }
    }

    /** Membaca bilangan desimal >= 0 (angka negatif ditolak). */
    static double bacaNonNegatif(String pesan) {
        while (true) {
            System.out.print(pesan);
            String s = sc.nextLine().trim().replace(',', '.');
            try {
                double x = Double.parseDouble(s);
                if (Double.isNaN(x) || Double.isInfinite(x)) {
                    System.out.println("[ERROR] Nilai tidak valid!");
                } else if (x < 0) {
                    System.out.println("[ERROR] Nilai tidak boleh negatif!");
                } else {
                    return x;
                }
            } catch (NumberFormatException e) {
                System.out.println("[ERROR] Input harus berupa angka!");
            }
        }
    }

    /** Membaca bilangan desimal > 0 (untuk pembagi, mencegah pembagian dengan nol). */
    static double bacaPositif(String pesan) {
        while (true) {
            double x = bacaNonNegatif(pesan);
            if (x == 0) {
                System.out.println("[ERROR] Nilai tidak boleh nol (pembagian dengan nol)!");
            } else {
                return x;
            }
        }
    }
}