import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class VARSystem {
    private List<Kejadian> daftarKejadian;
    private List<Keputusan> daftarKeputusan;
    private Scanner input;

    public VARSystem() {
        daftarKejadian = new ArrayList<>();
        daftarKeputusan = new ArrayList<>();
        input = new Scanner(System.in);
    }

    public void tambahKejadian() {
        System.out.println("\n=== Input Kejadian ===");
        double menit = 0;
        boolean validInput = false;
        while (!validInput) {
            try {
                System.out.print("Menit ke-: ");
                menit = input.nextDouble();
                validInput = true;
            } catch (Exception e) {
                System.out.println("Input tidak valid. Masukkan angka untuk menit.");
                input.nextLine(); // consume invalid input
            }
        }
        input.nextLine();
        System.out.print("Jenis kejadian (Gol/Pelanggaran/Offside/Kartu Merah): ");
        String jenis = input.nextLine();
        System.out.print("Nama Pemain: ");
        String pemain = input.nextLine();
        System.out.print("Nama Tim: ");
        String tim = input.nextLine();

        Kejadian k = new Kejadian(menit, jenis, pemain, tim);
        daftarKejadian.add(k);
        System.out.println("✅ Kejadian berhasil disimpan!\n");
    }

    public void tinjauKejadian() {
        if (daftarKejadian.isEmpty()) {
            System.out.println("⚠️ Tidak ada kejadian yang dapat ditinjau.");
            return;
        }

        System.out.println("\n=== Daftar Kejadian ===");
        for (int i = 0; i < daftarKejadian.size(); i++) {
            Kejadian k = daftarKejadian.get(i);
            System.out.printf("%d. ", i + 1);
            k.tampilKejadian();
        }

        int pilih = 0;
        boolean validInput = false;
        while (!validInput) {
            try {
                System.out.print("Pilih nomor kejadian untuk ditinjau: ");
                pilih = input.nextInt();
                validInput = true;
            } catch (Exception e) {
                System.out.println("Input tidak valid. Masukkan angka untuk nomor kejadian.");
                input.nextLine(); // consume invalid input
            }
        }
        input.nextLine();

        if (pilih < 1 || pilih > daftarKejadian.size()) {
            System.out.println("Pilihan tidak valid.");
            return;
        }

        Kejadian kejadian = daftarKejadian.get(pilih - 1);
        System.out.println("\nMeninjau: ");
        kejadian.tampilKejadian();

        System.out.print("Masukkan hasil keputusan (Gol Sah/Tidak Sah/Pelanggaran/Tidak Ada Pelanggaran): ");
        String hasil = input.nextLine();
        System.out.print("Catatan tambahan: ");
        String catatan = input.nextLine();

        Keputusan keputusan = new Keputusan(kejadian.getId(), hasil, catatan);
        daftarKeputusan.add(keputusan);

        System.out.println("✅ Keputusan berhasil dicatat!\n");
    }

    public void tampilLog() {
        if (daftarKeputusan.isEmpty()) {
            System.out.println("⚠️ Belum ada keputusan yang dicatat.");
            return;
        }

        System.out.println("\n=== Riwayat Keputusan VAR ===");
        for (Keputusan k : daftarKeputusan) {
            k.tampilKeputusan();
        }
        System.out.println();
    }
}
