class Tiket {
    private String namaFilm;
    private int harga;
    private String kursi;
    private String jadwal;

    public Tiket(String namaFilm, int harga, String kursi, String jadwal) {
        this.namaFilm = namaFilm;
        this.harga = harga;
        this.kursi = kursi;
        this.jadwal = jadwal;
    }
    // Getter & Setter
    public String getNamaFilm() {
        return namaFilm;
    }
    public int getHarga() {
        return harga;
    }
    public String getKursi() {
        return kursi;
    }
    public String getJadwal() {
        return jadwal;
    }
    public void tampilInfo() {
        System.out.println("Film   : " + namaFilm);
        System.out.println("Jadwal : " + jadwal);
        System.out.println("Kursi  : " + kursi);
        System.out.println("Harga  : " + harga);
    }
}