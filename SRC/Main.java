import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        VARSystem varSystem = new VARSystem();
        Scanner input = new Scanner(System.in);
        int pilihan;

        do {
            System.out.println("===== SISTEM VAR SEPAK BOLA =====");
            System.out.println("1. Input Kejadian");
            System.out.println("2. Tinjau Kejadian");
            System.out.println("3. Lihat Riwayat Keputusan");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = input.nextInt();

            switch (pilihan) {
                case 1:
                    varSystem.tambahKejadian();
                    break;
                case 2:
                    varSystem.tinjauKejadian();
                    break;
                case 3:
                    varSystem.tampilLog();
                    break;
                case 0:
                    System.out.println("Terima kasih! Program selesai.");
                    break;
                default:
                    System.out.println("Pilihan tidak valid!");
            }
        } while (pilihan != 0);
    }
}
