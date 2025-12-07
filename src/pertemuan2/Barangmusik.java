package pertemuan2;

class BarangMusik {
    // Deklarasikan variabel/state yang diperlukan di sini
    private String kodeBarang;
    private String namaAlatMusik;
    private double hargaSatuan;
    private int jumlahStok;

    // Constructor (Method Overloading)

    // Constructor Data Lengkap (Kode, Nama, Harga, Stok)
    public BarangMusik(String kode, String nama, double harga, int stok) {
        this.kodeBarang = kode;
        this.namaAlatMusik = nama;
        this.hargaSatuan = harga;
        this.jumlahStok = stok;
    }

    // Constructor Kode, Nama, dan Harga
    // Stok otomatis diset ke 0
    public BarangMusik(String kode, String nama, double harga) {
        // Memanggil constructor lengkap
        this(kode, nama, harga, 0);
    }

    // Constructor Hanya Kode dan Nama
    // Harga otomatis diset ke 0.0 dan stok otomatis diset 0.
    public BarangMusik(String kode, String nama) {
        // Memanggil constructor harga lalu memanggil constructor lengkap
        this(kode, nama, 0.0);
    }

    public void ubahHarga(double hargaBaru) {
        if (hargaBaru >= 0) {
            this.hargaSatuan = hargaBaru;
        } else {
            System.out.println("Harga tidak valid.");
        }
    }

    public void tambahStok(int jumlah) {
        if (jumlah > 0) {
            this.jumlahStok += jumlah;
        } else {
            System.out.println("Jumlah penambahan stok harus positif.");
        }
    }

    public void tampilInfo() {
        System.out.println(
                "Alat musik " + this.namaAlatMusik +
                        " | Kode: " + this.kodeBarang +
                        " | Harga: Rp " + this.hargaSatuan +
                        " | Stok: " + this.jumlahStok + " unit"
        );
    }
}