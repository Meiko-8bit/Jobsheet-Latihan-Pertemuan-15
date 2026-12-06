import java.util.Scanner;

public class NilaiMhs16 {
    public static double hitungNilaiAkhir(double kuis, double uts, double uas, double rataTugas) {
        return (0.35 * kuis) + (0.15 * uts) + (0.30 * uas) + (0.20 * rataTugas);
    }

    public static String tentukanStatus(double na) {
        if (na > 50) {
            return "LULUS";
        } else {
            return "TIDAK LULUS";
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int jumlahMahasiswa = 0;
        int jumlahLulus = 0;
        int jumlahTidakLulus = 0;
        char pilihan;

        do {
            jumlahMahasiswa++;
            System.out.println("\n--- Input Data Mahasiswa ke-" + jumlahMahasiswa + " ---");
            System.out.print("Masukkan Nama Mahasiswa: ");
            String nama = sc.nextLine();

            double kuis, uts, uas;
            
            // Validasi input Kuis (0-100)
            while (true) {
                System.out.print("Masukkan Nilai Kuis (0-100): ");
                kuis = sc.nextDouble();
                if (kuis >= 0 && kuis <= 100) break;
                System.out.println("Nilai tidak valid, ulangi!");
            }

            while (true) {
                System.out.print("Masukkan Nilai UTS (0-100): ");
                uts = sc.nextDouble();
                if (uts >= 0 && uts <= 100) break;
                System.out.println("Nilai tidak valid, ulangi!");
            }

            while (true) {
                System.out.print("Masukkan Nilai UAS (0-100): ");
                uas = sc.nextDouble();
                if (uas >= 0 && uas <= 100) break;
                System.out.println("Nilai tidak valid, ulangi!");
            }

            double totalTugas = 0;
            for (int i = 1; i <= 5; i++) {
                while (true) {
                    System.out.print("Masukkan Nilai Tugas ke-" + i + " (0-100): ");
                    double tugas = sc.nextDouble();
                    if (tugas >= 0 && tugas <= 100) {
                        totalTugas += tugas;
                        break;
                    }
                    System.out.println("Nilai tidak valid, ulangi!");
                }
            }
            double rataTugas = totalTugas / 5;

            double nilaiAkhir = hitungNilaiAkhir(kuis, uts, uas, rataTugas);
            String status = tentukanStatus(nilaiAkhir);

            if (status.equals("LULUS")) {
                jumlahLulus++;
            } else {
                jumlahTidakLulus++;
            }

            System.out.println("Hasil Rekap -> Nama: " + nama + " | Nilai Akhir: " + String.format("%.2f", nilaiAkhir) + " | Status: " + status);

            sc.nextLine(); // membersihkan buffer
            System.out.print("Tambah mahasiswa? (y/t): ");
            pilihan = sc.next().charAt(0);
            sc.nextLine(); // membersihkan buffer

        } while (pilihan == 'y' || pilihan == 'Y');

        System.out.println("\n===== REKAP AKHIR KELAS =====");
        System.out.println("Total Mahasiswa    : " + jumlahMahasiswa);
        System.out.println("Jumlah Mahasiswa Lulus      : " + jumlahLulus);
        System.out.println("Jumlah Mahasiswa Tidak Lulus: " + jumlahTidakLulus);

        sc.close();
    }
}