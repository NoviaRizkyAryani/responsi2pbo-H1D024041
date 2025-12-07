package pertemuan5;

class mesinMotor extends defaultMesin {
    String tipe;
    mesinMotor(String namaMesin, int hp, String tipe) {
        super(namaMesin, hp);
        this.tipe = tipe;
    }
    @Override
    void tampilInfo() {
        System.out.printf("Mesin Motor\n%s | Tipe: %s | Tenaga: %d HP\n", namaMesin, tipe, hp);
    }
    @Override
    String kategoriMesin() {
        return "Mesin Motor";
    }
    @Override
    double nilaiPerforma() {
        return hp * 1.2;
    }
    String suaraMesin() {
        return "Brummm! Mesin motor menyala!";
    }
}