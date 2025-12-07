package pertemuan2;

public class UjiBarang {
    public static void main(String[] args) {

        // Barang pertama yaitu Gitar Akustik (hanya diisi kode dan nama)
        // Kode: "GTR-001", Nama: "Gitar Akustik Yamaha"
        BarangMusik gitarAkustik = new BarangMusik("GTR-001", "Gitar Akustik Yamaha");

        // Atur harga menjadi Rp 1.500.000
        gitarAkustik.ubahHarga(1500000.0);

        // Tambahkan stok sebanyak 5 unit
        gitarAkustik.tambahStok(5);

        // Barang kedua yaitu Drum Set (berisi data lengkap)
        // Kode: "DRM-001", Nama: "Drum Set Pearl", Harga: 8.500.000, Stok: 3
        BarangMusik drumSet = new BarangMusik("DRM-001", "Drum Set Pearl", 8500000.0, 3);

        // Menampilkan informasi kedua barang
        System.out.println("=== INVENTARIS TOKO NADAKITA ===");
        gitarAkustik.tampilInfo();
        drumSet.tampilInfo();
    }
}