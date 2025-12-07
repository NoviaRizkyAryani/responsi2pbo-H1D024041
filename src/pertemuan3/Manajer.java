package pertemuan3;

class Manajer extends Karyawan {
    // Deklarasikan variabel tambahan khusus Manajer
    private double tunjangan;

    // Constructor untuk inisialisasi Manajer
    public Manajer(String nama, double gajiPokok, double tunjangan) {
        // Panggil constructor dari parent class (Karyawan)
        super(nama, gajiPokok);
        this.tunjangan = tunjangan;
    }

    // Method Override tampilInfo
    // Menambahkan informasi tunjangan dan total gaji
    @Override
    public void tampilInfo() {
        double totalGaji = this.gajiPokok + this.tunjangan;
        System.out.println(
                "Nama: " + this.nama +
                        " | Gaji Pokok: Rp " + this.gajiPokok +
                        " | Tunjangan: Rp " + this.tunjangan
        );
        System.out.println("Total Pendapatan: Rp " + totalGaji);
    }
}
