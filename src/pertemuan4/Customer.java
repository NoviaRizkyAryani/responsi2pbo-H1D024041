package pertemuan4;

class Customer {
    // Gunakan 'protected' agar variabel dapat diakses langsung oleh subclass
    protected String namaLengkap;
    protected String nomorIdentitasCustomer;
    protected int totalBelanja;

    // Constructor untuk inisialisasi Customer
    public Customer(String namaLengkap, String nomorIdentitasCustomer, int totalBelanja) {
        this.namaLengkap = namaLengkap;
        this.nomorIdentitasCustomer = nomorIdentitasCustomer;
        this.totalBelanja = totalBelanja;
    }

    public void tampilkanInfo() {
        System.out.println(
                "Nama: " + this.namaLengkap +
                        " | ID: " + this.nomorIdentitasCustomer +
                        " | Total Belanja: Rp " + this.totalBelanja
        );
    }
}