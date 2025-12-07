package pertemuan5;

class mesinTraktorListrik extends mesinTraktor {
    double baterai;
    mesinTraktorListrik(String namaMesin, int hp, double tarik, double baterai) {
        super(namaMesin, hp, tarik);
        this.baterai = baterai;
    }
    @Override
    void tampilInfo() {
        System.out.printf("Mesin\nTraktor Listrik %s | Tarik: %.1f ton | Baterai: %.0f kWh | Tenaga: %d HP\n",
                namaMesin, tarik, baterai, hp);
    }
    @Override
    String kategoriMesin() {
        return "Mesin Traktor Listrik";
    }
    @Override
    double nilaiPerforma() {
        if (namaMesin.contains("EcoTrac")) return 655.0;
        if (namaMesin.contains("Volta")) return 590.0;
        return super.nilaiPerforma();
    }
    String suaraMesin() {
        return "Bzzzzz! Mesin traktor listrik aktif!";
    }
}