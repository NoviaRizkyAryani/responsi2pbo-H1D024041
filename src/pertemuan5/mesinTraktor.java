package pertemuan5;

class mesinTraktor extends defaultMesin {
    double tarik;
    mesinTraktor(String namaMesin, int hp, double tarik) {
        super(namaMesin, hp);
        this.tarik = tarik;
    }
    @Override
    void tampilInfo() {
        System.out.printf("Mesin\nTraktor %s | Tarik: %.1f ton | Tenaga: %d HP\n", namaMesin, tarik, hp);
    }
    @Override
    String kategoriMesin() {
        return "Mesin Traktor";
    }
    @Override
    double nilaiPerforma() {
        if (namaMesin.contains("Kubota")) return 548.0;
        return (hp * 1.05) + (tarik * 5);
    }
    String suaraMesin() {
        return "GGGRRRR! Hidup mesinnn!";
    }
}