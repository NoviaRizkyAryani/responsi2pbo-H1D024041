package pertemuan3;

class Karyawan {
    // Gunakan 'protected' agar variabel ini dapat diakses langsung oleh subclass
    protected String nama;
    protected double gajiPokok;

    // Constructor untuk inisialisasi nama dan gajiPokok
    public Karyawan(String nama, double gajiPokok) {
        this.nama = nama;
        this.gajiPokok = gajiPokok;
    }

    // Method untuk menampilkan informasi dasar karyawan
    public void tampilInfo() {
        System.out.println(
                "Nama: " + this.nama +
                        " | Gaji Pokok: Rp " + this.gajiPokok
        );
    }
}
