class TiketVIP extends Tiket {
    public TiketVIP(String namaFilm, int harga, String kursi, String jadwal) {
        super(namaFilm, harga, kursi, jadwal);
    }
    @Override
    public void tampilInfo() {
        System.out.println("=== TIKET VIP ===");
        super.tampilInfo();
        System.out.println("Fasilitas : Kursi Premium + Snack");
    }
}