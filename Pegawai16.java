import java.util.Scanner;

public class Pegawai16 {
    public static int cariJamTerbanyak(int[] jamKerjaPegawai) {
        int max = jamKerjaPegawai[0];
        for (int i = 1; i < jamKerjaPegawai.length; i++) {
            if (jamKerjaPegawai[i] > max) {
                max = jamKerjaPegawai[i];
            }
        }
        return max;
    }
    public static String tentukanStatusLembur(int totalJam) {
        if (totalJam > 40) {
            return "LEMBUR";
        } else {
            return "TIDAK LEMBUR";
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan jumlah pegawai: ");
        int jmlPegawai = sc.nextInt();
        sc.nextLine();

        String[] namaPegawai = new String[jmlPegawai];
        int[][] dataJamKerja = new int[jmlPegawai][5];
        int[] totalJamPerHari = new int[5];
        
        for (int i = 0; i < jmlPegawai; i++) {
            System.out.print("\nMasukkan nama pegawai ke-" + (i + 1) + ": ");
            namaPegawai[i] = sc.nextLine();

            for (int j = 0; j < 5; j++) {
                while (true) {
                    System.out.print("Masukkan jam kerja " + namaPegawai[i] + " Hari ke-" + (j + 1) + " (0-12): ");
                    int jam = sc.nextInt();
                    if (jam >= 0 && jam <= 12) {
                        dataJamKerja[i][j] = jam;
                        break;
                    } else {
                        System.out.println("Jam tidak valid, ulangi!");
                    }
                }
            }
            sc.nextLine();
        }

        System.out.println("\n===== REKAP JAM KERJA PEGAWAI =====");
        for (int i = 0; i < jmlPegawai; i++) {
            int totalJam = 0;
            for (int j = 0; j < 5; j++) {
                totalJam += dataJamKerja[i][j];
                totalJamPerHari[j] += dataJamKerja[i][j];
            }

            int jamTerbanyak = cariJamTerbanyak(dataJamKerja[i]);
            String statusLembur = tentukanStatusLembur(totalJam);

            System.out.println(namaPegawai[i] + " (Pegawai ke-" + (i + 1) + "): total jam = " + totalJam + ", terbanyak dalam sehari = " + jamTerbanyak + ", status = " + statusLembur);
        }


        System.out.println("\n--- Total Jam Kerja Seluruh Pegawai Per Hari ---");
        int maxTotalHari = totalJamPerHari[0];
        int hariTertinggi = 1;
        for (int j = 0; j < 5; j++) {
            System.out.println("Hari ke-" + (j + 1) + ": " + totalJamPerHari[j] + " jam");
            if (totalJamPerHari[j] > maxTotalHari) {
                maxTotalHari = totalJamPerHari[j];
                hariTertinggi = j + 1;
            }
        }

        System.out.println("Hari dengan total jam kerja tertinggi adalah Hari ke-" + hariTertinggi);
        sc.close();
    }
}