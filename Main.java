import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== SIMULASI TREKKING MERATUS ===");

        System.out.print("Masukkan nama pendaki: ");
        String nama = input.nextLine();

        System.out.print("Masukkan stamina awal (0-100): ");
        int stamina = Integer.parseInt(input.nextLine());

        System.out.print("Masukkan jumlah perlengkapan yang dibawa: ");
        int jumlahPerlengkapan = Integer.parseInt(input.nextLine());

        String[] perlengkapan = new String[jumlahPerlengkapan];
        for (int i = 0; i < jumlahPerlengkapan; i++) {
            System.out.print("Perlengkapan ke-" + (i + 1) + ": ");
            perlengkapan[i] = input.nextLine();
        }

        Pendaki pendaki = new Pendaki(nama, stamina, perlengkapan);

        System.out.println("\nPilih jalur pendakian:");
        System.out.println("1. Jalur Mudah (Loksado - Air Terjun Haratai)");
        System.out.println("2. Jalur Sedang (Loksado - Puncak Kentawan)");
        System.out.println("3. Jalur Ekstrem (Loksado - Puncak Halau-Halau)");
        System.out.print("Pilihan (1/2/3): ");
        int pilihan = Integer.parseInt(input.nextLine());

        JalurPendakian jalur;
        switch (pilihan) {
            case 1:
                jalur = new JalurMudah("Loksado - Air Terjun Haratai", 3.5, 2.0);
                break;
            case 2:
                jalur = new JalurSedang("Loksado - Puncak Kentawan", 8.0, 5.0);
                break;
            case 3:
                jalur = new JalurEkstrem("Loksado - Puncak Halau-Halau", 15.0, 10.0);
                break;
            default:
                System.out.println("Pilihan tidak valid, memakai Jalur Mudah sebagai default.");
                jalur = new JalurMudah("Loksado - Air Terjun Haratai", 3.5, 2.0);
        }

        System.out.println();
        jalur.tampilkanInfoJalur();
        System.out.println("Estimasi waktu tempuh: " + jalur.hitungWaktuTempuh(stamina) + " jam");
        System.out.println();
        pendaki.tampilkanPerlengkapan();

        PosPendakian[] daftarPos = {
            new PosPendakian("Pos 1 - Batu Ampar", 300),
            new PosPendakian("Pos 2 - Simpang Cinta", 550),
            new PosPendakian("Pos 3 - Lembah Kabut", 800),
            new PosPendakian("Puncak", 1050)
        };

        Logistik logistik = new Logistik(6.0, 6);

        System.out.println("\n=== MEMULAI PENDAKIAN ===");
        try {
            for (PosPendakian pos : daftarPos) {
                System.out.println("\n-> Menuju " + pos.getNamaPos() + " (" + pos.getKetinggianMdpl() + " mdpl)");

                pendaki.kurangiStamina(20);
                logistik.gunakanLogistik(1.0, 1);

                System.out.println("   Stamina " + pendaki.getNama() + " tersisa: " + pendaki.getStamina());
                System.out.println("   Sisa logistik -> air: " + logistik.getAirLiter()
                        + "L, makanan: " + logistik.getPorsiMakanan() + " porsi");
            }
            System.out.println("\n" + pendaki.getNama() + " berhasil mencapai " + jalur.getNamaJalur() + "! Selamat!");

        } catch (StaminaHabisException e) {
            System.out.println("\n[GAGAL] " + e.getMessage());
            System.out.println("Pendakian dihentikan demi keselamatan.");
        } catch (LogistikHabisException e) {
            System.out.println("\n[GAGAL] " + e.getMessage());
            System.out.println("Pendakian dihentikan, harus kembali ke pos terakhir.");
        } finally {
            System.out.println("\n=== SIMULASI SELESAI ===");
        }

        input.close();
    }
}