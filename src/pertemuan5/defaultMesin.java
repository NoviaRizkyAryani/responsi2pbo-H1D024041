package pertemuan5;

class defaultMesin {
    String namaMesin;
    int hp;
    defaultMesin(String namaMesin, int hp) {
        this.namaMesin = namaMesin;
        this.hp = hp;
    }
    void tampilInfo() {
        System.out.printf("Mesin %s | Tenaga: %d HP\n", namaMesin, hp);
    }
    String kategoriMesin() {
        return "Mesin Umum";
    }
    double nilaiPerforma() {
        return hp * 1.0;
    }
    public String getNamaMesin() {
        return namaMesin;
    }
}