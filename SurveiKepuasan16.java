import java.util.Scanner;

public class SurveiKepuasan16 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[][] skor = new int[10][6];
        double totalSemua = 0;
        System.out.println("=== Input Data Survei Kepuasan Pelanggan ===");
        for (int i = 0; i < 10; i++) {
            System.out.println("\nResponden " + (i + 1) + ":");
            for (int j = 0; j < 6; j++) {
                int nilai;
                do {
                    System.out.print("  Pertanyaan " + (j + 1) + " (1-5): ");
                    nilai = input.nextInt();
                    if (nilai < 1 || nilai > 5) {
                        System.out.println("  Nilai harus antara 1 sampai 5!");
                    }
                } while (nilai < 1 || nilai > 5);
                skor[i][j] = nilai;
                totalSemua += nilai;
            }
        }
        System.out.println("\n=== Rata-rata per Responden ===");
        for (int i = 0; i < 10; i++) {
            int total = 0;
            for (int j = 0; j < 6; j++) {
                total += skor[i][j];
            }
            double rata = (double) total / 6;
            System.out.printf("Responden %d: %.2f%n", (i + 1), rata);
        }
        System.out.println("\n=== Rata-rata per Pertanyaan ===");
        for (int j = 0; j < 6; j++) {
            int total = 0;
            for (int i = 0; i < 10; i++) {
                total += skor[i][j];
            }
            double rata = (double) total / 10;
            System.out.printf("Pertanyaan %d: %.2f%n", (j + 1), rata);
        }
        double rataKeseluruhan = totalSemua / (10 * 6);
        System.out.println("\n=== Rata-rata Keseluruhan ===");
        System.out.printf("Rata-rata total: %.2f%n", rataKeseluruhan);

        input.close();
    }
}
