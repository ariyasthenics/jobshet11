import java.util.Scanner;

public class BioskopWithScanner16 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[][] penonton = new String[4][2];
        int menu;
        int baris, kolom;
        String nama;

        while (true) {
            System.out.println("=== MENU BIOSKOP ===");
            System.out.println("1. Input data penonton");
            System.out.println("2. Tampilkan daftar penonton");
            System.out.println("3. Exit");
            System.out.print("Pilih menu: ");
            menu = sc.nextInt();
            sc.nextLine(); 

            switch (menu) {
                case 1:
                  System.out.print("Masukkan nama penonton: ");
                    nama = sc.nextLine();
                    while (true) {
                        System.out.print("Masukkan baris (0-3): ");
                        baris = sc.nextInt();

                        System.out.print("Masukkan kolom (0-1): ");
                        kolom = sc.nextInt();
                        sc.nextLine();

                        if (baris < 0 || baris >= 4 || kolom < 0 || kolom >= 2) {
                            System.out.println(" Nomor baris atau kolom tidak tersedia!");
                            continue;
                        }

                        if (penonton[baris][kolom] != null) {
                            System.out.println(" Kursi sudah terisi! Pilih kursi lain.");
                        } else {
                            penonton[baris][kolom] = nama;
                            System.out.println(" Data berhasil dimasukkan!");
                            break;
                        }
                    }
                    break;


                case 2:
                    System.out.println("\nDaftar Penonton:");
                    for (int i = 0; i < 4; i++) {
                        for (int j = 0; j < 2; j++) {
                            if (penonton[i][j] == null) {
                                System.out.print("***\t");
                            } else {
                                System.out.print(penonton[i][j] + "\t");
                            }
                        }
                        System.out.println();
                    }
                    break;
                case 3:
                    System.out.println("Terima kasih");
                    sc.close();
                    return; 
                default:    
                    System.out.println("Pilihan tidak valid Silakan pilih 1-3.");
                    break;
            }
            
        }
    }
}
