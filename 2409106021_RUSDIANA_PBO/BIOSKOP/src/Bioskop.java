import java.io.*;
public class Bioskop {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int pilihFilm, jumlahTiket, pilihJadwal;
        int harga = 0, total = 0;
        String namaFilm = "", jadwal = "", kursi;
        char ulang;
        do {
            System.out.println("=== SISTEM TIKET BIOSKOP ===");
            System.out.println("1. Avenger");
            System.out.println("2. Spiderman");
            System.out.println("3. Batman");
            System.out.print("Pilih Film: ");
            pilihFilm = Integer.parseInt(br.readLine());
            switch (pilihFilm) {
                case 1:
                    namaFilm = "Avenger";
                    harga = 50000;
                    break;
                case 2:
                    namaFilm = "Spiderman";
                    harga = 45000;
                    break;
                case 3:
                    namaFilm = "Batman";
                    harga = 40000;
                    break;
                default:
                    System.out.println("Film tidak tersedia!");
                    return;
            }
            System.out.println("Pilih Jadwal:");
            System.out.println("1. 10:00");
            System.out.println("2. 13:00");
            System.out.println("3. 18:00");
            System.out.print("Pilihan: ");
            pilihJadwal = Integer.parseInt(br.readLine());
            switch (pilihJadwal) {
                case 1:
                    jadwal = "10:00";
                    break;
                case 2:
                    jadwal = "13:00";
                    break;
                case 3:
                    jadwal = "18:00";
                    break;
                default:
                    jadwal = "Tidak ada";
            }
            System.out.print("Masukkan Kursi (contoh A1): ");
            kursi = br.readLine();
            System.out.print("Jumlah Tiket: ");
            jumlahTiket = Integer.parseInt(br.readLine());
            if (jumlahTiket >= 5) {
                System.out.println("Diskon 10%");
                total = (harga * jumlahTiket) - ((harga * jumlahTiket) * 10 / 100);
            } else {
                total = harga * jumlahTiket;
            }
            Tiket t = new Tiket(namaFilm, harga, kursi, jadwal);
            Tiket vip = new TiketVIP(namaFilm, harga + 20000, kursi, jadwal);
            System.out.println("\n=== STRUK PEMBELIAN ===");
            t.tampilInfo();
            System.out.println("Jumlah Tiket : " + jumlahTiket);
            System.out.println("Total Bayar  : " + total);
            System.out.println("\n=== OPSI VIP ===");
            vip.tampilInfo();
            System.out.print("\nPesan lagi? (y/t): ");
            ulang = br.readLine().charAt(0);
        } while (ulang == 'y' || ulang == 'Y');
        System.out.println("Terima kasih sudah memesan tiket!");
    }
}