package pertemuan4;

class Member extends Customer {
    // Atribut tambahan khusus Member
    private int poinReward;
    private String levelKeanggotaan;

    // Constructor untuk Member
    public Member(String namaLengkap, String nomorIdentitasCustomer, int totalBelanja, int poinReward,
                  String levelKeanggotaan) {
        // Memanggil constructor dari parent class (Customer) menggunakan 'super'
        super(namaLengkap, nomorIdentitasCustomer, totalBelanja);

        // Inisialisasi atribut khusus Member
        this.poinReward = poinReward;
        this.levelKeanggotaan = levelKeanggotaan;
    }

    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println(
                "Poin Reward: " + this.poinReward +
                        " | Level: " + this.levelKeanggotaan
        );
    }
}