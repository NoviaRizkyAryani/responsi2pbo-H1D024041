package pertemuan1;
public class UjiPengguna {
    public static void main(String[] args) {
        // Data Uji Coba: Umur: 25 tahun, Berat: 60 kg, Tinggi: 170 cm
        Pengguna penggunaUji = new Pengguna(25, 60.0, 170.0);

        System.out.println("=== Informasi Kesehatan Pengguna ===");
        penggunaUji.tampilInfo();
        System.out.println("====================================");

        // Demonstrasi Konstanta Final
        System.out.println("\n--- Demonstrasi Konstanta Final ---");
        System.out.println("Nilai faktor aktivitas: " + Pengguna.FAKTOR_AKTIVITAS);
        System.out.println("Faktor aktivitas bersifat final (konstan)");
        System.out.println("Artinya nilai ini tidak bisa diubah setelah diinisialisasi");

        System.out.println("\nJika kita mencoba menulis:");
        System.out.println("// penggunaUji.FAKTOR_AKTIVITAS = 1.5;");
        System.out.println("Maka compiler akan menolak dengan error:");
        System.out.println("'cannot assign a value to final variable FAKTOR_AKTIVITAS'");
        // Baris berikut akan menyebabkan error kompilasi jika tidak dikomentari:
        // penggunaUji.FAKTOR_AKTIVITAS = 1.5;
    }
}