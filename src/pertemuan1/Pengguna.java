package pertemuan1;
class Pengguna {
    // State (variabel) yang diperlukan
    private int umur;
    private double beratBadan;
    private double tinggiBadan;

    // Konstanta faktorAktivitas:
    public static final double FAKTOR_AKTIVITAS = 1.2;

    // Constructor untuk inisialisasi objek Pengguna
    public Pengguna(int umur, double beratBadan, double tinggiBadan) {
        this.umur = umur;
        this.beratBadan = beratBadan;
        this.tinggiBadan = tinggiBadan;
    }

    public double hitungBMI() {
        double tinggiMeter = this.tinggiBadan / 100.0;
        double bmi = this.beratBadan / (tinggiMeter * tinggiMeter);
        return bmi;
    }

    public void tampilKategori() {
        double bmi = hitungBMI();

        String kategori;
        if (bmi < 18.5) {
            kategori = "Kurus";
        } else if (bmi < 25.0) {
            kategori = "Normal";
        } else {
            kategori = "Obesitas";
        }

        System.out.println("Kategori: " + kategori);
    }

    public double hitungKalori() {
        double kalori = this.beratBadan * FAKTOR_AKTIVITAS * 10.0;
        return kalori;
    }

    public void tampilInfo() {
        System.out.println("Umur: " + this.umur + " tahun");
        System.out.println("Berat: " + this.beratBadan + " kg");
        System.out.println("Tinggi: " + this.tinggiBadan + " cm");

        double bmi = hitungBMI();
        System.out.printf("BMI: %.2f\n", bmi);
        tampilKategori();

        double kalori = hitungKalori();
        System.out.printf("Kebutuhan Kalori: %.0f kal/hari\n", kalori);
    }
}